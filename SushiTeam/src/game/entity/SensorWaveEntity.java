package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.collision.SensorWave;
import game.constants.Textures;

public class SensorWaveEntity extends Entity{

	private int nbWave;
	private Entity src;

	public SensorWaveEntity(Entity src, int nbWave) {
		this.src = src;
		this.nbWave = nbWave;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.laser);
		createBehavior(new SensorWave(0,nbWave,new Vector2(), src));

	}

}
