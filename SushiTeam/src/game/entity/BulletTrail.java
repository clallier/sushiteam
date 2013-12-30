package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Particle;
import game.constants.Textures;

public class BulletTrail extends  Particle{

	public BulletTrail(float ttl,Vector2 size) {
		super(ttl);
		setSize(size.x, size.y);
	}
	
	@Override
	protected Vector2 initSize() {
		return getSize();
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.bullet);
		renderer.setSize(getSize().x,getSize().y);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
	}
}
