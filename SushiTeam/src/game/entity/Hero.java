package game.entity;


import java.io.FileNotFoundException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.ObjectMap;

import engine.Entity;
import engine.InputController.InputType;
import engine.KeyNames;
import engine.behavior.Behavior;
import engine.behavior.OrientedTextureRenderer;
import engine.fsm.FSM;
import engine.input.KeyInputProcessor.Action;
import engine.message.InputMessage;
import game.Constants;
import game.Constants.HeroIdentity;
import game.Models;
import game.OrientController;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.MouseOrientController;
import game.behavior.MoveController;
import game.behavior.collision.Interaction;
import game.behavior.tags.AllyTag;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Gun;
import game.behavior.weapon.Weapon;
import game.factory.HeroAnimFactory;
import game.factory.WeaponFactory;
import game.gui.BouncingNotification;
import game.state.Charge;

public class Hero extends Entity{

	private boolean A;	
	private boolean B;
	private Vector2 dir = new Vector2();

	public Weapon primary;
	public Weapon secondary;
	public Weapon backup; 
	public Dammageable dammageable;
	private AnimSwapper swapper;
	private HeroIdentity heroId;
	private boolean mouse = true;
	private boolean lock;

	public Hero(boolean mouseRot, boolean lockRot) {
		this.mouse = mouseRot;
		this.lock = lockRot;
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(Constants.heroSize.x,Constants.heroSize.y);
		getBody().createFixture(s,100f);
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
		dammageable = (Dammageable) createBehavior(new Dammageable());
		if(Constants.simulation){
			FSMBehaviour fsmb = (FSMBehaviour) createBehavior(new FSMBehaviour());		
			FSM fsm = fsmb.getFsm();
			Charge s = (Charge) fsm.createState(new Charge(this));
			dammageable.setValues(1000f, 1000f); //GOD MODE!
			s.setOrientation(0, 1);
		}else{
			createBehavior(new MoveController());
			if(mouse){
				createBehavior(new MouseOrientController());
			}else{
				createBehavior(new OrientController(lock));

			}
			dammageable.setValues(Constants.heroHp, 0f);
			if(Constants.hard)
				dammageable.setValues(Constants.HHp, 0);
		}
		createBehavior(new HeroTAG());
		createBehavior(new AllyTag());
		createBehavior(new Interaction());


		backup = (Weapon) createBehavior(new Gun());
		backup.setUseAmmo(false);
		backup.setPrimary(true);

		// rendering
		setRenderer(new OrientedTextureRenderer());
		int r = MathUtils.random.nextInt(Constants.HeroIdentity.values().length);
		heroId = Constants.HeroIdentity.values()[r];
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(HeroAnimFactory.create(heroId)));
		swapper.setMod("weapon", Models.gun);
		swapper.setMod("shadow", Models.shadow);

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
		if(primary != null){
			removeBehavior(primary);
			primary.dispose();
		}
		primary = w;
		primary.setPrimary(true);
		swapper.setMod("weapon", primary.getOrientedTexture());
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

		if(primary != null && primary.usesAmmo() && primary.getAmmo().getAmmo() == 0 && primary.getAmmo().getLoaders() > 0){
			if(n == null || n.isDead()){
				InputType bind = mSimController.getInputs().getInputType(getId());
				ObjectMap<Action, Integer> binds = mSimController.getInputs().inputs.get(bind).getBind();
				if(binds == null)
					binds = mSimController.getInputs().joysticks.get(bind).getBind();
				int key = binds.get(Action.Fire);
				String s = KeyNames.getName(bind,key);
				if(bind == InputType.NumpadMouse)
					s = "Left mouse";
				n = new BouncingNotification(s + ": Reload");
				mSimController.createEntity(n, getBody().getPosition());
			}
		}
	}

	private void checkCheat() {
		if(Gdx.input.isKeyPressed(Keys.N)){
			dammageable.setValues(0, 0);
		}
		if(Gdx.input.isKeyPressed(Keys.H)){
			if(!cwp){
				cw ++;
				cwp = true;
				if(cw >= Constants.weapons.size)
					cw = 0;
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
				if(getPrimary() != null){
					getPrimary().setUseAmmo(false);
					getPrimary().specialOn();
				}
			}
		}

		if(Gdx.input.isKeyPressed(Keys.G)){
			if(!ccp){
				ccp = true;
				cc ++;
				if(cc >= Constants.ConsoDrop.values().length)
					cc = 0;

				setSecondaryWeapon((Weapon) createBehavior(WeaponFactory.createConso(cc)));
			}
		}else
			ccp = false;
	}

	BouncingNotification n ;
	private void checkForBackupWeapon() {
		if(backup.disabled){
			if(primary == null){
				useBackup(true);
			}else{
				if(primary.getAmmo().isEmpty() && primary.usesAmmo()){
					useBackup(true);	
				}
			}
		}else{
			if(primary != null && (!primary.getAmmo().isEmpty() || !primary.usesAmmo())){
				if(n != null)
					n.destroy();
				useBackup(false);
			}
		}
	}

	private void useBackup(boolean b) {
		if(b){
			swapper.setMod("weapon", backup.getOrientedTexture());
		}else{
			swapper.setMod("weapon", primary.getOrientedTexture());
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

	public void setA(boolean a){
		A = a;
	}

	public void setB(boolean b) {
		B = b;
	}

	/*Method for touchpad*/

	public void sendMessage(){
		mSimController.sendMessage(new InputMessage(mSimController.getPlayers().get(0).getId(),dir,dir, A, B));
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

	public Drawable getPortrait() {
		try {
			return mSimController.mSimulationRenderer.mAssets.getTexture(HeroAnimFactory.getPortrait(heroId));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return null;
	}

}
