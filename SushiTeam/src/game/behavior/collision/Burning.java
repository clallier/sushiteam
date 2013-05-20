package game.behavior.collision;

import game.message.DammageMessage;

import com.badlogic.gdx.graphics.Color;

public class Burning extends Burn{
	int maxStack = 3;
	int stack = 1; //intensity of the burn
	float time = 3000;
	
	@Override
	public void update(float dTime) {
		time -= dTime;
		if(time <= 0){
			mEntity.removeBehavior(getClass());
			if(mEntity.getRenderer() != null)
			mEntity.getRenderer().setColor(Color.WHITE);
		}
		else{
			float d = stack/10000f; 
			mEntity.sendMessage(new DammageMessage(mEntity.getId(),d*dTime));
		}
		
	}
}
