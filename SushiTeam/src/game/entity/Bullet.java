package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.SimulationController;
import game.behavior.collision.Dammage;


public class Bullet extends Entity{

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		try {
			createBehavior(Dammage.class.getName());
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.1f);
		getBody().createFixture(c,1f).setSensor(true);
	}

}
