// Modified by JustHari01 on 2026-12-31 for Minecraft 1.21.1. See NOTICE.
package com.mod.registry;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static com.mod.AmbientFireflies.MODID;

public class ParticleRegister {
	public static final SimpleParticleType FIREFLY_EMISSION = FabricParticleTypes.simple();

	public static void registerParticles() {
		register("firefly_emission", FIREFLY_EMISSION);
	}

	private static SimpleParticleType register(String id, SimpleParticleType particleType) {
		return Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MODID, id), particleType);
	}
}
