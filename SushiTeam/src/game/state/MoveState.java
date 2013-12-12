package game.state;

import engine.entity.Entity;
import game.behavior.collision.FOV;
import game.behavior.collision.MobCollider;
import game.behavior.collision.WaypointListener;
import game.entity.mobs.Mob;


public abstract class MoveState extends EntityState{
	protected  float  mDirX, mDirY;
	protected FOV fov;
	protected Mob leader;
	protected MobCollider mCollider;
	protected WaypointListener mWaypointListener;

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
	
	public void setColliders(WaypointListener listener, MobCollider collider) {
		mWaypointListener = listener;
		mCollider = collider;
	}
	
}
