package infiniteplace;

import fi.dy.masa.malilib.config.options.ConfigHotkey;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class FixToggle {
    private static final String NAME = "Infinite Blocks Fix";
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("infiniteplace.enabled");
    private static boolean enabled = load();
    public static final ConfigHotkey KEY = new ConfigHotkey(NAME, "", "infiniteplace.hotkey.help");

    static {
        KEY.translatedName("infiniteplace.hotkey.name");
        KEY.getKeybind().setCallback((action, key) -> toggle());
    }

    public static boolean enabled() {
        return enabled;
    }

    private static boolean load() {
        try {
            return !Files.exists(FILE) || !"false".equalsIgnoreCase(Files.readString(FILE).trim());
        } catch (IOException e) {
            return true;
        }
    }

    private static boolean toggle() {
        enabled = !enabled;
        Hotbar.reset();
        String message = NAME + (enabled ? " ON" : " OFF");
        try {
            Files.writeString(FILE, Boolean.toString(enabled));
        } catch (IOException e) {
            message += " (couldn't save)";
        }

        var player = Minecraft.getInstance().player;
        if (player != null) player.sendOverlayMessage(Component.literal(message));
        return true;
    }
}
