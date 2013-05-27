package game.entity;

import engine.OrientedAnim;
import engine.fsm.State;
import game.Constants;
import game.Models;
import game.behavior.AnimSwapper;
import game.behavior.skill.FireWeapon;
import game.behavior.skill.Skill;
import game.behavior.weapon.BossScanner;
import game.behavior.weapon.TheLaser;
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
import game.transition.isAroundPoint;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

public class Boss extends Mob{

	private AnimSwapper swapper;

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
		getDammage().setValues(40, 0);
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
		Weapon l =  (Weapon) createBehavior(new BossScanner());
		FireWeapon fire = (FireWeapon) createBehavior(new FireWeapon());
		fire.setCooldown(5000);
		fire.setExecTime(1000);
		fire.setweapon(l);
		State skill = fsm.createState(new ExecSkill(this,fire));
		
		isAroundPoint t = (isAroundPoint) fsm.createTransition(new isAroundPoint(this), c.getId(), skill.getId());
		t.setPoint(charge);
		
		State roam = fsm.createState(new ChargeTowardCenter(this));
		fsm.createTransition(new OnCooldown(fire), skill.getId(), roam.getId());
		fsm.createTransition(new CooldownReady(fire),roam.getId(),skill.getId());
		
		ChargeToTarget totarget = (ChargeToTarget) fsm.createState(new ChargeToTarget(this,fov));
		
		fsm.createTransition(new TargetFound(fov),roam.getId(),totarget.getId());
		fsm.createTransition(new TargetLost(fov), totarget.getId(), roam.getId());
		
		FireWeapon fireLaser = (FireWeapon) createBehavior(new FireWeapon());
		TheLaser las = (TheLaser) createBehavior(new TheLaser());
		fireLaser.setCooldown(3000);
		fireLaser.setExecTime(2500);
		fireLaser.setweapon(las);
		
		ExecSkill sk = (ExecSkill) fsm.createState(new ExecSkill(this, fireLaser));
		fsm.createTransition(new CooldownReady(fireLaser), totarget.getId(), sk.getId());
		fsm.createTransition(new OnCooldown(fireLaser), sk.getId(), roam.getId());

	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(MathUtils.random.nextFloat() < Constants.textProba/100){
			int i = MathUtils.random.nextInt(Constants.bossTexts.size);
			mSimController.createEntity(new Notification(Constants.bossTexts.get(i)), (int)getBody().getPosition().x, (int)getBody().getPosition().y);
		}
	}

}
