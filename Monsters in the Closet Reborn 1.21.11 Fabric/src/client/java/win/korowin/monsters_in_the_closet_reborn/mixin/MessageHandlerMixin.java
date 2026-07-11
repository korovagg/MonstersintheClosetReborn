package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersInTheClosetReborn;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MessageHandler.class)
public class MessageHandlerMixin {

	@Shadow
	@Final
	private MinecraftClient client;

	/**
	 * Client-only fallback: listens for the "bed not safe" message and highlights nearby hostiles briefly.
	 */
	@Inject(
		method = "onGameMessage",
		at = @At(
			value = "INVOKE",
			shift = At.Shift.BEFORE,
			target = "Lnet/minecraft/client/gui/hud/InGameHud;setOverlayMessage(Lnet/minecraft/text/Text;Z)V"
		)
	)
	private void monstersInTheClosetReborn$interceptDangerousSleepMessage(Text message, boolean overlay, CallbackInfo ci) {
		if (client.player == null || client.world == null ||
			!(message.getContent() instanceof TranslatableTextContent ttc) ||
			!ttc.getKey().equals("block.minecraft.bed.not_safe")
		) {
			return;
		}

		Vec3d vec3d = Vec3d.ofBottomCenter(client.player.getBlockPos());
		List<HostileEntity> list = client.world.getNonSpectatingEntities(
			HostileEntity.class,
			new Box(
				vec3d.getX() - 8.0D,
				vec3d.getY() - 5.0D,
				vec3d.getZ() - 8.0D,
				vec3d.getX() + 8.0D,
				vec3d.getY() + 5.0D,
				vec3d.getZ() + 8.0D
			)
		);

		if (!list.isEmpty()) {
			MonstersInTheClosetReborn.duration = 60;
			MonstersInTheClosetReborn.list = list;
		}
	}
}

