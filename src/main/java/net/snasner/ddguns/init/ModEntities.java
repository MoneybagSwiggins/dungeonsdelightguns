package net.snasner.ddguns.init;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.snasner.ddguns.common.entity.projectile.BodkinProjectileEntity;
import net.snasner.ddguns.common.entity.projectile.ChargedShardProjectileEntity;

import java.util.function.BiFunction;

import static net.minecraft.advancements.critereon.SlimePredicate.sized;
import static net.snasner.ddguns.dungeonsdelightguns.MODID;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);

    public static final RegistryObject<EntityType<BodkinProjectileEntity>> BODKIN_PROJECTILE = registerBasic("bodkin_projectile",BodkinProjectileEntity::new);
    public static final RegistryObject<EntityType<ChargedShardProjectileEntity>> CHARGED_SHARD_PROJECTILE = registerBasic("charged_shard_projectile",ChargedShardProjectileEntity::new);

    private static <T extends Entity> RegistryObject<EntityType<T>> registerBasic(String id, BiFunction<EntityType<T>, Level, T> function)
    {
        return REGISTER.register(id, () -> EntityType.Builder.of(function::apply, MobCategory.MISC)
                .sized(0.25F, 0.25F)
                .setTrackingRange(100)
                .setUpdateInterval(1)
                .noSummon()
                .fireImmune()
                .noSave()
                .setShouldReceiveVelocityUpdates(true).build(id));
    }

    public static void register(IEventBus eventBus) {REGISTER.register(eventBus);}

}

