package net.snasner.ddguns.init;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.snasner.ddguns.dungeonsdelightguns;

public class ModParticleTypes {
    public static final DeferredRegister<ParticleType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, dungeonsdelightguns.MODID);

    public static final RegistryObject<SimpleParticleType> DEPLETED_SHARD_CASING = REGISTER.register("depleted_shard_casing", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> MAGIC_IMPACT = REGISTER.register("magic_impact", () -> new SimpleParticleType(true));
}
