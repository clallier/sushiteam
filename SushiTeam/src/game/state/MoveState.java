package game.state;

import engine.Entity;
import game.behavior.WaypointListener;
import game.behavior.collision.FOV;
import game.entity.Mob;


public abstract class MoveState extends EntityState{
	protected  float  mDirX, mDirY;
	protected FOV fov;
	protected Mob leader;
	protected WaypointListener mWayPointListener;

	public FOV getFov() {
		return fov;
	}
	public void setFov(FOV fov) {
		this.fov = fov;
	}
	public void setOrientation(float dX, float dY) {
		mDirX = dX;
		mDirY = dY;
	}
	public MoveState(Entity e) {
		super(e);
	}

	public abstract MoveState getClone();

	@Override
	public String toString() {
		return "";
	}
	public void setWaypoint(WaypointListener waypointListener) {
		mWayPointListener = waypointListener;
	}
	
}
