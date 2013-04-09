package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.entity.Beam;


public class Laser extends Weapon {

	private float charge;

	@Override
	protected boolean fire() {
		Entity e = null;
		try {
			e = mSimController.createEntity(Beam.class.getName(), 0, 0);
			e.setRenderer(Box2DRenderer.class.getName());
			Body src = source.getBody();
			Body b = e.getBody();
			Vector2 pos = src.getPosition();
			pos.x += (16+100)*Math.cos(src.getAngle());
			pos.y += (16+100)*Math.sin(src.getAngle());
			b.setTransform(pos, src.getAngle());
		} catch (InstantiationException e1) {
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			e1.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		}

		return true;
	}

	@Override
	protected void onToggledOn() {

	}

	@Override
	protected void onToggledOff() {
		if(charge > 0 && isReloaded()){
			fire();
			reload();
		}
	}

	@Override
	public void onUpdateWhileToggled(float dt) {
		charge+=dt;
	}
}
