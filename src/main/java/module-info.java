import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import com.jwebmp.plugins.modernizr.ModernizrPageConfigurator;
import com.jwebmp.plugins.modernizr.implementations.ModernizrModuleInclusion;

module com.jwebmp.plugins.modernizr {
    exports com.jwebmp.plugins.modernizr;

    requires transitive com.jwebmp.core;
    requires transitive com.jwebmp.client;
    requires transitive com.jwebmp.core.base.angular.client;
    requires com.guicedee.client;
    requires com.fasterxml.jackson.annotation;
    requires jakarta.validation;

    provides com.jwebmp.core.services.IPageConfigurator with
            ModernizrPageConfigurator;
    provides IGuiceScanModuleInclusions with
            ModernizrModuleInclusion;

    opens com.jwebmp.plugins.modernizr to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.modernizr.implementations to
            com.google.guice;
}
