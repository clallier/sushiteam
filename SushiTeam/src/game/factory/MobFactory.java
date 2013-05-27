package game.factory;

import game.Constants.MobDrop;
import game.entity.Boss;
import game.entity.Mob;

public class MobFactory {
	public static Mob create(MobDrop m) {
		if(m == MobDrop.Boss)
			return new Boss(0);
		else return new Mob();
	}
}
