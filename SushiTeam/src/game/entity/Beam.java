package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.collision.Dammage;

public class Beam extends Projectile{

	private float maxW = 7.5f;
	private float maxH = 1;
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
		if(charge > 1)
			charge = 1;
		PolygonShape s = (PolygonShape) beam.getShape();
		s.setAsBox(maxW, charge*maxH);
		setSize(maxW, charge*maxH);
		setmScale(new Vector2(maxW*getScaleFactor(),  charge*maxH*getScaleFactor()));
	}
	
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(maxW, 0.1f);
		beam = getBody().createFixture(s,1.0f);
		beam.setSensor(true);
		getBody().setType(BodyType.StaticBody);
	}

	public float getW() {
		return maxW;
	}
	public float getH() {
		return maxW*charge;
	}

	@Override
	protected float getDammage() {
		return 5;
	}

	protected void initActions() throws InstantiationException ,IllegalAccessException ,ClassNotFoundException {
		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.laser);
		
	};
	
}
