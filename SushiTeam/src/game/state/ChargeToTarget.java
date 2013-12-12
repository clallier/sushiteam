package game.state;

import engine.entity.Entity;
import game.behavior.collision.FOV;
import game.constants.Constants;

import com.badlogic.gdx.math.Vector2;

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
	
	@Override
	public void onUpdate(float dTime) {
		super.onUpdate(dTime);
		Entity e =  getSimulation().getEntity(fov.getFirstTarget());
		if(e != null){
			pos.x = e.getBody().getPosition().x;
			pos.y = Constants.worldw/2;
		}
	}


}
