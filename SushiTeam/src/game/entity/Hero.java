package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.behavior.MoveController;
import game.behavior.weapon.Laser;

public class Hero extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(1.6f,1.6f);
		getBody().createFixture(p,1f);
		
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(0.001f);
		getBody().setType(BodyType.DynamicBody);

	}

	@Override
	protected void initActions() {
		super.initActions();
		try {
			createBehavior(MoveController.class.getName());
			setRenderer(Box2DRenderer.class.getName());
			createBehavior(Laser.class.getName());
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		//Uzi u = ent.createBehavior(Uzi.class.getName());
		//u.setReloadTimer(100);
	}

}
