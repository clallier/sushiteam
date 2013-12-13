package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.collision.Dammage;
import game.constants.Textures;

public class Beam extends Projectile{

	private int w;

	public Beam(float ttl,int w,Entity src) {
		super(ttl,src);
		this.w = w;
	}

	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		createBehavior(new Dammage());
	}
	
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(w/8f, 0.1f);
		Fixture beam = getBody().createFixture(s,1.0f);
		beam.setSensor(true);
		getBody().setType(BodyType.DynamicBody);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.laser);
		renderer.setmScale(new Vector2(w,0.5f));

	};
	
}
