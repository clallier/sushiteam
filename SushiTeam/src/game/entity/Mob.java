package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.behavior.TextureRenderer;
import engine.fsm.FSM;
import engine.fsm.Transition;
import game.Constants;
import game.Textures;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.Move;
import game.behavior.collision.Bash;
import game.behavior.collision.EnnemyTAG;
import game.behavior.collision.FOV;
import game.behavior.collision.PheromonFOV;
import game.behavior.skill.Skill;
import game.genetics.MoveGene;
import game.gui.MobGUI;
import game.state.ExecSkill;
import game.state.MoveState;
import game.state.StickTarget;
import game.transition.AlwaysTrue;
import game.transition.ComposedTransition;
import game.transition.CooldownReady;
import game.transition.HeroTargeted;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	protected Move move;
	protected MoveState ms;
	protected FSM fsm;
	protected FOV fov;
	private Dammageable dammage;
	
	public void setValues( float speed,float dirX,float dirY ) {
		if(dirX < -1) dirX = -1;
		if(dirX > 1 ) dirX = 1;
		if(dirY < -1) dirY = -1;
		if(dirY > 1 ) dirY = 1;
		if(ms != null)
			ms.setOrientation(dirX, dirY);
		if(move != null)
			move.setSpeed(speed);
	}
	
	/**/
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.mobL);
		createBehavior(EnnemyTAG.class.getName());
		// Damages
		dammage = createBehavior(Dammageable.class.getName());
		dammage.setValues(2f, 0f);
		//Move random
		move = createBehavior(Move.class.getName());
		createBehavior(Bash.class.getName());
		// FOV
		fov = createBehavior(PheromonFOV.class.getName());
		fov.setEnnemy(true);
		// FSMBehvior
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		fsm = fsmb.getFsm();
		createBehavior(MobGUI.class.getName());
	}
	
	
	public void initFsm(MoveGene mv, Skill s) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// seeking
		mv.behaviour.setEntity(this);
		MoveState move = (MoveState) fsm.createState(mv.behaviour);
		ms = move;
		ms.setFov(fov);
		
		ExecSkill skill = (ExecSkill) fsm.createState(new ExecSkill(this, s));
		// following (run & dodge)
		StickTarget f = fsm.createState(StickTarget.class.getName());
		f.setEntity(this);
		f.setFov(fov);
		TargetFound sf = fsm.createTransition(TargetFound.class.getName(), move.getId(), f.getId());
		fsm.createTransition(new AlwaysTrue(), skill.getId(),f.getId());
		sf.setFov(fov);
		
		TargetLost fs = fsm.createTransition(TargetLost.class.getName(), f.getId(), move.getId());
		fs.setFov(fov);	
		CooldownReady cd = new CooldownReady(skill.getSkill());
		HeroTargeted t = new HeroTargeted(f);
		Array<Transition> ts = new Array<Transition>();
		ts.add(cd);
		ts.add(t);
		fsm.createTransition(new ComposedTransition(ts), f.getId(), skill.getId());
		
	}

	public MoveState getMs() {
		return ms;
	}

	public void setMs(MoveState ms) {
		this.ms = ms;
	}

	@Override
	protected void initFixture() {
		getBody().setFixedRotation(true);
		PolygonShape p = new PolygonShape();
		p.setAsBox(1f,1f);
		getBody().createFixture(p,1f);
		CircleShape circle = new CircleShape();
		circle.setRadius(10f);
		getBody().createFixture(circle, 0).setSensor(true);
	}

	/**
	 * @return the dammage
	 */
	public Dammageable getDammage() {
		return dammage;
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}
}
