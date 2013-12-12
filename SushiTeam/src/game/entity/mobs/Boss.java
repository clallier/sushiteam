package game.entity.mobs;

import engine.entity.Notification;
import engine.fsm.action.EntityAction;
import engine.fsm.state.State;
import engine.fsm.transition.TimeTransition;
import engine.render.OrientedAnim;
import game.Constants;
import game.Models;
import game.Strings;
import game.behavior.AnimSwapper;
import game.behavior.collision.Bash;
import game.behavior.skill.FireWeapon;
import game.behavior.skill.Skill;
import game.behavior.weapon.BossLaser;
import game.behavior.weapon.BossScanner;
import game.behavior.weapon.Weapon;
import game.genetics.MoveGene;
import game.state.ChargeTo;
import game.state.ChargeToTarget;
import game.state.ChargeTowardCenter;
import game.state.ExecSkill;
import game.transition.CooldownReady;
import game.transition.OnCooldown;
import game.transition.TargetFound;
import game.transition.TargetLost;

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
		getBody().createFixture(c,5);
		getBody().setFixedRotation(true);
	}

	@Override
	protected Vector2 initSize() {
		return Constants.bossSize;
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		removeBehavior(Bash.class);
		score = 5009;
	}
	

	@Override
	protected void initTexture() {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",Models.bossStop);
		anims.put("running",Models.boss);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("weapon", Models.gun);
		swapper.setMod("shadow", Models.shadowbig);
	}
	
	@Override
	public void initFsm(MoveGene mv, Skill s,int waveId){
		bossId = waveId/Constants.waveCycle;
		if(bossId == 0)
			bossId = 1;
		getDammage().setValues((float) (20*(bossId)), 0);


		Vector2 p = getBody().getPosition();
		Vector2 c = new Vector2(p.x,(Constants.worldw/2-p.y)/2+Constants.worldh/2);
		Weapon l =  (Weapon) createBehavior(new BossScanner(bossId, bossId));
		FireWeapon fireLaser = (FireWeapon) createBehavior(new FireWeapon());

		//Charge to center lane
		ChargeTo charge = (ChargeTo) fsm.createState(new ChargeTo(this));
		charge.setPos(c);
		
		//Fire boss scanner on cooldown
		FireWeapon fire = (FireWeapon) createBehavior(new FireWeapon());
		fire.setCooldown(5000-250
				*bossId);
		fire.setExecTime(400);
		fire.setweapon(l);
		State skill = fsm.createState(new ExecSkill(this,fire));
		fsm.createTransition(new CooldownReady(fire), charge.getId(), skill.getId());
		
		//Roam in the center while no target is found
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
		
		BossLaser las = (BossLaser) createBehavior(new BossLaser());
		fireLaser.setCooldown(5000-250*bossId);
		fireLaser.setExecTime(500+250*bossId);
		fireLaser.setweapon(las);
		
		ExecSkill sk = (ExecSkill) fsm.createState(new ExecSkill(this, fireLaser));
		fsm.createTransition(new CooldownReady(fireLaser), totarget.getId(), sk.getId());
		fsm.createTransition(new CooldownReady(fire), totarget.getId(), skill.getId());

		fsm.createTransition(new OnCooldown(fireLaser), sk.getId(), totarget.getId());
		TimeTransition timer = (TimeTransition) fsm.createTransition(new TimeTransition(5000+bossId*5000), totarget.getId(), totarget.getId());
		timer.addAction(new EntityAction(this) {
			@Override
			public void exec() {
				Boss b = (Boss) e;
				b.fov.clearFov();
			}
		});

	}
	
	@Override
	public void setFovRadius(float radius) {
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);

	}


}
