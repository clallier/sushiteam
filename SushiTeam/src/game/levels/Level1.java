package game.levels;

import game.conditions.CleanWavesCondition;
import game.constants.Constants.DropType;
import game.constants.Constants.WaveType;


public class Level1 extends GameLevel {
	
	public Level1() {
		// 25 x 22               1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25
		super("", new int[][]{	{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},	// 1
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 2
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 3 
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 4
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 5
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 6
				                {1, 0, 0, 0, 0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 1},	// 7
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 5, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 1},	// 8
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 1},	// 9
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 6},	// 10
				                {1, 4, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 4, 6},	// 11
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 6},	// 12
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 1},	// 13
				                {1, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 1},	// 14
				                {1, 0, 0, 0, 0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 1},	// 15
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 16
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 17
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 18
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 19
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 20
				                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},	// 21
				                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}});	// 22
		
		
		// 3 waves, 2 subwaves each
		beginWave();
		addSubWave(1, WaveType.HordeWave, DropType.none, new DropType[]{	DropType.life,
																			DropType.life,
																			DropType.Barricade, 
																			DropType.Barricade,
																			DropType.Barricade});
//		addSubWave(10, WaveType.HordeWave, DropType.DualGun, new DropType[]{DropType.life,
//																			DropType.life,
//																			DropType.Barricade, 
//																			DropType.Barricade,
//																			DropType.TurretKit,
//																			DropType.TurretKit});
//		endWave();
//		
//		beginWave();
//		addSubWave(20, WaveType.HordeWave, DropType.stim, new DropType[]{	DropType.life,
//																			DropType.life,
//																			DropType.Barricade, 
//																			DropType.TurretKit,
//																			DropType.Barricade});
//		addSubWave(10, WaveType.HasteWave, DropType.none, new DropType[]{DropType.life,
//																		DropType.life,
//																		DropType.Barricade, 
//																		DropType.Barricade,
//																		DropType.TurretKit,
//																		DropType.TurretKit});
//		
//		endWave();
//		beginWave();
//		addSubWave(100, WaveType.HordeWave, DropType.none, new DropType[]{DropType.life});
//		addSubWave(100, WaveType.HordeWave, DropType.life, new DropType[]{DropType.life, DropType.stim});
//		endWave();
//		
		// victory condition
		setVictoryCondition(new CleanWavesCondition(), DropType.SMG);
	}

}
