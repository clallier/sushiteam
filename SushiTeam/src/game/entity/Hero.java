package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Behavior;
import engine.behavior.Box2DRenderer;
import game.behavior.Dammageable;
import game.behavior.MoveController;
import game.behavior.collision.Interaction;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Gun;
import game.behavior.weapon.Weapon;

public class Hero extends Entity{

	private Weapon primary;
	private Weapon secondary;
	private Dammageable dammageable;

	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(1.6f,1.6f);
		getBody().createFixture(p,1f);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(0.1f);
		getBody().setType(BodyType.DynamicBody);
		setSize(1.6f);
	}



	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(HeroTAG.class.getName());
		createBehavior(MoveController.class.getName());
		setRenderer(Box2DRenderer.class.getName());
		createBehavior(Interaction.class.getName());
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(50f, 0f);
		setDammageable(d);
		//createBehavior(Laser.class.getName());
		//createBehavior(SMG.class.getName());
		Gun g = createBehavior(Gun.class.getName());
		g.setUseAmmo(false);
		g.setPrimary(false);
		//createBehavior( Shotgun.class.getName());
		//		FlameThrower f = createBehavior(FlameThrower.class.getName());
		//		f.setUseAmmo(false);
		//MiniGun mini =	createBehavior(MiniGun.class.getName());
		//mini.setUseAmmo(false);
		//setPrimaryWeapon(mini);
		//createBehavior(MineLauncher.class.getName());
		//		RocketLauncher r = createBehavior(RocketLauncher.class.getName());
		//		r.setUseAmmo(false);
		//		setPrimaryWeapon(r);
		//createBehavior(TurretKit.class.getName());
		//createBehavior(Pheromon.class.getName());
	}

	@Override
	public void removeBehavior(Class<? extends Behavior> c) {
		super.removeBehavior(c);
		if(c.isInstance(secondary)){
			secondary = null;
		}
		if(c.isInstance(primary))
			primary = null;
	}

	public void setPrimaryWeapon(Weapon w){
		if(primary != null)
			removeBehavior(primary.getClass());
		primary = w;
		primary.setPrimary(true);
	}

	public void setSecondaryWeapon(Weapon w){
		if(secondary != null)
			removeBehavior(secondary.getClass());
		secondary = w;
		secondary.setPrimary(false);
	}

	public Weapon getPrimary() {
		return primary;
	}

	public Weapon getSecondary() {
		return secondary;
	}



	public Dammageable getDammageable() {
		return dammageable;
	}



	public void setDammageable(Dammageable dammageable) {
		this.dammageable = dammageable;
	}

}
