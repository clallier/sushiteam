
package game.entity;


import java.util.Collection;
import java.util.HashMap;

import box2dLight.Light;
import box2dLight.PointLight;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

import engine.SimulationRenderer;
import engine.behavior.Behavior;
import engine.behavior.OrientedTextureRenderer;
import engine.entity.Hero;
import engine.message.BaseMessage;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.HeatActor;
import game.behavior.InertiaMoveController;
import game.behavior.MouseOrientController;
import game.behavior.OrientController;
import game.behavior.ScriptedMoveController;
import game.behavior.ScriptedMoveController.Move;
import game.behavior.collision.Interaction;
import game.behavior.consumable.Consumable;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.constants.Constants.CollideType;
import game.constants.Constants.DropType;
import game.constants.Constants.HeroIdentity;
import game.constants.Constants.LightColor;
import game.constants.Models;
import game.factory.HeroAnimFactory;
import game.factory.WeaponFactory;
import game.message.KillCount;

public class SushiHero extends Hero implements HeatActor{

	private boolean A;	
	private boolean B;
	private Vector2 dir = new Vector2();
	private Vector2 aim = new Vector2();
	private boolean mouse = true;
	private boolean lock;
	public float chargePerKill = .7f;
	public float superCharge = .33f;
	
	
	public HashMap<String,Weapon> weapons = new HashMap<String,Weapon>();
	public HashMap<String, Consumable> inventory = new HashMap<String, Consumable>();
	
	public Weapon current;
	public Weapon backup; 
	
	public Dammageable dammageable;
	private AnimSwapper swapper;
	private HeroIdentity heroId;
	public float gridScale = 1f; 
	
	public int nbKill = 0;
	private OrientController orientController;
	private PointLight light;
	private ScriptedMoveController scripted;

	public SushiHero(boolean mouseRot, boolean lockRot) {
		this.mouse = mouseRot;
		this.lock = lockRot;
	}

