package baguchi.enchantwithmob.client;

import baguchi.enchantwithmob.EnchantWithMob;
import baguchi.enchantwithmob.registry.ModParticles;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.particle.TrialSpawnerDetectionParticle;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModParticleSpriteSets {
    public static final DependentDeferredRegister.ParticleProviders PARTICLE_SPRITE_SETS = DependentDeferredRegister.createParticleProviders(EnchantWithMob.MODID);
    public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> ENCHANT = register(ModParticles.ENCHANT, TrialSpawnerDetectionParticle.Provider::new);

    private static <T extends ParticleOptions> DeferredHolder<ParticleProvider<?>, ParticleProvider<T>> register(
            DeferredHolder<ParticleType<?>, ParticleType<T>> type, ParticleResources.SpriteParticleRegistration<T> provider
    ) {
        return PARTICLE_SPRITE_SETS.registerSpriteRegistration(type, provider);
    }
}
