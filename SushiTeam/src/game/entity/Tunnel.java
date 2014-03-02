package game.entity;


import com.badlogic.gdx.math.Vector2;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants;
import game.constants.Constants.Environment;
import game.constants.Textures;

/**
 *
 */ 
public class Tunnel extends Entity {
	TextureRenderer r;
	
	public Tunnel() {
	}
	
	public Tunnel(String neighbors, Environment environment) {		
	}
	
	/*
	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.DestroyWall){
			DestroyWall w = (DestroyWall) msg;
			Rectangle a = w.area;
			Vector2 v = getRelativePosition();
			if(a.x <= v.x && a.width+a.x >= v.x){
				if(a.y <= v.y && a.height + a.y >= v.y){
					destroy();
				}
			}
			return true;
		}
		return false;
	}
	*/
	
	@Override
	protected void initFixture() {
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setOffset(0, SushiController.TILE_SIZE-.1f);
		String textureName = Textures.tunnel; 
		r.setTexture(textureName);
		r.setLayer(Layer.ActorFG);
	}

	@Override
	protected Vector2 initSize() {
		return Constants.boxSize.cpy();
	}

	public TextureRenderer getR() {
		return r;
	}

	public void setR(TextureRenderer r) {
		this.r = r;
	}
	
}
