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
			img.setOrigin(img.getWidth()/2,img.getHeight()/2);
			img.setPosition(mEntity.getRelativePosition().x * EngineValues.bodyScale, 
					mEntity.getRelativePosition().y * EngineValues.bodyScale);
			mSimController.addActorToCurrentScene(img, Layer.ActorBG);
		}
		super.drop();
	}
}
