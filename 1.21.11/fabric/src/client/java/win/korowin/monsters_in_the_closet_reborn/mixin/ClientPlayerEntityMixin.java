package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersInTheClosetReborn;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

	/**
	 * Decrements the client-side highlight timer and clears the outline list when expired.
	 */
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

