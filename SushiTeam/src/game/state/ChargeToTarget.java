package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import game.Constants;
import game.behavior.collision.FOV;

public class ChargeToTarget extends ChargeTo {

	private FOV fov;

	public ChargeToTarget(Entity e, FOV fov) {
		super(e);
		this.fov = fov;
		pos = new Vector2();
	}

	@Override
	public void onEnter() {
		super.onEnter();
		Entity e =  getSimulation().getEntity(fov.getFirstTarget());
		if(e != null){
			pos.x = e.getBody().getPosition().x;
			pos.y = Constants.worldw/2;
		}
	}
	
	@Override
	public void onExit() {
	}


}
