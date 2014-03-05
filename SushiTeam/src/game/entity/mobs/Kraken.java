package game.entity.mobs;

import engine.SimulationController;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.DropBodyOnDeath;
import game.behavior.InertiaMoveController;
import game.behavior.collision.Bash;
import game.constants.Constants;
import game.constants.Constants.CollideType;
import game.constants.Models;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

public class Kraken extends Mob {
	
	@Override
	protected void initActions() {
		super.initActions();
		removeBehavior(InertiaMoveController.class);
		removeBehavior(Bash.class);
		removeBehavior(DropBodyOnDeath.class);
		getDammage().setValues(Constants.noredCoreHP, 0);
		initFsm(null);
	}

	protected void initFixture() {
		float t = SushiController.TILE_SIZE/2;
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(t*2, t*4);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.enemyHit.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() | CollideType.bullet.v());
		fixture.density 			= 1f;
		fixture.restitution 		= .2f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(t*2, t*4);
	}

	
	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.kraken);
		setSize(s*2, s*4);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		//r.setOffset(0, SushiController.TILE_SIZE/2);
	}

}
