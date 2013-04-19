package game.entity.boxes;

import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.behavior.collision.collectable.WeaponContainer;
import game.behavior.weapon.RocketLauncher;

public class Box extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().createFixture(s,1);
		getBody().setType(BodyType.StaticBody);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		
		WeaponContainer w = createBehavior(WeaponContainer.class.getName());
		setRenderer(Box2DRenderer.class.getName());
		w.setPrimary(true);
		w.setWeapon(new RocketLauncher());
	}

}
