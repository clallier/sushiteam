package game.factory;

import game.SubWaveInfos;
import game.constants.Constants.MobType;
import game.constants.Constants.WaveType;

public class WaveFactory {

	/* BomberWave, HordeWave, SpitterWave, SplatcherWave, HasteWave, MasherWave, RallyWave, BossWave */
	public static SubWaveInfos create(WaveType t, int size) {
		SubWaveInfos g = new SubWaveInfos(size);
		
		//TODO checker les States et Bahavior pour chaques type de mobs
		// Tomato : MobSucide + HeatMapMotion
		// Leek : HeatMapMotion
		// Leek Haste : HeatMapMotion + Haste 
		// Leader HeatmapMotion + LeaderBehavior
		// Mushroom : Skill skill = new FireWeapon(new Spit()); skill.setCooldown(3000); skill.setExecTime(100); 
		// Tomato : MobSuscide
		// Potatoe Fog : FogAura 
		
		// BomberWave : only tomatoes
		if(t == WaveType.BomberWave)
			g.add(MobType.tomato, 1f);
		
		// HordeWave : Leeks + leaders
		else if (t == WaveType.HordeWave) {
			g.add(MobType.leek, 1f);
			g.add(MobType.leader, .2f); // 20% to spawn a leader
		}
		
		// BossWave
		else if (t == WaveType.BossWave)
			g.add(MobType.boss, 1f);

		// Mushrooms 
		else if(t == WaveType.SpitterWave)
			g.add(MobType.mushroom, 1f);
		
		// Leek Haste
		else if(t == WaveType.HasteWave)
				g.add(MobType.leekHaste, 1f);
		
		// Potatoe fog 
		else if(t == WaveType.MasherWave)
			g.add(MobType.potatoe, 1f);
		
		else if(t == WaveType.Kraken) {
			g.add(MobType.tomato, 1f);
			g.add(MobType.leader, 0.8f);
			g.add(MobType.leek, 0.2f);
		}
		
		return g;
	}
}
