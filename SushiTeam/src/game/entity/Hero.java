package game.entity;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Behavior;
import engine.fsm.FSM;
import game.Constants;
import game.SushiGame;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.Move;
import game.behavior.MoveController;
import game.behavior.collision.Interaction;
import game.behavior.consumable.MineLauncher;
import game.behavior.renderer.HeroesRenderer;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Gun;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.Weapon;
import game.state.Charge;

public class Hero extends Entity{

	public Weapon primary;
	public Weapon secondary;
	public Dammageable dammageable;
	protected HeroesRenderer renderer;


	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(Constants.heroSize.x,Constants.heroSize.y);
		getBody().createFixture(s,1f);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(0.1f);
		getBody().setType(BodyType.DynamicBody);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(Constants.heroSize.x,Constants.heroSize.y);
	}
	
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		Dammageable d = createBehavior(Dammageable.class.getName());
		if(SushiGame.simulate){
			Move mv = createBehavior(Move.class.getName());
			mv.setSpeed(30);
			FSMBehaviour fsmb = createBehavior(FSMBehaviour.class.getName());		
			FSM fsm = fsmb.getFsm();
			Charge s = (Charge) fsm.createState(new Charge(this));
			d.setValues(1000f, 1000f); //GOD MODE!
			s.setOrientation(0, 1);
		}else{
			createBehavior(MoveController.class.getName());
			d.setValues(50f, 0f);
		}
		setDammageable(d);
		
		createBehavior(HeroTAG.class.getName());
		createBehavior(Interaction.class.getName());
		
		Gun g = createBehavior(Gun.class.getName());
		g.setUseAmmo(false);
		g.setPrimary(false);
		
		// rendering
		renderer = setRenderer(HeroesRenderer.class.getName());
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
			removeBehavior(primary);
		primary = w;
		primary.setPrimary(true);
		renderer.setTextureMod("weapon", primary.getOrientedTexture());
	}





	public void setSecondaryWeapon(Weapon w){
		if(secondary != null)
			removeBehavior(secondary);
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

	/**************************************************************************
	 * 
	 */
	int mWeaponDebug = 0;//TODO @suppr
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		if(Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
			++mWeaponDebug;
			mWeaponDebug=3;
			try {
				if(mWeaponDebug == 0)
					setPrimaryWeapon((Weapon) createBehavior(Gun.class.getName()));
				else if(mWeaponDebug == 1)
					setPrimaryWeapon((Weapon) createBehavior(DualGun.class.getName()));
				else if(mWeaponDebug == 2)
					setPrimaryWeapon((Weapon) createBehavior(Shotgun.class.getName()));
				else if(mWeaponDebug == 3)
					setPrimaryWeapon((Weapon) createBehavior(SMG.class.getName()));
				else if(mWeaponDebug == 4)
					setPrimaryWeapon((Weapon) createBehavior(MiniGun.class.getName()));
				else if(mWeaponDebug == 5)
					setPrimaryWeapon((Weapon) createBehavior(FlameThrower.class.getName()));
				//else if(mWeaponDebug == 6)
				//	setPrimaryWeapon((Weapon) createBehavior(MineLauncher.class.getName()));
				else if(mWeaponDebug == 6)
					setPrimaryWeapon((Weapon) createBehavior(RocketLauncher.class.getName()));
				else
					mWeaponDebug = 0;
			} catch (InstantiationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
