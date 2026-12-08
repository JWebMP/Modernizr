package com.jwebmp.plugins.modernizr;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.testing.BaseIntegrationTest;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Serves a rendered JWebMP page that uses {@link ModernizrFeature} from a Vert.x HTTP server, resolves the script
 * reference from the served page on the same origin, and, when a Chromium based browser is installed, asserts the
 * detection result that the script produces in a real browser.
 */
public class ModernizrBrowserIntegrationTest extends BaseIntegrationTest {
    private static final String SCRIPT = ModernizrPageConfigurator.SCRIPT_RESOURCE;
    private static final String CHECK =
            "<script>document.getElementById('modernizr-result').textContent="
                    + "'canvas='+Modernizr.canvas+';version='+Modernizr._version+';unknown='+Modernizr.notAModernizrFeature;"
                    + "</script>";

    private Vertx vertx;
    private HttpServer server;
    private URI origin;

    @Override
    protected String htmlSupplier() {
        Page<?> page = new Page<>();
        Div<?, ?, ?, ?, ?> div = new Div<>();
        div.setID("modernizr-result");
        page.getBody().add(div);
        div.addFeature(new ModernizrFeature(div));
        String html = page.toString(true);
        // The result script has to run after the Modernizr script, which is rendered last in the body
        return html.replace("</body>", CHECK + "</body>");
    }

    @BeforeEach
    void startVertxServer() throws Exception {
        vertx = Vertx.vertx();
        server = vertx.createHttpServer().requestHandler(request -> {
            String path = request.path();
            if (path.equals("/")) {
                request.response()
                        .putHeader("Content-Type", "text/html; charset=UTF-8")
                        .end(htmlSupplier());
                return;
            }
            try (InputStream in = ModernizrBrowserIntegrationTest.class.getResourceAsStream(path)) {
                if (in == null) {
                    request.response().setStatusCode(404).end();
                } else {
                    request.response()
                            .putHeader("Content-Type", "text/javascript; charset=UTF-8")
                            .end(Buffer.buffer(in.readAllBytes()));
                }
            } catch (Exception e) {
                request.response().setStatusCode(500).end();
            }
        });
        server.listen(0, "127.0.0.1").toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        origin = URI.create("http://127.0.0.1:" + server.actualPort() + "/");
    }

    @AfterEach
    void stopVertxServer() throws Exception {
        if (vertx != null) {
            vertx.close().toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        }
    }

    @Test
    void servedPageReferencesTheScript() throws Exception {
        runHttpServerSmoke(SCRIPT);
    }

    @Test
    void referencedScriptIsServedFromTheSameOriginAndUnknownAssetsAre404() throws Exception {
        String index = new String(fetch(origin, 200).body, StandardCharsets.UTF_8);

        Matcher src = Pattern.compile("<script[^>]*\\ssrc=\"([^\"]+)\"").matcher(index);
        assertTrue(src.find(), index);
        URI script = origin.resolve(src.group(1));
        assertEquals(origin.getAuthority(), script.getAuthority(), "The script must be same-origin");

        Response js = fetch(script, 200);
        assertTrue(js.contentType.contains("javascript"), js.contentType);
        assertTrue(new String(js.body, StandardCharsets.UTF_8).startsWith("/*! modernizr 3.13.1"));

        fetch(origin.resolve("assets/modernizr/modernizr.min.js"), 404);
    }

    @Test
    void browserDetectsCanvasFromTheServedScript(@TempDir Path profile) throws Exception {
        Path browser = findBrowser();
        Assumptions.assumeTrue(browser != null, "No Chromium based browser found, set -Dmodernizr.browser=<path>");

        Process process = new ProcessBuilder(
                        browser.toString(),
                        "--headless=new",
                        "--disable-gpu",
                        "--no-sandbox",
                        "--user-data-dir=" + profile.toAbsolutePath(),
                        "--virtual-time-budget=5000",
                        "--dump-dom",
                        origin.toString())
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
        byte[] out = process.getInputStream().readAllBytes();
        assertTrue(process.waitFor(60, TimeUnit.SECONDS), "Browser did not finish");
        String dom = new String(out, StandardCharsets.UTF_8);

        Matcher result =
                Pattern.compile("<div id=\"modernizr-result\"[^>]*>([^<]*)</div>").matcher(dom);
        assertTrue(result.find(), () -> "Result element missing from the DOM: " + dom);
        assertEquals("canvas=true;version=3.13.1;unknown=undefined", result.group(1));
        assertTrue(Pattern.compile("<html[^>]*\\sclass=\"[^\"]*\\bcanvas\\b").matcher(dom).find());
    }

    private record Response(String contentType, byte[] body) {}

    private static Response fetch(URI uri, int expectedStatus) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) uri.toURL().openConnection();
        connection.setConnectTimeout(10_000);
        connection.setReadTimeout(10_000);
        assertEquals(expectedStatus, connection.getResponseCode(), uri.toString());
        if (expectedStatus != 200) {
            return new Response("", new byte[0]);
        }
        try (InputStream in = connection.getInputStream()) {
            return new Response(connection.getContentType(), in.readAllBytes());
        }
    }

    private static Path findBrowser() {
        String configured = System.getProperty("modernizr.browser");
        List<String> candidates = configured != null
                ? List.of(configured)
                : List.of(
                        "C:/Program Files/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe",
                        "/usr/bin/google-chrome",
                        "/usr/bin/chromium",
                        "/usr/bin/chromium-browser");
        return candidates.stream().map(Path::of).filter(Files::isExecutable).findFirst().orElse(null);
    }
}
