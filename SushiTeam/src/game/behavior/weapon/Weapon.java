package game.behavior.weapon;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.Entity;
import engine.HotPoint;
import engine.OrientedAnim;
import engine.SimulationController;
import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import engine.message.SoundMessage;
import game.Ammo;
import game.Constants;
import game.Models;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Particle;
import game.gui.Notification;
import game.message.LockRotMessage;
import game.message.SpecialModeMsg;
import game.message.SpeedStimMsg;
import game.message.SushiMessageType;

public abstract class Weapon extends Behavior{

	private float fireTimer;
	private float fireTime;
	private float reloadTimer = 2000;
	protected float reloadTime = 0;
	public HotPoint firePoint;
	private boolean toggled;
	private Ammo ammo;
	public boolean disabled = false;
	private boolean useAmmo = true;
	private boolean primary = true;
	public boolean special = false;
	private boolean continuousFire = true;

	protected String weaponTexture = Textures.def;
	protected OrientedAnim oriented = Models.gun;
	protected String reloadSound = Sounds.bullet;

	public float width;
	public float weaponW;
	public float height;
	public float weaponH;

	public Entity createProjectile(Vector2 pos,float a, Entity type,float power,float range,float deviation) {
		Entity bullet = mSimController.createEntity(type, 0, 0);
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getAngle());
		float cos = MathUtils.cos(a);
		float sin = MathUtils.sin(a);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		Temporary t = (Temporary) bullet.createBehavior(new Temporary());
		t.setTimer(range/power);
		return bullet;
	}

	public Particle createProjectile(Vector2 pos,Particle type,float power,float range,float deviation) {
		Particle bullet = mSimController.createParticle(type, new Vector2());
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getAngle());
		float cos = MathUtils.cos(mEntity.getAngle()+deviation);
		float sin = MathUtils.sin(mEntity.getAngle()+deviation);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		bullet.setTTL(range/power);
		return bullet;
	}

	public Entity createEntityProj(Vector2 pos,Entity type,float power,float range,float deviation) {
		Entity bullet = mSimController.createEntity(type, new Vector2());
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getAngle());
		float cos = MathUtils.cos(mEntity.getAngle()+deviation);
		float sin = MathUtils.sin(mEntity.getAngle()+deviation);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		bullet.createBehavior(new Temporary(range/power));
		return bullet;
	}

	public boolean isPrimary() {
		return primary;
	}

	public void setPrimary(boolean primary) {
		this.primary = primary;
	}

	public void setShotPerSec(float nb){
		fireTimer = 1000/nb;
		fireTime = fireTimer;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		fireTimer = 1000/getShotPerSec();
		fireTime = fireTimer;
		width = mEntity.getSize().x;
		height = mEntity.getSize().y;
		firePoint = initFirePoint();
		ammo = initAmmo();

	}

	protected  HotPoint initFirePoint(){
		Vector2 e = new Vector2(width+weaponW,0);
		Vector2 w = e.cpy().mul(-1,1);
		Vector2 n = new Vector2(0,height+weaponH);
		Vector2 s = n.cpy().mul(0,-1);
		return new HotPoint(n,s,e,w);
	}

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(disabled)
			return false;
		if(msg.messageType == MessageType.Input){
			InputMessage m = (InputMessage) msg;
			if(m.used)
				return false;
			if(isPrimary()) //Toggled primary or secondary weapon?
				FireToggled(m.mAAction);
			else{
				FireToggled(m.mBAction);
				FireToggled(false);
			}
			return true;
		}
		if(msg.messageType == SushiMessageType.WeaponSpecial){
			SpecialModeMsg m = (SpecialModeMsg) msg;
			if(m.special)
				specialOn();
			else
				specialOff();
		}
		return false;
	}



	public void FireToggled(boolean t){
		if(disabled)
			return;
		if(toggled != t){
			toggled = t;
			if(toggled){
				onToggledOn();
				mSimController.sendMessage(new LockRotMessage(mEntity.getId(),true));
				mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(), Constants.FireSlowFactor));
			}else{
				onToggledOff();
				mSimController.sendMessage(new LockRotMessage(mEntity.getId(),false));
				mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(), 1f));
			}
		}
	}

	public float getfireTimer() {
		return fireTimer;
	}


	@Override
	public void update(float dTime) {
		if(disabled)
			return;

		if(reloadTime > 0)
			reloadTime -= dTime;
		if(toggled)
			onUpdateWhileToggled(dTime);
		fireTime += dTime;
	}



	protected void cooldown(){
		fireTime = 0;
	}

	protected void onToggledOn(){
		if(isUp() && canFire()){
			fire();
			consumeAmmo(getAmmoConsumed(0));
			cooldown();
		}else{
			if(useAmmo && ammo != null && !ammo.isEmpty() && ammo.getAmmo() == 0 && reloadTime <= 0){
				reload();
			}
		}
	}

	protected void reload() {
		reloadTime = reloadTimer;
		getAmmo().nextCharger();
		mSimController.sendMessage(new SoundMessage(reloadSound)); 
		mSimController.createEntity(new Notification("Second! I reload"), (int)mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
	}

	protected void onToggledOff(){

	}

	public void	onUpdateWhileToggled(float dt){
		if(continuousFire && canFire()){
			mSimController.sendMessage(new LockRotMessage(mEntity.getId(),true));
			fire();
			consumeAmmo(getAmmoConsumed(dt));
			cooldown();
		}
	}

	public void consumeAmmo(int nb){
		if(useAmmo)
			ammo.rmAmmo(nb);
	}

	public abstract float getShotPerSec();

	protected abstract Ammo initAmmo();

	protected abstract int getAmmoConsumed(float dt);

	protected abstract boolean fire();

	public void specialOn(){
		special = true;
	}

	public void specialOff(){
		special = false;
	}

	public boolean isUp() {
		return fireTime >= fireTimer;
	}

	public boolean canFire() {
		return isUp() &&(!usesAmmo() || ammo.getAmmo() > 0) && reloadTime <= 0;
	}

	public Ammo getAmmo() {
		return ammo;
	}

	public void setContinuousFire(boolean continuousFire) {
		this.continuousFire = continuousFire;
	}

	public boolean usesAmmo() {
		return useAmmo;
	}

	public void setUseAmmo(boolean useAmmo) {
		this.useAmmo = useAmmo;
	}

	public String getTexture(){
		return weaponTexture;
	}

	public OrientedAnim getOrientedTexture(){
		return oriented;
	}

	public String getAmmoTexture(){
		switch (ammo.getType()) {
		case Bullet:
			return Textures.bullet_gui;
		case Energy:
			return Textures.laser_gui;
		case Oil:
			return Textures.oil_gui;
		case Rocket:
			return Textures.rocket_gui;
		case Shell:
			return Textures.shell_gui;
		default:
			break;
		}
		return "default";
	}

	public String getLoaderTexture(){
		switch (ammo.getType()) {
		case Bullet:
			return Textures.bulletLoader;
		case Energy:
			return Textures.laserLoader;
		case Oil:
			return Textures.oilLoader;
		case Rocket:
			return Textures.rocketLoader;
		case Shell:
			return Textures.shellLoader;
		default:
			break;
		}
		return "default";
	}

	@Override
	public String toString() {
		String s = getClass().getName();
		if(usesAmmo() && ammo != null){
			s += " " + ammo.toString();
		}else{
			s += "\236";
		}
		return s;
	}

	public String getWeaponTexture() {
		return weaponTexture;
	}

	public void setWeaponTexture(String weaponTexture) {
		this.weaponTexture = weaponTexture;
	}

	public String getName() {
		return "weapon";
	}



}
