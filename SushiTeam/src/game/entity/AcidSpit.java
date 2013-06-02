package game.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.DropOnDeath;
import game.behavior.collision.Dammage;

public class AcidSpit extends Entity{

	@Override
	protected void initActions() {
		super.initActions();
		DropOnDeath c = (DropOnDeath) createBehavior(new DropOnDeath());
		Dammage d = (Dammage) createBehavior(new Dammage());
		d.setDammage(1f);
		d.setDestroyedOnCollision(true);
		c.addDrop(new AcidPuddle());
		TextureRenderer r = (TextureRenderer) setRenderer( new TextureRenderer());
		r.setTexture(Textures.laser);
		r.setColor(Color.GREEN);
	}

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		getBody().createFixture(c,1f).setSensor(false);
	}
	
}
