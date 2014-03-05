package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.utils.ObjectMap;

import engine.SimulationRenderer;
import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.HeatActor;
import game.constants.Constants;
import game.constants.Constants.CollideType;
import game.constants.Constants.LightColor;
import game.constants.Models;
import game.gui.MobGUI;

public class Cryotube extends Entity implements HeatActor{
	protected OrientedTextureRenderer r;
	protected AnimSwapper swapper = null;
	Dammageable dammage;
	
	protected void initActions() {
		super.initActions();
		// anims
		r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setTexture(Models.cryoTube);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default", Models.cryoTube);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
		
		// Damages
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(Constants.cryoTubeHP, 0f);
		setSize(SushiController.TILE_SIZE, SushiController.TILE_SIZE);
		createBehavior(new MobGUI());
	}
	
	@Override
	protected void initFixture() {
		getBody().setFixedRotation(true);
		
		FixtureDef fix = new FixtureDef();
		CircleShape box = new CircleShape();
		box.setRadius(Constants.boxSize.x);
		fix.shape = box;
		fix.filter.categoryBits = CollideType.ally.v();
		fix.filter.maskBits 	= (short)(CollideType.enemyPath.v() | CollideType.ally.v() | CollideType.light.v());
		fix.density = 10;
		fix.restitution 		= 0.5f;
		getBody().createFixture(fix);
		getBody().setType(BodyType.KinematicBody);
		
		PointLight light = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, LightColor.cryotube.color(), 2f*SushiController.TILE_SIZE, 0, 0);
		light.attachToBody(getBody(), 0, 0);
	}

	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		// TODO check death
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
		return 0;
	}

	@Override
	public float getHeatAngle() {
		return (float) (Math.PI);
	}

	@Override
	public boolean isTarget() {
		return true;
	}

	public Dammageable getDammage() {
		return dammage;
	}
}
