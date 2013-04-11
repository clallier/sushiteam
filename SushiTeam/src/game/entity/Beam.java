package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.SimulationController;
import game.behavior.collision.Dammage;

public class Beam extends Entity{

	private int maxW = 1000;
	private int maxH = 10;
	Fixture beam;
	private float charge;
	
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
	
	public void setCharge(float charge) {
		this.charge = charge;
		PolygonShape s = (PolygonShape) beam.getShape();
		s.setAsBox(charge*maxW, charge*maxH);
	}
	
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(100, 1);
		beam = getBody().createFixture(s,1.0f);
		beam.setSensor(true);

	}

	public float getW() {
		return maxW*charge;
	}
	public float getH() {
		return maxW*charge;
	}

}
