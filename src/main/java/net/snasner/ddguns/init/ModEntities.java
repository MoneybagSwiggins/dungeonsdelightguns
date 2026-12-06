package net.snasner.ddguns.init;

import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.RegistryObject;
import net.snasner.ddguns.common.entity.projectile.BodkinProjectileEntity;

public class ModEntities {
    public static final RegistryObject<EntityType<BodkinProjectileEntity>> BODKIN_PROJECTILE = registerBasic("bodkin_projectile",BodkinProjectileEntity::new);

    private static RegistryObject<EntityType<BodkinProjectileEntity>> registerBasic(String bodkinProjectile, Object o) {
    }
}
