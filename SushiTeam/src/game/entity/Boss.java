package game.entity;

import engine.OrientedAnim;
import game.Constants;
import game.Models;
import game.behavior.AnimSwapper;
import game.behavior.skill.Skill;
import game.genetics.MoveGene;
import game.gui.Notification;
import game.state.ChargeTo;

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
		setmScale(mScale.mul(1.5f));
		getBody().createFixture(c,1);
		getBody().setFixedRotation(true);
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
//		Weapon l =  (Weapon) createBehavior(new Laser());
//		l.setUseAmmo(false);
//		RotatingLaser rot = (RotatingLaser) createBehavior(new RotatingLaser());
//		rot.setCooldown(5000);
//		rot.setExecTime(1000);
//		rot.setLaser(l);
//		move = (MoveController) createBehavior(new MoveController());
//
//		State skill = fsm.createState(new ExecSkill(this,rot));
//		State wait = fsm.createState(new Wait());
//		fsm.createTransition(new TimeTransition(1000), wait.getId(), skill.getId());
//		fsm.createTransition(new CooldownReady(rot), ms.getId(), wait.getId());
//		fsm.createTransition(new OnCooldown(rot), skill.getId(), ms.getId());
		ChargeTo c = (ChargeTo) fsm.createState(new ChargeTo(this));
		Vector2 p = getBody().getPosition();
		Vector2 charge = new Vector2(p.x,Constants.worldw/2);
		c.setPos(charge);
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(MathUtils.random.nextFloat() < Constants.textProba/100){
			int i = MathUtils.random.nextInt(Constants.bossTexts.size);
			mSimController.createEntity(new Notification(Constants.bossTexts.get(i)), (int)getBody().getPosition().x, (int)getBody().getPosition().y);
		}
	}
	
	@Override
	protected Vector2 initSize() {
		return Constants.bossSize.cpy();
	}

}
