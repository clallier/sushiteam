package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.SimulationController;


public class Bullet extends Projectile{

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);

	}
	
	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.1f);
		getBody().createFixture(c,1f);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
