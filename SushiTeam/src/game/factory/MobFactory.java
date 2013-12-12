package game.factory;

import game.constants.Constants.MobType;
import game.entity.Boss;
import game.entity.Mob;

public class MobFactory {
	public static Mob create(MobType m) {
		if(m == MobType.Boss)
			return new Boss(0);
		else return new Mob();
	}
}
