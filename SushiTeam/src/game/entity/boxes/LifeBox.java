package game.entity.boxes;

import com.badlogic.gdx.utils.ObjectMap;

import engine.OrientedAnim;
import game.Models;
import game.behavior.AnimSwapper;
import game.behavior.collision.collectable.LifeContainer;

public class LifeBox extends Box{

	@Override
	protected void initActions() {
		super.initActions();
		OrientedAnim animName = Models.lifeCrate; 
		createBehavior(new LifeContainer());
		r.setOrientedTexture(animName);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",animName);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}
	
}
