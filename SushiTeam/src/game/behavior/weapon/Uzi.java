package game.behavior.weapon;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.behavior.Box2DRenderer;
import game.behavior.Temporary;
import game.entity.Bullet;

public class Uzi extends Weapon {

	int power = 30000000;
	
	@Override
	protected boolean fire() {
		try {
			Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
			bullet.setRenderer(Box2DRenderer.class.getName());
			
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			Vector2 pos = src.getPosition();
			//TODO Fire position?
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			System.out.println(cos + " " + sin + " " + src.getAngle());
			pos.x += (3)*cos;
			pos.y += (3)*sin;
			b.setTransform(pos, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			Temporary t = bullet.createBehavior(Temporary.class.getName());
			t.setTimer(3000f);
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
