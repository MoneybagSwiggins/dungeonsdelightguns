package net.snasner.ddguns.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.snasner.ddguns.item.ModItems;
public class ModFoods {
    public static final FoodProperties GRUB_FRAME = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200), 1f).build();
    public static final FoodProperties ANISE = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200), 1f).build();

}
