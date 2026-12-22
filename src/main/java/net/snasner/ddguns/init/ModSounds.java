package net.snasner.ddguns.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.snasner.ddguns.dungeonsdelightguns;

import static net.snasner.ddguns.dungeonsdelightguns.MODID;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MODID);

    // Fire Sounds
    // Generic Sounds
    public static final RegistryObject<SoundEvent> TRAPDOOR_OPEN = register("item.trapdoor.open");
    public static void register(IEventBus eventbus) {SOUNDS.register(eventbus);}

    private static RegistryObject<SoundEvent> register(String key) {
        return SOUNDS.register(key, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(MODID, key)));
    }
}
