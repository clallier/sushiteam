package game.behavior.skill;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.Entity;

public class Dodge extends Skill{
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		cooldown = 2000;
	}
	
	@Override
	protected void execute() {
		int sgn = 1;
		if(MathUtils.randomBoolean())
			sgn = -1;
		Vector2 dir = new Vector2();
		Vector2 vel = mEntity.getBody().getLinearVelocity();
		if(vel.x != 0){
			dir.y = sgn*100;
			dir.x = 1;
		}else{
			dir.x = sgn*100;
			dir.y = 1;
		}
		mEntity.getBody().applyLinearImpulse(dir, mEntity.getBody().getLocalCenter(), true);
	}
	
	@Override
	protected void end() {
		
	}

}
