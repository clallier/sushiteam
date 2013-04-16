package game.state;

import engine.Entity;
import game.behavior.collision.FOV;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class Attacking extends EntityState{

	FOV fov;
	private Entity target;
	
	public Attacking() {
		super();
	}

	public Attacking(Entity e,FOV fov){
		super(e);
		this.fov = fov;
	}
	
	@Override
	public void onEnter() {
		 target = getSimulation().getEntity(fov.getFirstTarget());
	}

	@Override
	public void onExit() {
		mEntity.getBody().setAngularVelocity(0);
	}

	@Override
	public void onUpdate(float dTime) {
		if(target != null){
			Vector2 pos = target.getBody().getPosition();
			Vector2 mypos = mEntity.getBody().getPosition();
			pos.x -= mypos.x;
			pos.y -= mypos.y;
			float a = MathUtils.atan2(pos.y, pos.x);
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(), a);
		}
	}

}
