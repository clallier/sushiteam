package game.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.message.BaseMessage;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.constants.Constants.CollideType;
import game.constants.Models;
import game.message.DestroyWall;
import game.message.SushiMessageType;


public class Door extends Entity {
	boolean outDoor;
	OrientedTextureRenderer r;
	AnimSwapper swapper;
	enum State {closed, opened, closing, opening};
	State currentState = State.closed;
	State oldState;
	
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
		
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default", Models.doorClosed);
		anims.put("closed", Models.doorClosed);
		anims.put("opened", Models.doorOpened);
		anims.put("closing", Models.doorClosing);
		anims.put("opening", Models.doorOpening);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));

		r.setTexture(Models.doorClosed);
		swapper.switchAnim("closed", 1);
	}
	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.DestroyWall){
			DestroyWall w = (DestroyWall) msg;
			Rectangle a = w.area;
			Vector2 v = getRelativePosition();
			System.out.println(v + " " + a);
			if(a.x <= v.x && a.width+a.x >= v.x){
				if(a.y <= v.y && a.height + a.y >= v.y){
					oldState = currentState;
					currentState = State.opening;
				}
			}
			return true;
		}
		return false;
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		if(currentState == State.opening && currentState != oldState) {
			swapper.switchAnim("opening", 1);
			oldState = currentState;
		}
	}
}
