package game.entity.boxes;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.collision.collectable.StimContainer;
import game.behavior.stim.Stim;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class StimBox extends Box{
	
	Stim s;
	private StimContainer cont;
	
	@Override
	protected void initActions() {
		super.initActions();
		cont = (StimContainer) createBehavior(new StimContainer());
		setStim(s);
		r.setTexture(s.getTextureName());
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",s.getTextureName());
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}
	
	
	
	public void setStim(Stim s){
		this.s = s;
		if(cont != null){
			cont.setStim(s);
			//r.setTexture(s.getTextureName());
		}
	}	
}
