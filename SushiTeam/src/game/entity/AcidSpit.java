package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.DropOnDeath;
import game.behavior.collision.Dammage;
import game.behavior.collision.DropOnCollide;
import game.constants.Textures;

public class AcidSpit extends Entity{

	@Override
	protected void initActions() {
		super.initActions();
		DropOnCollide c = (DropOnCollide) createBehavior(new DropOnCollide(this));
		DropOnDeath dr = (DropOnDeath) createBehavior(new DropOnDeath());
		
		Dammage d = (Dammage) createBehavior(new Dammage());
		d.ennemy = true;
		d.friendlyFire = true;
		d.setDammage(1f);
		d.setDestroyedOnCollision(true);
		c.addDrop(new AcidPuddle());
		dr.addDrop(new AcidPuddle());
		TextureRenderer r = (TextureRenderer) setRenderer( new TextureRenderer());
		r.setTexture(Textures.acidThrow);
	}

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		getBody().createFixture(c,1f).setSensor(false);
	}
	
}
