package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.SimulationController;
import engine.behavior.Behavior;
import engine.entity.Entity;

public class Oscilate extends Behavior{

	Vector2 center;
	boolean xy;
	float amp;
	float dec;
	private Body body;
	
	public Oscilate(Vector2 center, boolean xy, float amp, float dec) {
		super();
		this.center = center;
		this.xy = xy;
		this.amp = amp;
		this.dec = dec;
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		body = mEntity.getBody();
	}


	@Override
	public void update(float dTime) {
		Vector2 force = new Vector2();
		Vector2 damping = body.getLinearVelocity();
		if(xy){
			damping.x*=-dec;
			damping.y = 0;
			force.x = amp*(center.x-mEntity.getRelativePosition().x);
		}else{
			damping.y*=-dec;
			damping.x = 0;
			force.y = amp*(center.y-mEntity.getRelativePosition().y);
		}
		body.applyForceToCenter(force, true);
		body.applyForceToCenter(damping, true);
		
	}

}
