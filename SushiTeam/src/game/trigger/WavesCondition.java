package game.trigger;

import engine.entity.CenteredNotification;
import engine.message.PlaySound;
import engine.trigger.ConditionTrigger;
import game.behavior.SpawnPoint;
import game.constants.Sounds;
import game.constants.Strings;
import game.entity.WaveController;
import game.levels.GameLevel;
import game.scene.GameScene;

public class WavesCondition extends ConditionTrigger{

	WaveController waves;
	GameLevel lvl;

	public WavesCondition (GameLevel lvl, WaveController w) {
		this.lvl = lvl;
		this.waves = w;
	}
	
	@Override
	public boolean isVerified() {
		
		if(lvl.getWaveCount() <= waves.getWaveId()) {
			for(SpawnPoint p : waves.getSpawnpoints()) {
				if(p.isOver() == false) {
					return false;
				}
			}
			return true;
		}
		return false;
	}

	@Override
	public boolean exec() {
		if(mSimController.getActiveScene() instanceof GameScene) {
			GameScene sc = (GameScene) mSimController.getActiveScene();
			sc.endOflvl();
			mSimController.sendMessage(new PlaySound(Sounds.rocketHit));
			mSimController.registerEntity(new CenteredNotification(Strings.victory), 0, 0);
			System.out.println("EOLvl");
		}
		return true;
	}
}
