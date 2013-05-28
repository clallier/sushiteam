package game.entity;

import engine.OrientedAnim;
import engine.fsm.State;
import engine.fsm.test.EntityAction;
import game.Constants;
import game.Models;
import game.Strings;
import game.behavior.AnimSwapper;
import game.behavior.skill.FireWeapon;
import game.behavior.skill.Skill;
import game.behavior.weapon.BossLaser;
import game.behavior.weapon.BossScanner;
import game.behavior.weapon.Weapon;
import game.genetics.MoveGene;
import game.gui.Notification;
import game.state.ChargeTo;
import game.state.ChargeToTarget;
import game.state.ChargeTowardCenter;
import game.state.ExecSkill;
import game.transition.CooldownReady;
import game.transition.OnCooldown;
import game.transition.TargetFound;
import game.transition.TargetLost;
import game.transition.TimeTransition;
import game.transition.isAroundPoint;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

public class Boss extends Mob{

	private AnimSwapper swapper;
	private int bossId = 1;

	public Boss(int bossID){
		this.bossId  = bossID;
	}
	
	@Override
	protected void initFixture() {
		PolygonShape c = new PolygonShape();
		c.setAsBox(Constants.bossSize.x, Constants.bossSize.y);
		getBody().createFixture(c,1);
		getBody().setFixedRotation(true);
	}

	@Override
	protected Vector2 initSize() {
		return Constants.bossSize;
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		score = 5009;
		getDammage().setValues(30+20*bossId, 0);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",Models.bossStop);
		anims.put("running",Models.boss);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("weapon", Models.gun);
	}

	public void initFsm(MoveGene mv, Skill s){
		ChargeTo c = (ChargeTo) fsm.createState(new ChargeTo(this));
		Vector2 p = getBody().getPosition();
		Vector2 charge = new Vector2(p.x,Constants.worldw/2);
		c.setPos(charge);
		Weapon l =  (Weapon) createBehavior(new BossScanner(bossId,2*(1+bossId)));
		FireWeapon fire = (FireWeapon) createBehavior(new FireWeapon());
		fire.setCooldown(5000);
		fire.setExecTime(1000);
		fire.setweapon(l);
		State skill = fsm.createState(new ExecSkill(this,fire));
		
		fsm.createTransition(new CooldownReady(fire), c.getId(), skill.getId());
		
		State roam = fsm.createState(new ChargeTowardCenter(this));
		fsm.createTransition(new OnCooldown(fire), skill.getId(), roam.getId());
		fsm.createTransition(new CooldownReady(fire),roam.getId(),skill.getId());
		
		ChargeToTarget totarget = (ChargeToTarget) fsm.createState(new ChargeToTarget(this,fov));
		
		TargetFound found = (TargetFound) fsm.createTransition(new TargetFound(fov),roam.getId(),totarget.getId());
		found.addAction(new EntityAction(this) {
			@Override
			public void exec() {
				e.getSimulation().createEntity(new Notification(Strings.BossTarFound), e.getBody().getPosition());
			}
		});
		
		TargetLost lost = (TargetLost)fsm.createTransition(new TargetLost(fov), totarget.getId(), roam.getId());
		lost.addAction(new EntityAction(this) {
			@Override
			public void exec() {
				e.getSimulation().createEntity(new Notification(Strings.BossTarLost), e.getBody().getPosition());
			}
		});
		FireWeapon fireLaser = (FireWeapon) createBehavior(new FireWeapon());
		BossLaser las = (BossLaser) createBehavior(new BossLaser());
		fireLaser.setCooldown(4000);
		fireLaser.setExecTime(2500);
		fireLaser.setweapon(las);
		
		ExecSkill sk = (ExecSkill) fsm.createState(new ExecSkill(this, fireLaser));
		fsm.createTransition(new CooldownReady(fireLaser), totarget.getId(), sk.getId());
		fsm.createTransition(new CooldownReady(fire), totarget.getId(), skill.getId());

		fsm.createTransition(new OnCooldown(fireLaser), sk.getId(), totarget.getId());
		TimeTransition timer = (TimeTransition) fsm.createTransition(new TimeTransition(10000+bossId*5000), totarget.getId(), totarget.getId());
		timer.addAction(new EntityAction(this) {
			@Override
			public void exec() {
				Boss b = (Boss) e;
				b.fov.clearFov();
			}
		});

	}

	@Override
	public void update(float dTime) {
		super.update(dTime);

	}

}
