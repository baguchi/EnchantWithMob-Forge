package baguchi.enchantwithmob.registry;

import baguchi.enchantwithmob.EnchantWithMob;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, EnchantWithMob.MODID);

    public static final DeferredHolder<ParticleType<?>, ParticleType<SimpleParticleType>> ENCHANT = PARTICLE_TYPES.register("enchant", () -> new SimpleParticleType(false));

}
