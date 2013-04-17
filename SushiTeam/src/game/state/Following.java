package game.state;

import engine.Entity;
import engine.message.PositionMessage;
import game.behavior.collision.FOV;

import com.badlogic.gdx.math.Vector2;



public class Following extends EntityState{
	private int target;
	private Vector2 dir = new Vector2();
	private FOV fov;

	public Following(){
		super();
	}

	public Following(Entity e,int target,FOV fov) {
		super(e);
		this.target = target;
		this.fov = fov;
	}

	@Override
	public void onEnter() {
		target = fov.getFirstTarget();
	}

	@Override
	public void onExit() {
		dir = Vector2.Zero;
		getSimulation().sendMessage(new PositionMessage(getEntity().getId(),dir));
	}

	@Override
	public void onUpdate(float dTime) {
		target = fov.getFirstTarget();
		Entity t = getSimulation().getEntity(target);
		if(t != null){
			Vector2 pos = getEntity().getBody().getPosition();
			Vector2 tar = t.getBody().getPosition(); 
			pos = pos.add(-tar.x,-tar.y);
			float x = Math.abs(pos.x);
			float y = Math.abs(pos.y);
			if(x >= y && (dir.x == 0 ||pos.x/dir.x <= 0)){
				//Change dir to x
				dir.x = -Math.signum(pos.x);
				dir.y = 0;
				getSimulation().sendMessage(new PositionMessage(getEntity().getId(),dir));
			}else{
				if(dir.y == 0 || pos.y/dir.y < 0){
					//Change dir to y
					dir.x = 0;
					dir.y = -Math.signum(pos.y);
					getSimulation().sendMessage(new PositionMessage(getEntity().getId(),dir));
				}
			}
		}
	}

	public FOV getFov() {
		return fov;
	}

	public void setFov(FOV fov) {
		this.fov = fov;
	}

}
