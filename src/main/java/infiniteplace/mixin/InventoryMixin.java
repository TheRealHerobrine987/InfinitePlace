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

@Mixin(value = fi.dy.masa.litematica.util.InventoryUtils.class, remap = false)
public abstract class InventoryMixin {
    @Inject(method = "schematicWorldPickBlock", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$schematicWorldPickBlock0(ItemStack wanted, BlockPos pos, Level world, Minecraft mc, CallbackInfo ci) {
        if (!Hotbar.active(mc)) return;
        ci.cancel();
        Hotbar.select(mc, wanted, false);
    }

    @Inject(method = "setPickedItemToHand(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/Minecraft;)V", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$setPickedItemToHand1(ItemStack wanted, Minecraft mc, CallbackInfo ci) {
        if (!Hotbar.active(mc)) return;
        ci.cancel();
        Hotbar.select(mc, wanted, false);
    }

    @Inject(method = "setPickedItemToHand(ILnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/Minecraft;)V", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$setPickedItemToHand2(int index, ItemStack wanted, Minecraft mc, CallbackInfo ci) {
        if (!Hotbar.active(mc)) return;
        ci.cancel();
        Hotbar.select(mc, wanted, false);
    }

    @Inject(method = "preRestockHand", at = @At("HEAD"), cancellable = true, remap = false)
    private static void infiniteplace$preRestockHand3(Player player, InteractionHand hand, int count, boolean hotbar, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == player && Hotbar.active(mc)) ci.cancel();
    }

}
