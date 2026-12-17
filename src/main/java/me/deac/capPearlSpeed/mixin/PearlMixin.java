package me.deac.capPearlSpeed.mixin;

import me.deac.capPearlSpeed.CapPearlSpeed;
//? if >=1.21.11 {
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
//?} else {
/*import net.minecraft.world.entity.projectile.ThrownEnderpearl;*/
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEnderpearl.class)
public class PearlMixin {

    @Inject(
            method = "tick()V",
            at = @At("TAIL")
    )
    private void capPearlSpeed$onTick(CallbackInfo ci) {
        ThrownEnderpearl pearl = (ThrownEnderpearl) (Object) this;
        CapPearlSpeed.handlePearlTick(pearl);
    }
}
