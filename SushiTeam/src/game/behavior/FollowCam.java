package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.defines.EngineValues;
import game.Constants;

public class FollowCam extends Behavior{

	@Override
	public void update(float dTime) {
		float w = EngineValues.viewportW;
		float h = EngineValues.viewportH;
		int ww = (int) (Constants.worldw*mEntity.getScaleFactor());
		int wh = (int) (Constants.worldh*mEntity.getScaleFactor());
		Vector2 pos = mEntity.getBody().getPosition().cpy();
		pos.mul(mEntity.getScaleFactor());
		
		if(ww > w){
			if(pos.x+w/2 > ww+Constants.menuH/4){
				pos.x = ww-w/2+Constants.menuH/4;
			}
			if(pos.x-w/2 < 0-Constants.menuH/2){
				pos.x = w/2-Constants.menuH/2;
			}
		}else{
			pos.x = ww/2;
		}
		if(wh > h){
			if(pos.y+h/2 > wh){
				pos.y = wh-h/2;
			}
			if(pos.y-h/2 < 0){
				pos.y = h/2;	
			}
		}else{
			pos.y = h/2;
		}
		
		mSimController.getSimulationRenderer().setCamPos(pos.x-Constants.menuH/2, pos.y);
	}
}


