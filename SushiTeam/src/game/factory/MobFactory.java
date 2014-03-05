package game.factory;

import game.constants.Constants.MobType;
import game.entity.mobs.Boss;
import game.entity.mobs.Kraken;
import game.entity.mobs.Leader;
import game.entity.mobs.Leek;
import game.entity.mobs.LeekHaste;
import game.entity.mobs.Mob;
import game.entity.mobs.Mushroom;
import game.entity.mobs.Potatoe;
import game.entity.mobs.Tomato;

public class MobFactory {
	
	/*leader, leek, Tomato, Potato, Mushroom, Boss*/
	public static Mob create(MobType m) {
		if(m == MobType.boss)
			return new Boss(0);
		
		else if (m == MobType.leader)
			return new Leader();

		else if (m == MobType.mushroom)
			return new Mushroom();

		else if (m == MobType.tomato)
			return new Tomato();

		else if (m == MobType.potatoe)
			return new Potatoe();
		
		else if (m == MobType.leekHaste)
			return new LeekHaste();
		
		else if (m == MobType.kraken)
			return new Kraken();

		else /*if (m == MobType.leek)*/
			return new Leek();
	}
}
