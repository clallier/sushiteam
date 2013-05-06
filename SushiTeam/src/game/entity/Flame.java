package game.entity;

import game.behavior.Acceleration;
import game.behavior.collision.Burn;

public class Flame extends Bullet{

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		d.setSound(null);
		d.setDammage(0.1f);
		createBehavior(Burn.class.getName());
		Acceleration a = createBehavior(Acceleration.class.getName());
		a.setAcc(-1.5f);
	}
}
