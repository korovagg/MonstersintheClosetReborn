package win.korowin.monsters_in_the_closet_reborn;

import net.fabricmc.api.ModInitializer;

import net.minecraft.world.entity.monster.Monster;

import java.util.ArrayList;
import java.util.List;

public class MonstersInTheClosetReborn implements ModInitializer {
	public static final String MOD_ID = "monsters_in_the_closet_reborn";

	public static int duration = -1;

	public static List<Monster> list = new ArrayList<>();

	@Override
	public void onInitialize() {
	}
}
