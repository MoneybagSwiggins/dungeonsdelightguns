package net.snasner.ddguns.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.snasner.ddguns.init.ModEntities;
import top.ribs.scguns.client.render.entity.ProjectileRenderer;

import static net.snasner.ddguns.dungeonsdelightguns.MODID ;

@Mod.EventBusSubscriber(modid = MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GunEntityRenderers {
    @SubscribeEvent
    public static void registerEntityRenders(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BODKIN_PROJECTILE.get(), ProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.CHARGED_SHARD_PROJECTILE.get(), ProjectileRenderer::new);
    }
}
