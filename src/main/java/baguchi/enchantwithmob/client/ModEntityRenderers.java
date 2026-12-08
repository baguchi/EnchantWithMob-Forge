package baguchi.enchantwithmob.client;

import baguchi.enchantwithmob.EnchantWithMob;
import baguchi.enchantwithmob.client.render.EnchanterRenderer;
import baguchi.enchantwithmob.entity.Enchanter;
import baguchi.enchantwithmob.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModEntityRenderers {
    public static final DeferredClientRegister.EntityRenderers ENTITIES_RENDER_REGISTRY = new DeferredClientRegister.EntityRenderers(EnchantWithMob.MODID);

    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Enchanter>> ENCHANTER = ENTITIES_RENDER_REGISTRY.registerRenderer(ModEntities.ENCHANTER, EnchanterRenderer::new);
}