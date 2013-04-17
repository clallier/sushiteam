package game.state;

import engine.Entity;
import engine.message.FireMessage;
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
		getSimulation().sendMessage(new FireMessage(mEntity.getId()));
	}

	@Override
	public void onExit() {
		mEntity.getBody().setAngularVelocity(0);
		getSimulation().sendMessage(new FireMessage(mEntity.getId()));
	}

	@Override
	public void onUpdate(float dTime) {
		if(target != null){
			Vector2 pos = target.getBody().getPosition();
			Vector2 mypos = mEntity.getBody().getPosition();
			pos.x -= mypos.x;
			pos.y -= mypos.y;
			float a = MathUtils.atan2(pos.y, pos.x);
			float a0 = mEntity.getBody().getAngle();
			if(a < 0)
				a += MathUtils.PI2;
			float diff = a-a0;
			if(diff > MathUtils.PI || diff < -MathUtils.PI){
				if(diff > 0)
					diff -= MathUtils.PI2;
				else
					diff = MathUtils.PI2 - diff;
			}
			System.out.println(a0 + " " + a + " " +diff);
			mEntity.getBody().setAngularVelocity(MathUtils.PI2*diff);
		}
	}

}
