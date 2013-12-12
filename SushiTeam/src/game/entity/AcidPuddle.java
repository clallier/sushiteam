package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.OrientedTextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.behavior.AcidDammage;
import game.behavior.collision.FOV;
import game.constants.Models;
import game.constants.Sounds;

public class AcidPuddle extends Entity{

	private FOV fov;

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1.5f, 1f);
		getBody().createFixture(s,1).setSensor(true);
		
	}
	
	@Override
	protected void initActions() {
		mSimController.sendMessage(new PlaySound(Sounds.spitExplode));
		OrientedTextureRenderer r = new OrientedTextureRenderer();
		setRenderer(r);
		r.setTexture(Models.acidPuddle);
		r.setLayer(Layer.ActorBG);
		fov = (FOV) createBehavior(new FOV());
		fov.setEnnemy(true);
		createBehavior(new AcidDammage(fov));
		createBehavior(new Temporary(6000));
	}

}
