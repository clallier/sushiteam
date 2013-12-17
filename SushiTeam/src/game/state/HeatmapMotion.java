
package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import game.behavior.Heatmap;
import game.entity.SushiHero;

public class HeatmapMotion extends MoveState{

	SushiHero target;
	
	public HeatmapMotion(Entity e) {
		super(e);
	}

	@Override
	public MoveState getClone() {
		return new HeatmapMotion(mEntity);
	}

	@Override
	public void onExit() {
		
	}

	@Override
	public void onUpdate(float dTime) {
		updateTarget();
		updateDirection();
	}

	private void updateDirection() {
		Heatmap m = getSimulation().getMap().getHeatMap();
		//m.printArea(mEntity.getBodyCenter());
		Vector2 v = m.getVector(mEntity.getBodyCenter());
		if(v != null)
			sendMessage(v, false, false);
	}


	private void updateTarget() {
		target = (SushiHero) getSimulation().getPlayers().get(0);
	}

}
