package game.behavior.weapon;

import game.entity.Mine;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class MineLauncher extends Weapon{

	@Override
	protected float getShotPerSec() {
		return 1;
	}

	@Override
	protected boolean fire() {
		Vector2 pos = mEntity.getBody().getPosition();
		float a = mEntity.getBody().getAngle();
		 try {
			Mine m = mSimController.createEntity(Mine.class.getName(),0, 0);
			float cos = MathUtils.cos(a);
			float sin = MathUtils.sin(a);
			pos.x += (1.5+ 3.2)*cos;
			pos.y += (1.5+ 3.2)*sin;
			m.getBody().setTransform(pos, a);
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
