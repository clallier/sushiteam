package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import game.Constants;

public class FollowCam extends Behavior{

	@Override
	public void update(float dTime) {
		int w = Constants.screenw;
		int h = Constants.screenh;
		int ww = Constants.worldw;
		int wh = Constants.worldw;
		Vector2 pos = mEntity.getBody().getPosition().cpy();
		if(pos.x+w/2 > ww){
			pos.x = ww-w/2;
		}
		if(pos.x-w/2 < 0){
			pos.x = w/2;
		}
		if(pos.y+h/2 > wh){
			pos.y = wh-h/2;
		}
		if(pos.y-h/2 < 0){
			pos.y = h/2;	
		}
		mSimController.mSimulationRenderer.setViewport(pos.x, pos.y);
	}
}


