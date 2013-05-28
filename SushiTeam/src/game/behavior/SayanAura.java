package game.behavior;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import game.entity.Particle;

public class SayanAura extends Behavior{
	int nbP = 10;
	float p = 0.1f;
	@Override
	public void update(float dTime) {
		for(int i = 0;i < nbP;i++){
			if(MathUtils.random() < p){
				Vector2 p = new Vector2(mEntity.getBody().getPosition());
				Vector2 v = new Vector2();
				p = p.add(0,-mEntity.getSize().y);
				float f = MathUtils.random.nextFloat()*20 - 10f;
				v.x = f;
				Color c = Color.WHITE;
				if(MathUtils.randomBoolean())
					c = Color.CYAN;
				
				Particle pa = (Particle) mSimController.createEntity(new Particle(0.7f,c,200),p);
				pa.getBody().setLinearVelocity(mEntity.getBody().getLinearVelocity());
				Acceleration a = (Acceleration) pa.createBehavior(new Acceleration());
				a.setAcc(150);
				a.setAngle(MathUtils.PI/2);
				pa.getBody().applyLinearImpulse(v, pa.getBody().getLocalCenter());
				
			}
		}
	}

}
