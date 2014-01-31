package game.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;

import engine.entity.Particle;
import game.constants.Textures;

public class BulletTrail extends  Particle{

	public float alphaSpeed = .01f;
	private float alphaI = .5f;

	public BulletTrail(float ttl,Vector2 size) {
		super(ttl);
		setSize(size.x, size.y);
		alphaSpeed = alphaI /ttl;
	}
	
	@Override
	protected Vector2 initSize() {
		return getSize();
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.particle);
		renderer.setSize(getSize().x,getSize().y);
		Color c = Color.WHITE.cpy();
		c.a =(alphaI);
		renderer.setColor(c);
	}
	@Override
	public void update(float dTime) {
		super.update(dTime);
		Color c = renderer.getColor();
		c.a-= alphaSpeed*dTime;
		renderer.setColor(c);
	}
}
