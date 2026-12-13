package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersintheClosetReborn;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

	/**
	 * Decrements the client-side highlight timer and clears the outline list when expired.
	 */
	@Inject(method = "tick", at = @At("HEAD"))
	public void monstersInTheClosetReborn$tick(CallbackInfo info) {
		if (MonstersintheClosetReborn.duration == 0) {
			MonstersintheClosetReborn.list = new ArrayList<>();
		}

		if (MonstersintheClosetReborn.duration >= 0) {
			MonstersintheClosetReborn.duration--;
		}
	}
}
