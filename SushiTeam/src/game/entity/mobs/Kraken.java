package game.entity.mobs;

import java.util.ArrayList;

import engine.SimulationController;
import engine.SimulationRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import engine.message.AnimInfo;
import engine.message.PlaySound;
import engine.message.ShowTransition;
import engine.render.OrientedAnim;
import engine.tileMap.ArrayGrid;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.DropBodyOnDeath;
import game.behavior.InertiaMoveController;
import game.behavior.collision.Bash;
import game.constants.Constants;
import game.constants.Sounds;
import game.constants.Constants.Block;
import game.constants.Constants.CollideType;
import game.constants.Constants.LightColor;
import game.constants.Models;
import game.entity.EnergySphere;
import game.gui.MobGUI;

import box2dLight.Light;
import box2dLight.PointLight;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

public class Kraken extends Mob {
	
	Array<Vector2> validTiles;
	boolean isUnderWater = false;
	float power = Constants.powerScale;
	float range = 20000*Constants.rangeScale;
	PointLight light;
	Vector2 targetPos = new Vector2();
	
	@Override
	protected void initActions() {
		super.initActions();
		removeBehavior(InertiaMoveController.class);
		removeBehavior(Bash.class);
		removeBehavior(DropBodyOnDeath.class);
		getDammage().setValues(Constants.noredCoreHP, 0);
		initFsm(null);
		initValidTiles();
		move();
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
		
		light = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays/2, LightColor.kraken.color(), 8f*SushiController.TILE_SIZE, 0, 0);
		light.attachToBody(getBody(), 0, 0);
	}

	
	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.kraken);
		anims.put("hide", Models.karmaBlue);
		setSize(s*2, s*4);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		//r.setOffset(0, SushiController.TILE_SIZE/2);
	}

	public void initValidTiles() {
		// get water tiles
		validTiles = new Array<Vector2>();
		ArrayGrid<Integer> currentMap =  mSimController.getSimulationMap().getCurrentMap();
		int water = Block.Water.ordinal();
		
		for(int i=0 ; i<currentMap.getWidth(); ++i ) {
			for(int j=0 ; j<currentMap.getHeight(); ++j ) {
				
				int radius = 4;
				boolean neighborsAreWater = true;
				for(int k=-radius ; k<radius+1; ++k ) {
					for(int l=-radius ; l<radius+1; ++l ) {
						if(currentMap.isIn(j+l, i+k) == false) {neighborsAreWater = false; break;}
						if(currentMap.get(j+l, i+k) != water) {neighborsAreWater = false; break;}
					}
				}
				
				if(currentMap.get(j, i) == water && neighborsAreWater) {
					validTiles.add(new Vector2(i,j));
				}
			}
		}
	}
	
	public Vector2 getAnyWaterTile() {
		return new Vector2(13,6);// 25,7
		//int r = MathUtils.random(validTiles.size-1);
		//return validTiles.get(r);
	}
	
	public boolean isUnderWater() {
		return isUnderWater;
	}

	public void move() {
		// if not hidden under water => go under water
		if(isUnderWater == false) {
			isUnderWater = true;
			ArrayList<AnimInfo> a = new ArrayList<AnimInfo>();
			a.add(new AnimInfo("hide", 1));
			a.add(new AnimInfo("hide", -1));
			swapper.handleMessage(new ShowTransition(getId(), a));
			getBody().setActive(false);
			light.setActive(false);
			
			Vector2 tile = getAnyWaterTile();
			targetPos = tile.scl(SimulationController.TILE_SIZE).add(getAnchorPos());
			targetPos.sub(getSize().scl(0.5f));
			setPosition(targetPos);
			/*
			Vector2 vel = new Vector2(targetPos);
			vel.sub(getRelativePosition());
			mBody.setLinearVelocity(vel);
			*/
		}
		// if under water => surface
		else {
			setPosition(targetPos);
			isUnderWater = false;
			ArrayList<AnimInfo> a = new ArrayList<AnimInfo>();
			a.add(new AnimInfo("default", 1));
			a.add(new AnimInfo("default", -1));
			swapper.handleMessage(new ShowTransition(getId(), a));
			getBody().setActive(true);
			light.setActive(true);
		}
	}

	public void shoot() {
		
		Array<Entity> players =  mSimController.getPlayers();
		if(players.size <= 0) return;
		
		int r = MathUtils.random(players.size-1);
		Entity target = players.get(r);
		
		float dX = target.getRelativePosition().x - this.getRelativePosition().x;
		float dY = target.getRelativePosition().y - this.getRelativePosition().y;
	
		Vector2 v = new Vector2(dX, dY).nor();
		
		float angle = v.angle();
		NoredRocket rk = (NoredRocket) mSimController.registerEntity(new NoredRocket(this), getRelativePosition());
		rk.setLocalTransform(getRelativePosition(), angle);
		Vector2 vel = new Vector2((float)(power*v.x),(float)(power*v.y));
		rk.getBody().setLinearVelocity(vel);
		rk.createBehavior(new Temporary(range/power));
		Vector2 pos = getRelativePosition();
		pos.x += rk.getSize().x/2*v.x;
		pos.y += rk.getSize().x/2*v.y;
		rk.setPosition(pos);
		mSimController.sendMessage(new PlaySound(Sounds.rocketBlast));
	}

}
