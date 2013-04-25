package game.entity;

import engine.Entity;
import engine.SimulationController;
import game.Ammo;
import game.behavior.collision.Dammage;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;


public class Bullet extends Entity{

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

}
