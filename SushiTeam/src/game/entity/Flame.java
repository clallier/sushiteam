package game.entity;

import game.behavior.collision.Burn;

public class Flame extends Bullet{

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(Burn.class.getName());
	}
}
