package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.behavior.TextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import game.constants.Textures;
import game.message.RallyingMessage;

public class RallyPoint extends Entity {

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(0.3f);
		getBody().createFixture(c,1).setSensor(true);
		getBody().setType(BodyType.StaticBody);
	}

	
	@Override
	protected void initActions() {
		super.initActions();
		Temporary t = (Temporary) createBehavior(new Temporary());
		t.setTimer(1000);
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.puddle);
		mSimController.sendMessage(new RallyingMessage(getId()));
	}
}
