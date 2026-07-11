package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersInTheClosetReborn;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(BedBlock.class)
public class BedBlockMixin {

	@Unique
	private static BlockPos blockPos = null;

	/**
	 * Tracks the sleep-fail position and collects the exact hostiles preventing sleep on the integrated server.
	 */
	@Inject(
		method = "method_55767",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;sendMessage(Lnet/minecraft/text/Text;Z)V")
	)
	private static void monstersInTheClosetReborn$trackDangerousSleep(PlayerEntity player, PlayerEntity.SleepFailureReason reason, CallbackInfo info) {
		if (reason != PlayerEntity.SleepFailureReason.NOT_SAFE) {
			return;
		}

		if (blockPos != null && player instanceof ServerPlayerEntity serverPlayer) {
			Vec3d vec3d = Vec3d.ofBottomCenter(blockPos);
			List<HostileEntity> list = player.getEntityWorld().getEntitiesByClass(
				HostileEntity.class,
				new Box(
					vec3d.getX() - 8.0D,
					vec3d.getY() - 5.0D,
					vec3d.getZ() - 8.0D,
					vec3d.getX() + 8.0D,
					vec3d.getY() + 5.0D,
					vec3d.getZ() + 8.0D
				),
				hostileEntity -> hostileEntity.isAngryAt(serverPlayer.getEntityWorld(), serverPlayer)
			);

			if (!list.isEmpty()) {
				MonstersInTheClosetReborn.duration = 60;
				MonstersInTheClosetReborn.list = list;
			}
		}
	}

	/**
	 * Captures the bed position right before sleeping begins.
	 */
	@Inject(method = "onUse", at = @At("HEAD"))
	public void monstersInTheClosetReborn$onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit, CallbackInfoReturnable<ActionResult> info) {
		blockPos = pos;
	}
}