	@Override
	protected void initFixture() {

		FixtureDef fixture = new FixtureDef();
		CircleShape s = new CircleShape();
		s.setRadius(Constants.heroSize.y);
		s.setPosition(new Vector2(0,-Constants.heroSize.y+s.getRadius()));
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.ally.v();
		fixture.filter.maskBits 	= (short) (CollideType.enemyPath.v() | CollideType.enemyHit.v() | CollideType.enemyBullet.v() | CollideType.ally.v() | CollideType.block.v() | CollideType.light.v() | CollideType.collectable.v());
		fixture.density = 100f;
		getBody().createFixture(fixture);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(10f);
		getBody().setType(BodyType.DynamicBody);

		light = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, LightColor.hero.color(), 4f*SushiController.TILE_SIZE, 0, 0);
		light.setActive(false);
		//light.attachToBody(getBody(), 0, 0);
		Filter f = new Filter();
		f.categoryBits 	= CollideType.light.v();
		f.maskBits		= (short)(CollideType.ally.v() 
				| CollideType.block.v()
				| CollideType.enemyPath.v()
				| CollideType.collectable.v());
		Light.setContactFilter(f);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(Constants.heroSize.x,Constants.heroSize.y);
	}

	@Override
	protected void initActions() {
		super.initActions();

		for (DropType t : Constants.consumables) {
			Weapon w = WeaponFactory.createConso(t);
			createBehavior(w);
			w.disable(true);
			inventory.put(w.getName(), (Consumable) w);
		}
		
		dammageable = (Dammageable) createBehavior(new Dammageable());
		scripted = (ScriptedMoveController)createBehavior(new ScriptedMoveController());
		InertiaMoveController mv = (InertiaMoveController)createBehavior(new InertiaMoveController());
		mv.setSpeed(20);
		mv.acc = (100000);
		if(mouse){
			orientController = (OrientController)createBehavior(new MouseOrientController());
		}else{
			orientController = (OrientController)createBehavior(new OrientController(lock));

		}
		dammageable.setValues(Constants.heroHp, 0f);
		if(Constants.hard)
			dammageable.setValues(Constants.HHp, 0);

		createBehavior(new Interaction());
		// rendering
		setRenderer(new OrientedTextureRenderer());
		heroId = HeroAnimFactory.heroIdentity;
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(HeroAnimFactory.create(heroId)));
		swapper.setMod("weapon", Models.gun);
		swapper.setMod("shadow", Models.shadow);
		
		current = WeaponFactory.createWeapon(DropType.Gun);
		addWeapon(current);
		setBackup(current);
	}




	int cw = 0;
	int cc = 0;
	boolean cwp = false;
	boolean ccp = false;
	float a = 0;

	float max = 10f*SushiController.TILE_SIZE;
	float distance = max;
	float var = 1f;
	int sgn = -1;
	float flickerSpeed = 0.0003f;
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		updateLight(dTime);
		
		if(Constants.cheatEnabled)
			checkCheat();
		if(current.usesAmmo() && current.getAmmo().isEmpty()){
			//No more ammo switch to backup
			switchWeapon(backup);
		}
	}

	public void switchWeapon(String newWeapon) {
		if(weapons.containsKey(newWeapon))
			switchWeapon(weapons.get(newWeapon));
	}

	public void switchWeapon(Weapon newWeapon) {
		Weapon last = current;
		current = newWeapon;
		swapper.setMod("weapon", current.getOrientedTexture());
		last.disable(true);
		current.disable(false);
	}

	private void updateLight(float dt) {
		light.setDirection(getAngle()*MathUtils.radiansToDegrees);
		light.setPosition(getAbsolutePosition());
		if(distance < max-var){
			distance = max-var;
			sgn = 1;
		}
		if(distance > max){
			distance = max;
			sgn = -1;
		}
		distance += sgn*flickerSpeed*dt;
		light.setDistance(distance);		
	}

	private void checkCheat() {
		if(Gdx.input.isKeyPressed(Keys.N)){
			dammageable.setValues(0, 0);
		}
		if(Gdx.input.isKeyPressed(Keys.H)){
			if(!cwp){
				cwp = true;
				if(cw >= Constants.weapons.size)
					cw = 0;
				//setPrimaryWeapon();
				addWeapon(WeaponFactory.createWeapon(Constants.weapons.get(cw)));
				cw ++;
			}

		}else{
			cwp = false;
		}
		if(Gdx.input.isKeyPressed(Keys.F)){
			if(current.usesAmmo())
				getCurrentWeapon().getAmmo().addCharger(getCurrentWeapon().getAmmo().getCapacity());
		}

		if(Gdx.input.isKeyPressed(Keys.B)){
			if(!ccp){
				ccp = true;
				dammageable.setValues(100000, 100000);
				if(getCurrentWeapon() != null){
					getCurrentWeapon().setUseAmmo(false);
					getCurrentWeapon().specialOn();
				}
			}
		}

		if(Gdx.input.isKeyPressed(Keys.G)){
			if(!ccp){
				ccp = true;
				cc ++;
				if(cc >= Constants.DropType.values().length)
					cc = 0;
				//setSecondaryWeapon((Weapon) createBehavior(WeaponFactory.createConso(cc)));
			}
		}else
			ccp = false;
	}
	

	public void useConso(String name) {
		Consumable c = inventory.get(name);
		if(!c.getAmmo().isEmpty())
			switchWeapon(c);
		c.select();
	}

	public void addWeapon(Weapon weapon) {
		if(!weapons.containsKey(weapon.getName())){
			createBehavior(weapon);
			weapons.put(weapon.getName(), weapon);
			switchWeapon(weapon);
		}
	}

	public void addObject(Consumable weapon) {
		inventory.get(weapon.getName()).getAmmo().addCharger(1);
	}

	public void setA(boolean a){
		A = a;
	}

	public void setB(boolean b) {
		B = b;
	}

	/*Method for touchpad*/
	public void sendMessage(){
		if(mSimController.getPlayers().size > 0){
			//mSimController.sendMessage(new InputMessage(mSimController.getPlayers().get(0).getId(),dir,aim, A, B));
		}
	}

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg instanceof KillCount){
			nbKill += ((KillCount) msg).count;
			superCharge+= ((KillCount) msg).count*chargePerKill;
			if(superCharge == 1)
				superCharge = 1;
		}

		return super.sendMessage(msg);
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

	public void setLock(boolean lock) {
		this.lock = lock;
		orientController.setLock(lock);
	}

	public Drawable getPortrait() {
		Skin skin = mSimController.getSimulationRenderer().getSkin();
		return skin.getDrawable(HeroAnimFactory.getPortrait(heroId));
	}

	public void setBackup(Weapon w) {
		backup = w;
		backup.setUseAmmo(false);
		backup.setPrimary(true);
	}

	@Override
	public void aimAt(Vector2 d) {
		if(d.x != this.aim.x || d.y != this.aim.y){
			this.aim = d.cpy();
			sendMessage();
		}
	}

	@Override
	public int getHeatValue() {
		return 0;
	}

	@Override
	public Vector2 getCenterOfHeat() {
		return getRelativePosition();
	}

	@Override
	public float getRange() {
		return 16*SushiController.TILE_SIZE;
	}

	@Override
	public float getHeatOrientation() {
		return getAngle();
	}

	@Override
	public float getHeatAngle() {
		return (float) (Math.PI);
	}
	
	@Override
	public boolean isTarget() {
		return true;
	}
	
	public Collection<Weapon> getWeapons() {
		return weapons.values();
	}

	public float getSuperCharge() {
		return superCharge;
	}

	public float resetSuperCharge() {
		return superCharge = 0;
	}
	
	public Weapon getCurrentWeapon() {
		return current;
	}

	public void setTorchLight(boolean hasTorchlight) {
		light.setActive(hasTorchlight);
	}


}
