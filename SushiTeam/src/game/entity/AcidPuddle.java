package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.AcidDammage;
import game.behavior.Temporary;
import game.behavior.collision.FOV;

public class AcidPuddle extends Entity{

	private FOV fov;

	@Override
	protected void initFixture() {
		setmScale(new Vector2(8,8));
		PolygonShape s = new PolygonShape();
		s.setAsBox(3, 2);
		getBody().createFixture(s,1).setSensor(true);
		
	}
	
	@Override
	protected void initActions() {
		TextureRenderer r = new TextureRenderer();
		setRenderer(r);
		r.setTexture(Textures.puddle);
		r.setLayer(Layer.ActorBG);
		fov = (FOV) createBehavior(new FOV());
		fov.setEnnemy(true);
		createBehavior(new AcidDammage(fov));
		createBehavior(new Temporary(6000));
	}

}
