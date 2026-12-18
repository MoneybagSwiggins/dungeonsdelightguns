package net.snasner.ddguns.item;

import net.azurune.runiclib.core.register.RLMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.yirmiri.dungeonsdelight.core.registry.DDEffects;
import top.ribs.scguns.effect.IncurableEffect;
import top.ribs.scguns.init.ModEffects;
import net.azurune.runiclib.common.effect.*;
public class ModFoods {
    public static final FoodProperties GRUB_FRAME = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400), 1f).build();
    public static final FoodProperties ANISE = new FoodProperties.Builder().nutrition(3)
            .saturationMod(0.8f).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600), 1f).build();
    public static final FoodProperties DEADNOG = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(DDEffects.EXUDATION.get(), 2000, 6), 1f).effect(() -> new MobEffectInstance(RLMobEffects.HEARTBREAK.get(), 1800, 18), 1f).build();
    public static final FoodProperties CRABUS_LUNCH = new FoodProperties.Builder().nutrition(10)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(MobEffects.SATURATION, 800), 1f).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1600), 1f).effect(() -> new MobEffectInstance(RLMobEffects.SHATTERSPLEEN.get(), 1600, 1), 1f).build();
    public static final FoodProperties DRAGON_MILK = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(DDEffects.EXUDATION.get(), 2000, 6), 1f).effect(() -> new MobEffectInstance(RLMobEffects.HEARTBREAK.get(), 1800, 18), 1f).build();
    public static final FoodProperties BOILED_BUBBLEGUM = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.5f).effect(() -> new MobEffectInstance(DDEffects.EXUDATION.get(), 2000, 6), 1f).effect(() -> new MobEffectInstance(RLMobEffects.HEARTBREAK.get(), 1800, 18), 1f).build();
    public static final FoodProperties DREADNOG = new FoodProperties.Builder().nutrition(8)
            .saturationMod(0.6f).effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 1200, 1), 1f).effect(() -> new MobEffectInstance(RLMobEffects.BERSERK.get(), 1200, 18), 1f).effect(() -> new MobEffectInstance(MobEffects.HARM, 1, 1), 1f).build();
    public static final FoodProperties TAPEWORM_SHOT = new FoodProperties.Builder().nutrition(3)
            .saturationMod(0.8f).effect(() -> new MobEffectInstance(ModEffects.BLINDED.get(), 60), 1f).effect(() -> new MobEffectInstance(RLMobEffects.BURNING_THORNS.get(), 2400), 1f).effect(() -> new MobEffectInstance(DDEffects.RAVENOUS_RUSH.get(), 80, 6), 1f).build();
    public static final FoodProperties FRUITIGER_AERO_YAMS = new FoodProperties.Builder().nutrition(8)
            .saturationMod(0.8f).effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 2), 1f).effect(() -> new MobEffectInstance(DDEffects.EXUDATION.get(), 300, 4), 1f).effect(() -> new MobEffectInstance(MobEffects.LEVITATION, 120, 3), 1f).build();
}
