package game.entity;


import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.OrientedTexture;
import engine.behavior.Behavior;
import engine.behavior.OrientedTextureRenderer;
import engine.fsm.FSM;
import game.Models;
import game.SushiGame;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.Move;
import game.behavior.MoveController;
import game.behavior.collision.Interaction;
import game.behavior.renderer.HeroesRenderer;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Gun;
import game.behavior.weapon.Weapon;
import game.state.Charge;

public class Hero extends Entity{

	public Weapon primary;
	public Weapon secondary;
	public Dammageable dammageable;
	private OrientedTexture texture;


	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(1.6f,1.6f);
		getBody().createFixture(p,1f);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(0.1f);
		getBody().setType(BodyType.DynamicBody);
		setSize(1.6f);
	}

	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		if(SushiGame.simulate){
			Move mv = createBehavior(Move.class.getName());
			mv.setSpeed(30);
			FSMBehaviour fsmb = createBehavior(FSMBehaviour.class.getName());		
			FSM fsm = fsmb.getFsm();
			Charge s = (Charge) fsm.createState(new Charge(this));
			s.setOrientation(0, 1);
		}else{
			createBehavior(MoveController.class.getName());
		}
		createBehavior(HeroTAG.class.getName());
		createBehavior(Interaction.class.getName());
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(50f, 0f);
		if(SushiGame.simulate)
			d.setValues(1000f, 1000f); //GOD MODE!
		setDammageable(d);
		Gun g = createBehavior(Gun.class.getName());
		g.setUseAmmo(false);
		g.setPrimary(false);
		
		// rendering
		OrientedTextureRenderer r = setRenderer(OrientedTextureRenderer.class.getName());
		//r.setTexture("bikini_right0", 52, 80);
		texture = new OrientedTexture(Models.hero);
		texture.setTextureMod("weapon", new OrientedTexture(Models.gun));
		r.setOrientedTexture(texture,52,80);
	}

	@Override
	public void removeBehavior(Class<? extends Behavior> c) {
		super.removeBehavior(c);
		if(c.isInstance(secondary)){
			secondary = null;
		}
		if(c.isInstance(primary))
			primary = null;
	}

	public void setPrimaryWeapon(Weapon w){
		if(primary != null)
			removeBehavior(primary);
		primary = w;
		primary.setPrimary(true);
		texture.setTextureMod("weapon", primary.getOrientedTexture());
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



}
