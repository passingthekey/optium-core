package dev.optium.core;

import org.bukkit.plugin.Plugin;

/**
 * Public entry point of the Optium core runtime.
 */
public final class OptiumCore {
    private OptiumCore() {
    }

    /**
     * Starts the Optium core runtime for the given plugin instance.
     * Registers shared event hooks and the management menu.
     */
    public static void init(Plugin plugin) {
        if (plugin == null) {
            throw new IllegalArgumentException("plugin");
        }
        dev.optium.core.internal.Bootstrap.start(plugin);
    }

    /**
     * Creates a new adaptive distance policy from the supplied settings.
     */
    public static AdaptivePolicy newAdaptivePolicy(AdaptivePolicy.Settings settings) {
        return new AdaptivePolicy(settings);
    }

    /**
     * Creates a new optimization engine for the supplied configuration.
     */
    public static OptimizationEngine newEngine(OptiumConfig config) {
        return new OptimizationEngine(config);
    }
}
