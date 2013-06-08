package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.entity.Entity;
import game.behavior.collision.WaypointCollision;

public class Waypoint extends Entity {

	WaypointCollision mCollision;
	Vector2 mDir = new Vector2();
	
	@Override
	protected void initFixture() {
		CircleShape circle = new CircleShape();
		circle.setRadius(1.5f);
		getBody().createFixture(circle, 0).setSensor(true);
		getBody().setType(BodyType.StaticBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		mCollision = (WaypointCollision) createBehavior(new WaypointCollision());
	}

	public void setValues(Vector2 vector2) {
		mDir = vector2;
		if(mCollision != null)
			mCollision.setDir(mDir);
	}

	public Vector2 getDir() {
		return mDir;
	}

}
