package infiniteplace.mixin;

import infiniteplace.Hotbar;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(value = org.uiop.easyplacefix.util.PlacementInventory.class, remap = false)
public abstract class HotbarMixin {
    @Inject(method = "searchItem", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$searchItem0(Minecraft mc, ItemStack wanted, CallbackInfoReturnable<ItemStack> ci) {
        if (!Hotbar.active(mc)) return;
        Inventory inv = mc.player.getInventory();
        int slot = Hotbar.find(inv, wanted, false);
        ci.setReturnValue(slot < 0 ? null : inv.getItem(slot).copy());
    }

    @Inject(method = "pickItem", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$pickItem1(Minecraft mc, ItemStack wanted, CallbackInfo ci) {
        if (!Hotbar.active(mc)) return;
        ci.cancel();
        Hotbar.select(mc, wanted, true);
    }

}
