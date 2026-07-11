package win.korowin.monsters_in_the_closet_reborn;

import net.fabricmc.api.ModInitializer;
import net.minecraft.entity.mob.HostileEntity;

import java.util.ArrayList;
import java.util.List;

public class MonstersInTheClosetReborn implements ModInitializer {
	public static final String MOD_ID = "monsters_in_the_closet_reborn";

	public static int duration = -1;

	public static List<HostileEntity> list = new ArrayList<>();

	/**
	 * Initializes the mod.
	 */
	@Override
	public void onInitialize() {
	}
}
