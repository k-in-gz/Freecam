package net.xolt.freecam.config;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.xolt.freecam.Freecam;
import net.xolt.freecam.config.keys.FreecamKeyMapping;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static net.xolt.freecam.Freecam.MC;
import static net.xolt.freecam.config.keys.FreecamKeyMappingBuilder.builder;
import static org.lwjgl.glfw.GLFW.*;

public enum ModBindings {

    KEY_TOGGLE(() -> builder("toggle")
            .action(Freecam::toggle)
            .holdAction(Freecam::activateTripodHandler)
            .defaultKey(GLFW_KEY_F4)
            .build()),

    KEY_PLAYER_CONTROL(() -> builder("playerControl")
            .action(Freecam::switchControls)
            .build()),

    KEY_TRIPOD_RESET(() -> builder("tripodReset")
            .holdAction(Freecam::resetTripodHandler)
            .build()),

    KEY_CONFIG_GUI(() -> builder("configGui")
            .action(() -> MC.setScreen(AutoConfigClient.getConfigScreen(ModConfig.class, MC.screen).get()))
            .defaultKey(GLFW_KEY_G)
            .build());

    private final Supplier<FreecamKeyMapping> lazyMapping;

    ModBindings(Supplier<FreecamKeyMapping> mappingSupplier) {
        lazyMapping = Suppliers.memoize(mappingSupplier);
    }

    /**
     * Lazily get the actual FreecamKeyMapping represented by this enum value.
     */
    public FreecamKeyMapping get() {
        return lazyMapping.get();
    }

    /**
     * Run an action for every keybinding.
     */
    public static void forEach(@NotNull Consumer<FreecamKeyMapping> action) {
        Objects.requireNonNull(action);
        iterator().forEachRemaining(action);
    }

    /**
     * Iterator for keybindings.
     */
    public static @NotNull Iterator<FreecamKeyMapping> iterator() {
        return stream().iterator();
    }

    /**
     * Spliterator for keybindings.
     */
    public static @NotNull Spliterator<FreecamKeyMapping> spliterator() {
        return stream().spliterator();
    }

    /**
     * Stream of all keybindings.
     */
    public static @NotNull Stream<FreecamKeyMapping> stream() {
        return Arrays.stream(values()).map(ModBindings::get);
    }
}
