package infiniteplace.mixin;

import fi.dy.masa.malilib.config.options.ConfigHotkey;
import infiniteplace.FixToggle;
import java.util.Arrays;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.uiop.easyplacefix.config.easyPlaceFixHotkeys;

@Mixin(value = easyPlaceFixHotkeys.class, remap = false)
public abstract class HotkeysMixin {
    @Inject(method = "getExtraHotkeys", at = @At("RETURN"), cancellable = true, remap = false)
    private static void infiniteplace$addHotkey(CallbackInfoReturnable<ConfigHotkey[]> result) {
        ConfigHotkey[] keys = result.getReturnValue();
        ConfigHotkey[] updated = Arrays.copyOf(keys, keys.length + 1);
        updated[keys.length] = FixToggle.KEY;
        result.setReturnValue(updated);
    }
}
