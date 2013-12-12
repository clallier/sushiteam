package game.behavior.consumable;

import game.constants.Textures;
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
		Vector2 pos = new Vector2(mEntity.getBody().getPosition());
		float a = mEntity.getAngle();
		Mine m = (Mine) mSimController.createEntity(new Mine(mEntity),0, 0);
		float cos = MathUtils.cos(a);
		float sin = MathUtils.sin(a);
		pos.x += (mEntity.getSize().x+ 5 + m.getSize().x)*cos;
		pos.y += (mEntity.getSize().y+ 5 + m.getSize().y)*sin;
		m.getBody().setTransform(pos, a);
		return true;	
	}
	
	@Override
	public String getName() {
		return "Landmine";
	}
}
