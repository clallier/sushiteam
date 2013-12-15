package game.behavior.consumable;

import game.constants.Textures;
import game.entity.PheromonVial;
import game.message.PheromoneMessage;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class Pheromon extends Consumable{

	public Pheromon(){
		super();
		weaponTexture = Textures.GUIpheromon;
	}
	
	@Override
	protected boolean use() {
		PheromonVial p = (PheromonVial) mSimController.registerEntity(new PheromonVial(), 0, 0);
		Vector2 pos = mEntity.getRelativePosition();
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		pos.x += (4)*cos;
		pos.y += (4)*sin;
		p.setLocalTransform(pos, mEntity.getBody().getAngle());
		p.getBody().setAngularVelocity(10);
		Vector2 vel = new Vector2((float)(8*cos),(float)(8*sin));
		p.getBody().setLinearVelocity(vel.add(mEntity.getBody().getLinearVelocity()));
		mSimController.sendMessage(new PheromoneMessage(p.getId()));
		return true;
	}

	@Override
	public String getName() {
		return "Vegie love juice \n(Attracts ennemies)";
	}
	
}
