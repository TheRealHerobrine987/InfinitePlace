package infiniteplace;

import fi.dy.masa.litematica.config.Configs;
import fi.dy.masa.litematica.util.EntityUtils;
import java.lang.ref.WeakReference;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import org.uiop.easyplacefix.config.easyPlacefixConfig;

public final class Hotbar {
    private static WeakReference<Inventory> owner = new WeakReference<>(null);
    private static int last = -1;
    private static long picked;

    static void reset() {
        last = -1;
        owner.clear();
    }

    public static boolean active(Minecraft mc) {
        return FixToggle.enabled() && mc.player != null && mc.level != null && mc.gameMode != null
            && Configs.Generic.EASY_PLACE_MODE.getBooleanValue() && !EntityUtils.isCreativeMode(mc.player);
    }

    private static boolean matches(ItemStack item, ItemStack wanted, boolean exact) {
        if (item.isEmpty()) return false;
        if (!exact && wanted.getItem() instanceof BlockItem && easyPlacefixConfig.IGNORE_NBT.getBooleanValue())
            return ItemStack.isSameItem(item, wanted);
        return ItemStack.isSameItemSameComponents(item, wanted);
    }

    public static int find(Inventory inv, ItemStack wanted, boolean exact) {
        if (wanted == null || wanted.isEmpty()) return -1;
        int selected = inv.getSelectedSlot();
        if (owner.get() != inv || selected != last || System.nanoTime() - picked >= 1_500_000_000L)
            last = -1;
        if (last >= 0 && inv.getItem(last).isEmpty()) return -1;
        if (matches(inv.getItem(selected), wanted, exact)) return selected;
        for (int i = 0; i < 9; i++)
            if (matches(inv.getItem(i), wanted, exact)) return i;
        return -1;
    }

    public static void select(Minecraft mc, ItemStack wanted, boolean exact) {
        Inventory inv = mc.player.getInventory();
        int slot = find(inv, wanted, exact);
        if (slot < 0) return;
        if (inv.getSelectedSlot() != slot) inv.setSelectedSlot(slot);
        if (owner.get() != inv) owner = new WeakReference<>(inv);
        last = slot;
        picked = System.nanoTime();
    }
}
