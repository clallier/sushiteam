package game.behavior;

import com.badlogic.gdx.scenes.scene2d.ui.Image;

import engine.SimulationRenderer.Layer;
import engine.defines.EngineValues;

public class DropBodyOnDeath extends DropOnDeath {
	String texture;
	Image img = null;
	
	public DropBodyOnDeath(String texture) {
		super();
		this.texture = texture;
	}

	@Override
	protected void drop() {
		img = new Image(mSimController.getSimulationRenderer().getSkin().getDrawable(texture));
		
		if(img != null) {
			float w = img.getWidth()/2;
			float h = img.getHeight()/2;
			float s = EngineValues.bodyScale;
			img.setOrigin(w,h);
			
			img.setPosition((mEntity.getAbsolutePosition().x) * s-w, 
							(mEntity.getAbsolutePosition().y) * s-h);
			
			mSimController.addActorToCurrentScene(img, Layer.ActorBG);
		}
		super.drop();
	}
}
