package game.state;

import engine.entity.Entity;
import game.behavior.collision.FOV;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class Attacking extends EntityState {

	FOV fov;
	private Entity target;
	float PI2 = MathUtils.PI * 2;


	public Attacking(Entity e,FOV fov){
		super(e);
		this.fov = fov;
	}

	@Override
	public void onEnter() {
		target = getSimulation().getEntity(fov.getFirstTarget());
		sendMessage(new Vector2(), true, false); 
	}

	@Override
	public void onExit() {
		mEntity.getBody().setAngularVelocity(0);
		sendMessage(new Vector2(), false, false);
	}

	@Override
	public void onUpdate(float dTime) {
//		if(target != null){
//			Vector2 pos = target.getBody().getPosition();
//			Vector2 mypos = mEntity.getBody().getPosition();
//			pos.x -= mypos.x;
//			pos.y -= mypos.y;
//			float a = MathUtils.atan2(pos.y, pos.x);
//			float a0 = mEntity.getBody().getAngle();
//			if(a < 0)
//				a += PI2;
//			float diff = a-a0;
//			if(diff > MathUtils.PI || diff < -MathUtils.PI){
//				if(diff > 0)
//					diff -= PI2;
//				else
//					diff = PI2 - diff;
//			}
//			mEntity.getBody().setAngularVelocity(PI2*diff);
//		}
//		mEntity.updateOrient(mEntity.getBody().getAngle());

	}

}
