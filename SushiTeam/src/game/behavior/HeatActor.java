package game.behavior;

import com.badlogic.gdx.math.Vector2;

public interface HeatActor {

	public int getHeatValue();
	public Vector2 getCenterOfHeat();
	public float getRange();
	public float getHeatAngle();
	public float getHeatOrientation();
	public boolean isTarget();
}
