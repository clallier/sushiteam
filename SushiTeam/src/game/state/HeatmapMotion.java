
package game.state;

import engine.entity.Entity;
import game.behavior.HeatActor;
import game.behavior.Heatmap;
import game.entity.SushiHero;

import com.badlogic.gdx.math.Vector2;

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
		Vector2 pos = ((HeatActor) mEntity).getCenterOfHeat();
		Vector2 v = m.getVector(pos);
		m.printArea(pos);

		if(v != null)
			sendMessage(v, false, false);
	}


	private void updateTarget() {
		target = (SushiHero) getSimulation().getPlayers().get(0);
	}

}
