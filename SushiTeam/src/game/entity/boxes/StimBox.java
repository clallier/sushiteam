package game.entity.boxes;

import game.behavior.collision.collectable.StimContainer;
import game.behavior.stim.Stim;

public class StimBox extends Box{
	
	Stim s;
	private StimContainer cont;
	
	@Override
	protected void initActions() {
		super.initActions();
		cont = (StimContainer) createBehavior(new StimContainer());
		setStim(s);
		r.setTexture(s.getTextureName());
	}
	
	
	
	public void setStim(Stim s){
		this.s = s;
		if(cont != null){
			cont.setStim(s);
			//r.setTexture(s.getTextureName());
		}
	}	
}
