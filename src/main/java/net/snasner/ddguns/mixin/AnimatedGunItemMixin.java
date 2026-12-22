package net.snasner.ddguns.mixin;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import software.bernie.geckolib.core.keyframe.event.SoundKeyframeEvent;
import software.bernie.geckolib.util.ClientUtils;
import net.snasner.ddguns.init.ModSounds;
import top.ribs.scguns.item.animated.AnimatedGunItem;

@Mixin(AnimatedGunItem.class)
public abstract class AnimatedGunItemMixin {
    @Inject(method = "soundListener", at = @At("TAIL"), remap = false)
    private void scguns_alexscaves$soundListener(SoundKeyframeEvent<AnimatedGunItem> gunItemSoundKeyframeEvent, CallbackInfo ci) {
        Player player = ClientUtils.getClientPlayer();

        switch (gunItemSoundKeyframeEvent.getKeyframeData().getSound()) {

            case "open":
                player.playSound(ModSounds.TRAPDOOR_OPEN.get(), 1.0F, 1.0F);
                break;
            case "guano":
                player.playSound(SoundEvents.HONEY_BLOCK_PLACE, 1.0F, 1.0F);
                break;

        }
    }
}