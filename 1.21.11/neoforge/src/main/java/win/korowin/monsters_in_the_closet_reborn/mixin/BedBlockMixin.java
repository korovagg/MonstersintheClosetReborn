package win.korowin.monsters_in_the_closet_reborn.mixin;

import win.korowin.monsters_in_the_closet_reborn.MonstersintheClosetReborn;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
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
	 * Tracks the bed position and, when sleep fails due to nearby monsters, captures the exact mobs to outline.
	 */
	@Inject(
		method = "lambda$useWithoutItem$2",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;displayClientMessage(Lnet/minecraft/network/chat/Component;Z)V")
	)
	private static void monstersInTheClosetReborn$trackDangerousSleep(Player player, Component message, CallbackInfo ci) {
		if (!(message.getContents() instanceof TranslatableContents tc) || !tc.getKey().equals("block.minecraft.bed.not_safe")) {
			return;
		}

		if (blockPos != null && player.level() instanceof ServerLevel level) {
			Vec3 vec3d = Vec3.atBottomCenterOf(blockPos);
			List<Monster> list = level.getEntitiesOfClass(
				Monster.class,
				new AABB(
					vec3d.x() - 8.0D,
					vec3d.y() - 5.0D,
					vec3d.z() - 8.0D,
					vec3d.x() + 8.0D,
					vec3d.y() + 5.0D,
					vec3d.z() + 8.0D
				),
				monster -> monster.isPreventingPlayerRest(level, player)
			);

			if (!list.isEmpty()) {
				MonstersintheClosetReborn.duration = 60;
				MonstersintheClosetReborn.list = list;
			}
		}
	}

	/**
	 * Captures the bed position when the player interacts with a bed.
	 */
	@Inject(method = "useWithoutItem", at = @At("HEAD"))
	public void monstersInTheClosetReborn$onUse(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
		blockPos = pos;
	}
}
