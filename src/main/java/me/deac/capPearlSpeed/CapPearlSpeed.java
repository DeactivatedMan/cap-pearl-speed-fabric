package me.deac.capPearlSpeed;

import net.fabricmc.api.ModInitializer;
import net.minecraft.world.entity.Entity;
//? if >=1.21.11 {
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
//?} else {
/*import net.minecraft.world.entity.projectile.ThrownEnderpearl;*/
//?}
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CapPearlSpeed implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("template");
    public static final String VERSION = /*$ mod_version*/ "0.1.0";
    public static final String MINECRAFT = /*$ minecraft*/ "26.2";

    @Override
    public void onInitialize() {
        ModConfig.load();
        ModConfig config = ModConfig.get();

        LOGGER.info(
            "Started with config:\n - maxSpeed: {}\n - killPearls: {}\n - devMode: {}",
            config.maxSpeed, config.killPearls, config.devMode
        );
    }

    public static void handlePearlTick(ThrownEnderpearl pearl) {
        Vec3 velocity = pearl.getDeltaMovement();
        double sqrSpeed = velocity.lengthSqr();

        ModConfig config = ModConfig.get();
        if (config.devMode) LOGGER.info("Pearl is at: {}", Math.sqrt(sqrSpeed));
        if (sqrSpeed < config.sqrMaxSpeed) return;

        if (config.killPearls) pearl.remove(Entity.RemovalReason.DISCARDED);
        else pearl.setDeltaMovement(velocity.normalize().scale(config.maxSpeed));
    }
}
