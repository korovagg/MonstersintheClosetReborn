package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersInTheClosetReborn;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

	/**
	 * Forces the "glowing outline" rendering for hostiles tracked by the mod.
	 */
	@Inject(method = "hasOutline", at = @At("RETURN"), cancellable = true)
	private void monstersInTheClosetReborn$showOutline(Entity entity, CallbackInfoReturnable<Boolean> info) {
		if (entity instanceof HostileEntity && MonstersInTheClosetReborn.list.contains(entity)) {
			info.setReturnValue(true);
		}
	}
}

