package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersintheClosetReborn;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {

	/**
	 * Forces the glowing-outline render for monsters tracked by the mod.
	 */
	@Inject(method = "shouldEntityAppearGlowing", at = @At("RETURN"), cancellable = true)
	private void monstersInTheClosetReborn$showOutline(Entity entity, CallbackInfoReturnable<Boolean> info) {
		if (entity instanceof Monster && MonstersintheClosetReborn.list.contains(entity)) {
			info.setReturnValue(true);
		}
	}
}
