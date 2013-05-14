package game.behavior.consumable;

import game.Textures;
import game.entity.Mine;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class MineLauncher extends Consumable{

	public MineLauncher(){
		super();
		weaponTexture = Textures.GUImine;
	}
	
	@Override
	protected boolean use() {
		Vector2 pos = mEntity.getBody().getPosition();
		float a = mEntity.getBody().getAngle();
		 try {
			Mine m = mSimController.createEntity(Mine.class.getName(),0, 0);
			float cos = MathUtils.cos(a);
			float sin = MathUtils.sin(a);
			pos.x += (mEntity.getSize().x+ 5 + m.getSize().x)*cos;
			pos.y += (mEntity.getSize().y+ 5 + m.getSize().y)*sin;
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
