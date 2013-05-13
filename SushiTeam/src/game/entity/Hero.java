package game.entity;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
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
import game.behavior.renderer.HeroesRenderer;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Gun;
import game.behavior.weapon.Weapon;
import game.state.Charge;

public class Hero extends Entity{

	public Weapon primary;
	public Weapon secondary;
	public Weapon backup; 
	public Dammageable dammageable;
	protected HeroesRenderer renderer;

	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}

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

		backup = createBehavior(Gun.class.getName());
		backup.setUseAmmo(false);
		backup.setPrimary(true);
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

	int cw = 0;
	int cc = 0;
	boolean cwp = false;
	boolean ccp = false;
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		checkForBackupWeapon();
		if(Gdx.input.isKeyPressed(Keys.H)){
			if(!cwp){
				cw ++;
				cwp = true;
				if(cw >= Constants.weapons.size)
					cw = 0;
				try {
					System.out.println("equip " + Constants.weapons.get(cw));
					setPrimaryWeapon((Weapon) createBehavior(Constants.weapons.get(cw)));
				} catch (InstantiationException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
			}
		}else{
			cwp = false;
		}
		if(Gdx.input.isKeyPressed(Keys.F)){
			if(primary != null)
			getPrimary().getAmmo().addCharger();
		}
		
		if(Gdx.input.isKeyPressed(Keys.G)){
			if(!ccp){
				ccp = true;
				cc ++;
				if(cc >= Constants.conso.size)
					cc = 0;
				try {
					System.out.println("equip " + Constants.conso.get(cc));
					setSecondaryWeapon((Weapon) createBehavior(Constants.conso.get(cc)));
				} catch (InstantiationException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
			}
		}else
			ccp = false;
	}



	private void checkForBackupWeapon() {
		if(backup.disabled){
			if(primary == null){
				useBackup(true);
			}else{
				if(primary.getAmmo().isEmpty()){
					useBackup(true);	
				}
			}
		}else{
			if(primary != null && !primary.getAmmo().isEmpty()){
				useBackup(false);
			}
		}
	}

	private void useBackup(boolean b) {
		if(b){
			renderer.setTextureMod("weapon", backup.getOrientedTexture());
		}else{
			renderer.setTextureMod("weapon", primary.getOrientedTexture());
		}
		backup.disabled = !b;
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



}
