package net.snasner.ddguns;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.snasner.ddguns.client.render.ClientHandler;
import net.snasner.ddguns.common.entity.projectile.BodkinProjectileEntity;
import net.snasner.ddguns.common.entity.projectile.ChargedShardProjectileEntity;
import net.snasner.ddguns.init.ModEntities;
import net.snasner.ddguns.init.ModParticleTypes;
import net.snasner.ddguns.init.ModSounds;
import net.snasner.ddguns.item.ModCreativeModTabs;
import net.snasner.ddguns.item.ModItems;
import org.slf4j.Logger;
import top.ribs.scguns.client.particle.CasingParticle;
import top.ribs.scguns.client.screen.BlueprintScreen;
import top.ribs.scguns.common.ProjectileManager;
import top.ribs.scguns.item.ScorchedItem;

import java.util.List;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(dungeonsdelightguns.MODID)
public class dungeonsdelightguns
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "ddguns";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public dungeonsdelightguns(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModCreativeModTabs.register(modEventBus);
        ModEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ModItems.register(modEventBus);
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                    ClientHandler.registerClientHandlers(modEventBus);
                    BlueprintScreen.registerGunOrder(List.of(
                        "gnasher", "choppa", "choppa_conversion", "riven", "nebilitsa", "wringman", "grub_frame", "millend_overdrive", "lug", "raygun_mk2", "wormroot_needle"
                            ));
                });
        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        ProjectileManager.getInstance().registerFactory(ModItems.BODKIN.get(), (worldIn, entity, weapon, item, modifiedGun) ->
            new BodkinProjectileEntity(ModEntities.BODKIN_PROJECTILE.get(), worldIn, entity, weapon, item, modifiedGun));
        ProjectileManager.getInstance().registerFactory(top.ribs.scguns.init.ModItems.CHARGED_AMETHYST_SHARD.get(), (worldIn, entity, weapon, item, modifiedGun) ->
                new ChargedShardProjectileEntity(ModEntities.CHARGED_SHARD_PROJECTILE.get(), worldIn, entity, weapon, item, modifiedGun));

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
    @SubscribeEvent
    public static void registerParticleProvider(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticleTypes.DEPLETED_SHARD_CASING.get(), CasingParticle.Provider::new);
    }
}
