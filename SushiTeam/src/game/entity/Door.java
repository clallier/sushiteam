package game.entity;

import java.util.ArrayList;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

import engine.SimulationController;
import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.message.AnimInfo;
import engine.message.BaseMessage;
import engine.message.ShowAnimation;
import engine.message.ShowTransition;
import engine.render.OrientedAnim;
import engine.trigger.PositionTrigger.Target;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.constants.Constants.CollideType;
import game.constants.Models;
import game.message.SushiMessageType;
import game.scene.GameScene;
import game.trigger.LightFadeIn;
import game.trigger.MapEnter;
import game.trigger.MapExit;


public class Door extends Entity {
	boolean outDoor;
	OrientedTextureRenderer r;
	AnimSwapper swapper;
	
	public Door(boolean outDoor) {
		super();
		this.outDoor = outDoor;
	}
	
	@Override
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
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setOffset(0, SushiController.TILE_SIZE/2);
		
		GameScene scene = (GameScene) mSimController.getActiveScene();
		if(outDoor)
			mSimController.createTrigger(new MapExit(scene,this, getRelativePosition().add(new Vector2(SimulationController.TILE_SIZE*1.2f,0)), Target.ALLY), 0, 0.05f, -2);
		else{
			mSimController.createTrigger(new MapEnter(scene,this, getRelativePosition().add(new Vector2(SimulationController.TILE_SIZE*1.82f,0)), Target.ALLY), 0, 0.05f, -2);
			mSimController.createTrigger(new LightFadeIn(scene, getRelativePosition().add(new Vector2(-SimulationController.TILE_SIZE*1.2f,0)), Target.ALLY), 0, 0.05f, -2);

		}
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default", Models.doorClosed);
		anims.put("closed", Models.doorClosed);
		anims.put("opened", Models.doorOpened);
		anims.put("closing", Models.doorClosing);
		anims.put("opening", Models.doorOpening);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		
		if(outDoor){
			r.setTexture(Models.doorClosed);
			swapper.handleMessage(new ShowAnimation(getId(),"closed", 1));
		}
		else  {
			r.setTexture(Models.doorOpened);
			swapper.handleMessage(new ShowAnimation(getId(),"opened", 1));
			getBody().setActive(false);
		}
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.EndOfLevel){
			
			if(outDoor)	openDoor();
			return true;
		}
		
		if(msg.messageType == SushiMessageType.StartOfLevel){
			if(!outDoor)closeDoor();
			return true;
		}
		
		return false;
	}
	
	public void openDoor() {
		ArrayList<AnimInfo> a = new ArrayList<AnimInfo>();
		a.add(new AnimInfo("opening", 1));
		a.add(new AnimInfo("opened", -1));
		swapper.handleMessage(new ShowTransition(getId(), a));
		getBody().setActive(false);
	}
	
	public void closeDoor() {
		ArrayList<AnimInfo> a = new ArrayList<AnimInfo>();
		a.add(new AnimInfo("closing", 1));
		a.add(new AnimInfo("closed", -1));
		swapper.handleMessage(new ShowTransition(getId(), a));
		getBody().setActive(true);
	}
}
