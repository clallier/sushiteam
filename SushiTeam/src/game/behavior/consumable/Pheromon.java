package game.behavior.consumable;

import engine.behavior.Box2DRenderer;
import game.Textures;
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
		PheromonVial p = null;
		try {
			p = mSimController.createEntity(PheromonVial.class.getName(), 0, 0);
			p.setRenderer(Box2DRenderer.class.getName());
			Body src = mEntity.getBody();
			Body b = p.getBody();
			Vector2 pos = src.getPosition();
			//TODO Fire position?
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (4)*cos;
			pos.y += (4)*sin;
			b.setTransform(pos, src.getAngle());
			b.setAngularVelocity(10);
			Vector2 vel = new Vector2((float)(8*cos),(float)(8*sin));
			b.setLinearVelocity(vel.add(mEntity.getBody().getLinearVelocity()));
			mSimController.sendMessage(new PheromoneMessage(p.getId()));
			return true;
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return false;
	}

}
