package win.korowin.monsters_in_the_closet_reborn;

import net.neoforged.fml.common.Mod;

import net.minecraft.world.entity.monster.Monster;

import java.util.ArrayList;
import java.util.List;

@Mod(MonstersintheClosetReborn.MODID)
public class MonstersintheClosetReborn {
    public static final String MODID = "monsters_in_the_closet_reborn";
	public static int duration = -1;

	public static List<Monster> list = new ArrayList<>();

	public MonstersintheClosetReborn() {
	}
}
