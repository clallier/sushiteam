package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.behavior.MoveController;
import game.behavior.consumable.Pheromon;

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
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(MoveController.class.getName());
		setRenderer(Box2DRenderer.class.getName());
		//createBehavior(Laser.class.getName());
		//createBehavior(SMG.class.getName());
		//createBehavior(Gun.class.getName());
		//createBehavior( Shotgun.class.getName());
		//createBehavior(FlameThrower.class.getName());
		//createBehavior(MiniGun.class.getName());
		//createBehavior(MineLauncher.class.getName());
		//RocketLauncher r = createBehavior(RocketLauncher.class.getName());
		//r.setUseAmmo(false);
		createBehavior(Pheromon.class.getName());
	}

}
