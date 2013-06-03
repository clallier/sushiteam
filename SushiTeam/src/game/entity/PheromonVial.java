package game.entity;

import java.awt.Menu;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.PheromonBeacon;
import game.behavior.collision.DropOnCollide;

public class PheromonVial extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1f, 0.2f);
		getBody().createFixture(s,1);
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(1f, 0.2f);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.pheromon);
		createBehavior(new PheromonBeacon());
		DropOnCollide d = (DropOnCollide) createBehavior(new DropOnCollide(this));
		d.addDrop(new PheromonPuddle());
	}

	
	
}
