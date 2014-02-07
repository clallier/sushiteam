package game.entity.mobs;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.utils.ObjectMap;

import engine.SimulationController;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.DropBodyOnDeath;
import game.behavior.InertiaMoveController;
import game.behavior.collision.Bash;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Textures;
import game.constants.Constants.CollideType;
import game.gui.MobGUI;

public class NoredNode extends Mob {
	
	@Override
	protected void initActions() {
		super.initActions();
		removeBehavior(InertiaMoveController.class);
		removeBehavior(Bash.class);
		removeBehavior(MobGUI.class);
		getDammage().setValues(Constants.noredNodeHP, 0);
		
		removeBehavior(DropBodyOnDeath.class);
		createBehavior(new DropBodyOnDeath(Textures.obstacle + "0"));
		
		initFsm(null);
	}

	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.noredNode);
		setSize(2*s, s);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
	}
	
	protected void initFixture() {
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() | CollideType.bullet.v());
		fixture.density 			= 1f;
		fixture.restitution 		= .2f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}

}
