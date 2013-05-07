package game.entity;


import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.behavior.Renderer;
import engine.behavior.TextureRenderer;
import engine.message.BaseMessage;
import game.message.DestroyWall;
import game.message.SushiMessageType;

public class Wall extends Entity {

	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.DestroyWall){
			DestroyWall w = (DestroyWall) msg;
			Rectangle a = w.area;
			Vector2 v = getBody().getPosition();
			if(a.x < v.x && a.width+a.x > v.x){
				if(a.y < v.y && a.height + a.y > v.y){
					mSimController.removeEntity(getId());
				}
			}
			return true;
		}
		return false;
	}
	
	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(2f, 2f);
		getBody().createFixture(p, 1f);
		getBody().setType(BodyType.KinematicBody);
	}

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		//*
		TextureRenderer renderer = setRenderer(TextureRenderer.class.getName());
		renderer.setTexture("building2", 40, 40);
		/*/
		setRenderer(Box2DRenderer.class.getName()); 
		//*/
	}

}
