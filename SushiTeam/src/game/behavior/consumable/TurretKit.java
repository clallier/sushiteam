package game.behavior.consumable;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.Entity;
import game.entity.Turret;

public class TurretKit extends Consumable{

	@Override
	protected void use() {
		try {
			Entity e = mSimController.createEntity(Turret.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = e.getBody();
			Vector2 pos = src.getPosition();
			//TODO Fire position?
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (3)*cos;
			pos.y += (3)*sin;
			b.setTransform(pos, src.getAngle());
			
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
