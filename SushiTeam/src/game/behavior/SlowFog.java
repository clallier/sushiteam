package game.behavior;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.collision.FOV;
import game.constants.Constants;
import game.entity.Flame;
import game.message.SpeedStimMsg;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class SlowFog extends FOV{
	float nbP = 2;float power = 4;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		ennemy = true;
		askSensor = true;
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		super.onCollisionEnd(otherId);
		if(!ennemies.contains(otherId,false))
			mSimController.sendMessage(new SpeedStimMsg(otherId, 1));
	}
	
	@Override
	public void update(float dTime) {
		for (int  id : ennemies) {
			mSimController.sendMessage(new SpeedStimMsg(id, Constants.FogSlow));
		}
		for(int i = 1;i < nbP;i++){
			float a = MathUtils.random()*MathUtils.PI*2;
			Vector2 pos = new Vector2(mEntity.getBody().getPosition());
			float cos = MathUtils.cos(a*i);
			float sin = MathUtils.sin(a*i);
			pos.x += (mEntity.getSize().x+1)*cos;
			pos.y += (mEntity.getSize().y+1)*sin;
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			Flame p = (Flame) mSimController.createParticle(new Flame(500,mEntity), pos);
			p.dammage.setDammage(0);
			p.getBody().setLinearVelocity(vel.add(mEntity.getBody().getLinearVelocity()));
			p.getBody().setTransform(pos, a);
		}
	}
	
	@Override
	public void dispose() {
		super.dispose();
		for (int  id : ennemies) {
			mSimController.sendMessage(new SpeedStimMsg(id, 1));
		}
	}
}
