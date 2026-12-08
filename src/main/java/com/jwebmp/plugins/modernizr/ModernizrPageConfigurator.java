/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.jwebmp.plugins.modernizr;

import com.google.inject.Singleton;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import jakarta.validation.constraints.NotNull;

/**
 * Registers the Modernizr feature detection library with the Angular build.
 * <p>
 * Modernizr is distributed on npm as a build tool, not as a ready to use browser script, so the
 * browser script is generated from the pinned npm package with the feature set in
 * {@code tools/modernizr/modernizr-config.json} and shipped as the classpath resource
 * {@value #SCRIPT_RESOURCE}. Angular asset processing copies it to {@code public/assets/modernizr/}
 * and {@link NgScript} adds it to the global scripts, which exposes the global {@code Modernizr}
 * object and the feature classes on the {@code html} element. The {@link TsDependency} records the
 * upstream version that the script was built from.
 *
 * @see <a href="https://modernizr.com/">Modernizr</a>
 */
@PluginInformation(
        pluginName = "Modernizr",
        pluginUniqueName = "modernizr",
        pluginDescription = "Provides information about the browser/device capabilities",
        pluginVersion = ModernizrPageConfigurator.MODERNIZR_VERSION,
        pluginCategories = "jwebmp, modernizr",
        pluginSubtitle = "Device Capability Detection",
        pluginGitUrl = "https://github.com/JWebMP/Modernizr",
        pluginSourceUrl = "https://github.com/Modernizr/Modernizr",
        pluginWikiUrl = "https://github.com/JWebMP/Modernizr",
        pluginOriginalHomepage = "https://modernizr.com/",
        pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/modernizr",
        pluginIconUrl = "https://modernizr.com/img/logo.svg",
        pluginIconImageUrl = "https://modernizr.com/img/logo.svg",
        pluginLastUpdatedDate = "2026/12/09",
        pluginGroupId = "com.jwebmp.plugins",
        pluginArtifactId = "modernizr",
        pluginModuleName = "com.jwebmp.plugins.modernizr",
        pluginStatus = PluginStatus.Released)
@TsDependency(value = "modernizr", version = ModernizrPageConfigurator.MODERNIZR_VERSION)
@NgScript(value = ModernizrPageConfigurator.NG_SCRIPT, name = "modernizr", sortOrder = 1)
@Singleton
public class ModernizrPageConfigurator implements IPageConfigurator<ModernizrPageConfigurator> {
    /**
     * The exact upstream npm version the shipped script is built from
     */
    public static final String MODERNIZR_VERSION = "3.13.1";
    /**
     * The classpath location of the generated script
     */
    public static final String SCRIPT_RESOURCE = "assets/modernizr/modernizr.js";
    /**
     * The script path in the Angular workspace, where asset processing places {@link #SCRIPT_RESOURCE}
     */
    public static final String NG_SCRIPT = "public/" + SCRIPT_RESOURCE;

    /**
     * If this configurator is enabled
     */
    private static boolean enabled = true;

    /**
     * Configures the page for this component
     */
    public ModernizrPageConfigurator() {
        // Nothing Needed
    }

    /**
     * Method isEnabled returns the enabled of this ModernizrPageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @return the enabled (type boolean) of this ModernizrPageConfigurator object.
     */
    public static boolean isEnabled() {
        return ModernizrPageConfigurator.enabled;
    }

    /**
     * Method setEnabled sets the enabled of this ModernizrPageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @param mustEnable the enabled of this ModernizrPageConfigurator object.
     */
    public static void setEnabled(boolean mustEnable) {
        ModernizrPageConfigurator.enabled = mustEnable;
    }

    @NotNull
    @Override
    public IPage<?> configure(IPage<?> page) {
        return page;
    }

    @Override
    public boolean enabled() {
        return ModernizrPageConfigurator.enabled;
    }
}
