package game.behavior.consumable;

import game.Textures;
import game.entity.ExtWall;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class Barricade extends Consumable{
	
	public Barricade() {
		weaponTexture = Textures.GUIbarricade;
	}
	
	@Override
	protected boolean use() {
		try {
			ExtWall e = mSimController.createEntity(ExtWall.class.getName(), 0, 0);
			e.setSize(3, 1);
			Body src = mEntity.getBody();
			Body b = e.getBody();
			Vector2 pos = src.getPosition();
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (mEntity.getSize().x+ 1 + e.getSize().x)*cos;
			pos.y += (mEntity.getSize().y+1+ e.getSize().y)*sin;
			b.setTransform(pos, src.getAngle()+MathUtils.PI/2);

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
