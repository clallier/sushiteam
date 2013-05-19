package game.entity;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

import engine.Entity;
import engine.OrientedAnim;
import engine.behavior.Behavior;
import engine.fsm.FSM;
import engine.message.InputMessage;
import game.Constants;
import game.Models;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.MoveController;
import game.behavior.collision.Interaction;
import game.behavior.renderer.HeroesRenderer;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Gun;
import game.behavior.weapon.Weapon;
import game.factory.WeaponFactory;
import game.state.Charge;

public class Hero extends Entity{
	
	private boolean A;	
	private boolean B;
	private Vector2 dir = new Vector2();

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
	protected void initActions() {
		super.initActions();
		Dammageable d = (Dammageable) createBehavior(new Dammageable());
		if(Constants.simulation){
			FSMBehaviour fsmb = (FSMBehaviour) createBehavior(new FSMBehaviour());		
			FSM fsm = fsmb.getFsm();
			Charge s = (Charge) fsm.createState(new Charge(this));
			d.setValues(1000f, 1000f); //GOD MODE!
			s.setOrientation(0, 1);
		}else{
			createBehavior(new MoveController());
			d.setValues(50f, 0f);
		}
		setDammageable(d);

		createBehavior(new HeroTAG());
		createBehavior(new Interaction());
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",Models.mob);
		anims.put("running",Models.hero);
		createBehavior(new AnimSwapper(anims));
		
		backup = (Weapon) createBehavior(new Gun());
		backup.setUseAmmo(false);
		backup.setPrimary(true);
		// rendering
		renderer = (HeroesRenderer) setRenderer(new HeroesRenderer());
	}

	@Override
	public void removeBehavior(Class<? extends Behavior> c) {
		super.removeBehavior(c);
		if(secondary != null && secondary.getClass() == c){
			secondary = null;
		}
		if(primary != null && primary.getClass() == c)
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
		if(Constants.cheatEnabled)
		checkCheat();
	}

	private void checkCheat() {
		if(Gdx.input.isKeyPressed(Keys.H)){
			if(!cwp){
				cw ++;
				cwp = true;
				if(cw >= Constants.weapons.size)
					cw = 0;
				System.out.println("equip " + Constants.weapons.get(cw));
				setPrimaryWeapon((Weapon) createBehavior(WeaponFactory.createWeapon(Constants.weapons.get(cw))));
			}
		}else{
			cwp = false;
		}
		if(Gdx.input.isKeyPressed(Keys.F)){
			if(primary != null)
				getPrimary().getAmmo().addCharger();
		}
		
		if(Gdx.input.isKeyPressed(Keys.B)){
			if(!ccp){
				ccp = true;
				dammageable.setValues(100000, 100000);
				if(getPrimary() != null)
				getPrimary().setUseAmmo(false);
			}
		}
		
		if(Gdx.input.isKeyPressed(Keys.G)){
			if(!ccp){
				ccp = true;
				cc ++;
				if(cc >= Constants.ConsoDrop.values().length)
					cc = 0;
				
				setSecondaryWeapon((Weapon) createBehavior(WeaponFactory.createConso(cc)));
				System.out.println("equip " + getSecondary().toString());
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

	public void setA(boolean a){
		A = a;
	}

	public void setB(boolean b) {
		B = b;
	}
	
	/*Method for touchpad*/
	
	public void sendMessage(){
		mSimController.sendMessage(new InputMessage(mSimController.getPlayers().get(0).getId(),dir, A, B));

	}
	
	public void setDir(Vector2 dir) {
		if(dir.x != this.dir.x || dir.y != this.dir.y){
			this.dir = dir.cpy();
			sendMessage();
		}
	}

	public void setAB(boolean a, boolean b) {
		boolean changed = false;

		if(a != A)
			changed = true;

		if(b != B)
			changed = true;

		setA(a);
		setB(b);

		if(changed)
			sendMessage();
	}

}
