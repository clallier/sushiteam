package game.entity;

import javax.xml.ws.handler.MessageContext.Scope;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Scaling;
import com.esotericsoftware.tablelayout.Cell;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import engine.fsm.Transition;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.Move;
import game.behavior.collision.Bash;
import game.behavior.collision.EnnemyTAG;
import game.behavior.collision.FOV;
import game.behavior.collision.PheromonFOV;
import game.behavior.skill.Skill;
import game.genetics.MoveGene;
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
	protected Dammageable dammage;
	
	private Image lifebar;
	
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
	
	@Override
	public void initGUI() {
		super.initGUI();
		TextureRegion life = new TextureRegion(new Texture(Gdx.files.internal("data/texture/valid.png")));
		lifebar = new Image(life);
		float w = getSize()*getScaleFactor()*dammage.getRatio()*2;
		lifebar.setScaling(Scaling.stretch);
		layout.add(lifebar).height(5);
	}
	
	@Override
	protected void updateGUI() {
		super.updateGUI();
		float w = getSize()*getScaleFactor()*dammage.getRatio()*2;
		System.out.println(w);
		layout.getCell(lifebar).width(w);
		layout.invalidate();
		Vector2 v = getBody().getPosition();
		layout.setPosition(v.x*getScaleFactor(),(v.y+getSize()/2+1f)*getScaleFactor());
	}
	
	/**/
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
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
		CircleShape p = new CircleShape();
		p.setRadius(1f);
		getBody().createFixture(p,1f);
		setSize(1);
		CircleShape circle = new CircleShape();
		circle.setRadius(10f);
		getBody().createFixture(circle, 0).setSensor(true);
	}
	
	

}
