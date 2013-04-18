package game.behavior.collision;

import com.badlogic.gdx.math.MathUtils;

public class Burning extends Burn{
	int maxStack = 3;
	int stack = 1; //intensity of the burn
	
	@Override
	public void update(float dTime) {
		int rand = MathUtils.random(maxStack);
		
	}
}
