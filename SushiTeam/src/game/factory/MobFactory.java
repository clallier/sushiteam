package game.factory;

import game.Constants.MobType;
import game.entity.mobs.Boss;
import game.entity.mobs.Mob;

public class MobFactory {
	public static Mob create(MobType m) {
		if(m == MobType.Boss)
			return new Boss(0);
		else return new Mob();
	}
}
