package game.entity.boxes;

import game.Textures;
import game.behavior.collision.collectable.StimContainer;
import game.behavior.stim.Stim;

public class StimBox extends Box{
	
	Stim s;
	private StimContainer cont;
	
	@Override
	protected void initActions() {
		super.initActions();
		cont = (StimContainer) createBehavior(new StimContainer());
		cont.setStim(s);
		r.setTexture(Textures.laserCrate);
	}
	
	
	
	public void setStim(Stim s){
		this.s = s;
		if(cont != null)
			cont.setStim(s);
	}
	
}
