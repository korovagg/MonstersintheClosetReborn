package win.korowin.monsters_in_the_closet_reborn.client.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersInTheClosetReborn;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	public void monstersInTheClosetReborn$tick(CallbackInfo info) {
		if (MonstersInTheClosetReborn.duration == 0) {
			MonstersInTheClosetReborn.list = new ArrayList<>();
		}

		if (MonstersInTheClosetReborn.duration >= 0) {
			MonstersInTheClosetReborn.duration--;
		}
	}
}
