package game.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.Temporary;

public class Particle extends Entity{

	private Color color;
	private float ttl;

	public Particle(float s,Color c, float ttl) {
		setmScale(new Vector2(s,s));
		this.color = c;
		this.ttl = ttl;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer t = (TextureRenderer) setRenderer(new TextureRenderer());
		t.setTexture(Textures.particle);
		t.setColor(color);
		createBehavior(new Temporary(ttl));
	}

}
