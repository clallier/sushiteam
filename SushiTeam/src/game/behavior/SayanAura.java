package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.behavior.tools.Acceleration;
import engine.entity.Particle;

public class SayanAura extends Behavior{
	int nbP = 10;
	float p = 0.3f;
	float time = 30000000;
	@Override
	public void update(float dTime) {
		if(time < 0){
			mEntity.removeBehavior(this);
		}
		time -= dTime;
		for(int i = 0;i < nbP;i++){
			if(MathUtils.random() < p){
				Vector2 p = new Vector2(mEntity.getBody().getPosition());
				Vector2 v = new Vector2();
				p = p.add(0,-mEntity.getSize().y-0.5f);
				v.y = 5;
				float f = MathUtils.random.nextFloat()*20 - 10f;
				v.x = f;

				Particle pa = (Particle) mSimController.createParticle(new Particle(0.5f,200),p);
				pa.getBody().setLinearVelocity(mEntity.getBody().getLinearVelocity());
				Acceleration a = (Acceleration) pa.createBehavior(new Acceleration());
				a.setAcc(150);
				a.setAngle(MathUtils.PI/2);
				pa.getBody().applyLinearImpulse(v, pa.getBody().getLocalCenter(), true);

			}
		}
	}

}
