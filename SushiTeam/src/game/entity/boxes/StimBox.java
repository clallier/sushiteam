package game.entity.boxes;

import game.Textures;
import game.behavior.collision.collectable.StimContainer;
import game.behavior.stim.Stim;

import com.badlogic.gdx.graphics.Color;

public class StimBox extends Box{
	
	Stim s;
	private StimContainer cont;
	
	@Override
	protected void initActions() {
		super.initActions();
		cont = (StimContainer) createBehavior(new StimContainer());
		setStim(s);
		r.setTexture(Textures.laserCrate);
	}
	
	
	
	public void setStim(Stim s){
		this.s = s;
		if(cont != null){
			cont.setStim(s);
			setColor();
		}
	}



	private void setColor() {
		if(s.getText().contains("overdrive"))
			r.setColor(Color.RED);
		else
			r.setColor(Color.YELLOW);
	}
	
}
