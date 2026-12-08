package com.jwebmp.plugins.modernizr;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.angular.client.services.AnnotationHelper;
import com.jwebmp.core.base.angular.client.services.PageConfiguratorAnnotations;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.testing.BaseTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercises the Modernizr plugin through the shared JWebMP test fixture: the real page render, the Angular
 * annotation discovery and the packaged browser script.
 */
public class ModernizrPluginTest extends BaseTest {
    static final String SCRIPT = ModernizrPageConfigurator.SCRIPT_RESOURCE;

    static {
        ModernizrPluginTest.class.getModule().addUses(IPageConfigurator.class);
    }

    @AfterEach
    void restoreConfigurator() {
        ModernizrPageConfigurator.setEnabled(true);
    }

    private static Page<?> pageWithFeatures(int features) {
        Page<?> page = new Page<>();
        Div<?, ?, ?, ?, ?> div = new Div<>();
        page.getBody().add(div);
        for (int i = 0; i < features; i++) {
            div.addFeature(new ModernizrFeature(div));
        }
        return page;
    }

    private static int occurrences(String text, String part) {
        return text.split(Pattern.quote(part), -1).length - 1;
    }

    @Test
    void pageRenderReferencesTheBundledScript() {
        String html = pageWithFeatures(1).toString(true);

        Pattern tag = Pattern.compile(
                "<script\\b[^>]*\\ssrc=\"" + Pattern.quote(SCRIPT) + "[^\"]*\"[^>]*type=\"text/javascript\"");
        assertTrue(tag.matcher(html).find(), () -> html);
        assertTrue(html.indexOf("<script") > html.indexOf("<body"), () -> html);
    }

    @Test
    void pageWithoutTheFeatureDoesNotReferenceTheScript() {
        String html = new Page<>().toString(true);

        assertFalse(html.contains("modernizr"), () -> html);
    }

    @Test
    void duplicateFeatureRegistrationRendersTheScriptOnce() {
        String html = pageWithFeatures(3).toString(true);

        assertEquals(1, occurrences(html, SCRIPT), () -> html);
    }

    @Test
    void configuratorDeclaresThePinnedNpmPackageAndScript() {
        List<TsDependency> dependencies = PageConfiguratorAnnotations.unscanned(TsDependency.class, Set.of()).stream()
                .filter(dependency -> dependency.value().equals("modernizr"))
                .toList();
        assertEquals(1, dependencies.size());
        assertEquals(ModernizrPageConfigurator.MODERNIZR_VERSION, dependencies.get(0).version());
        assertEquals("3.13.1", dependencies.get(0).version());

        List<String> scripts = IGuiceContext.get(AnnotationHelper.class).getGlobalAnnotations(NgScript.class).stream()
                .map(NgScript.class::cast)
                .map(NgScript::value)
                .filter(value -> value.contains("modernizr"))
                .toList();
        assertEquals(List.of("public/" + SCRIPT), scripts);
    }

    @Test
    void configuratorIsDiscoveredAsAPageConfigurator() {
        assertTrue(ServiceLoader.load(IPageConfigurator.class).stream()
                .anyMatch(provider -> provider.type() == ModernizrPageConfigurator.class));
    }

    @Test
    void disabledConfiguratorLeavesThePageUntouched() {
        ModernizrPageConfigurator configurator = new ModernizrPageConfigurator();
        Page<?> page = new Page<>();
        assertTrue(configurator.enabled());

        ModernizrPageConfigurator.setEnabled(false);

        assertFalse(configurator.enabled());
        assertFalse(ModernizrPageConfigurator.isEnabled());
        assertSame(page, configurator.configure(page));
    }

    @Test
    void bundledScriptIsTheBuildOfThePinnedUpstreamVersion() throws IOException {
        String script;
        try (InputStream in = ModernizrPluginTest.class.getResourceAsStream("/" + SCRIPT)) {
            assertNotNull(in, "Missing classpath resource " + SCRIPT);
            script = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        assertTrue(script.startsWith("/*! modernizr " + ModernizrPageConfigurator.MODERNIZR_VERSION), "Unexpected banner");
        assertTrue(script.length() > 100_000, "The full feature set build is expected");
        // The Java DTOs describe detects of the full build
        for (String detect : List.of("canvas", "webgl", "localstorage", "serviceworker", "inputtypes", "_version")) {
            assertTrue(script.contains(detect), detect);
        }

        // The documented build inputs are pinned to the same version
        Path tools = Path.of("tools", "modernizr");
        assertTrue(Files.readString(tools.resolve("package.json")).contains("\"modernizr\": \"3.13.1\""));
        assertTrue(Files.readString(tools.resolve("package-lock.json")).contains("\"version\": \"3.13.1\""));
        String config = Files.readString(tools.resolve("modernizr-config.json"));
        assertTrue(config.contains("\"canvas\""));
        assertTrue(config.contains("\"minify\": true"));
    }

    @Test
    void missingScriptResourceIsNotFound() {
        assertNull(ModernizrPluginTest.class.getResource("/assets/modernizr/modernizr.min.js"));
    }

    @Test
    void dtoReadsADetectionResultAndIgnoresUnknownFeatures() throws Exception {
        JsonMapper mapper = JsonMapper.builder().build();

        ModernizrDto dto = mapper.readValue(
                "{\"canvas\":true,\"_version\":\"3.13.1\",\"input\":{\"list\":true},\"notAModernizrFeature\":true}",
                ModernizrDto.class);

        assertEquals(Boolean.TRUE, dto.isCanvas());
        assertEquals("3.13.1", dto.getVersion());
        assertEquals(Boolean.TRUE, dto.getInput().getList());
        assertNull(dto.isWebgl(), "A detect that was not reported stays unknown rather than false");
    }

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    void settersReturnTheSelfTypeSoCallsChain() throws Exception {
        ModernizrInputDto<?> input = new ModernizrInputDto<>().setList(true).setPlaceholder(false);
        ModernizrDto<?> dto = new ModernizrDto<>().setVersion("3.13.1").setInput(input);

        assertSame(input, dto.getInput());
        assertEquals("3.13.1", dto.getVersion());
        assertEquals(Boolean.TRUE, dto.getInput().getList());
        assertEquals(Boolean.FALSE, dto.getInput().getPlaceholder());

        // The chained setters remain usable by Jackson
        ModernizrDto read = JsonMapper.builder()
                .build()
                .readValue("{\"_version\":\"3.13.1\",\"input\":{\"list\":true}}", ModernizrDto.class);
        assertEquals(Boolean.TRUE, read.getInput().getList());
    }
}
