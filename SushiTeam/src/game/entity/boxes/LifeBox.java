package game.entity.boxes;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.collision.collectable.LifeContainer;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class LifeBox extends Box{
	LifeContainer life;
	public LifeBox(int l){
		 life = new LifeContainer(l);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		OrientedAnim animName = Models.lifeCrate; 
		createBehavior(life);
		r.setTexture(animName);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",animName);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}
	
}
