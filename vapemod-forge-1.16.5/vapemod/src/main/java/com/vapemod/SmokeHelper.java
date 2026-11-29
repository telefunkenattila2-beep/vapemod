package com.vapemod;

import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

public class SmokeHelper {

    private static Vector3d mouth(LivingEntity e) {
        Vector3d look = e.getLookAngle();
        return e.getEyePosition(1.0F).add(look.scale(0.4D)).add(0, -0.15D, 0);
    }

    /** Big blown-out smoke cloud. power = 8..60 (hold time), heavy = thick cigar smoke. */
    public static void exhale(World world, LivingEntity e, int power, boolean heavy, SoundEvent sound) {
        if (world.isClientSide || !(world instanceof ServerWorld)) return;
        ServerWorld sw = (ServerWorld) world;
        Random r = world.random;
        Vector3d look = e.getLookAngle();
        Vector3d p = mouth(e);

        int count = 12 + power * (heavy ? 2 : 3);
        for (int i = 0; i < count; i++) {
            double speed = 0.08D + r.nextDouble() * (0.12D + power / 300.0D);
            sw.sendParticles(ParticleTypes.CLOUD, p.x, p.y, p.z, 0,
                    look.x + r.nextGaussian() * 0.18D,
                    look.y + r.nextGaussian() * 0.12D + 0.03D,
                    look.z + r.nextGaussian() * 0.18D, speed);
        }
        int lingering = heavy ? 10 : 4;
        for (int i = 0; i < lingering; i++) {
            sw.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    p.x + look.x * i * 0.15D, p.y + look.y * i * 0.15D, p.z + look.z * i * 0.15D,
                    0, r.nextGaussian() * 0.05D, 0.1D, r.nextGaussian() * 0.05D, 0.2D);
        }
        for (int i = 0; i < 6; i++) {
            sw.sendParticles(ParticleTypes.LARGE_SMOKE, p.x, p.y, p.z, 0,
                    look.x + r.nextGaussian() * 0.2D, look.y + 0.05D, look.z + r.nextGaussian() * 0.2D, 0.1D);
        }
        float pitch = 0.9F + r.nextFloat() * 0.2F;
        world.playSound(null, e.getX(), e.getY(), e.getZ(), sound, SoundCategory.PLAYERS, 1.0F, pitch);
    }

    /** Small wisps while a cigar is being held in the mouth. */
    public static void wisp(World world, LivingEntity e) {
        if (world.isClientSide || !(world instanceof ServerWorld)) return;
        ServerWorld sw = (ServerWorld) world;
        Vector3d p = mouth(e);
        sw.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, p.x, p.y, p.z, 0, 0.0D, 0.1D, 0.0D, 0.1D);
        sw.sendParticles(ParticleTypes.SMOKE, p.x, p.y, p.z, 2, 0.05D, 0.05D, 0.05D, 0.01D);
    }
}
