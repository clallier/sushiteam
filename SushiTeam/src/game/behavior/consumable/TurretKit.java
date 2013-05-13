package game.behavior.consumable;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.Entity;
import game.Textures;
import game.entity.Turret;

public class TurretKit extends Consumable{
	
	public TurretKit() {
		weaponTexture = Textures.turret;
	}

	@Override
	protected boolean use() {
		try {
			Entity e = mSimController.createEntity(Turret.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = e.getBody();
			Vector2 pos = src.getPosition();
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (mEntity.getSize().x+1)*cos;
			pos.y += (mEntity.getSize().x+1)*sin;
			b.setTransform(pos, src.getAngle());
			
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
	}

}
