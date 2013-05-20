package game.state;

import engine.Entity;
import game.behavior.collision.FOV;
import game.behavior.tags.HeroTAG;
import game.message.ScoreMessage;

import com.badlogic.gdx.math.Vector2;



public class StickTarget extends EntityState{
	private int target;
	public int getTarget() {
		return target;
	}

	public void setTarget(int target) {
		this.target = target;
	}

	private Vector2 dir = new Vector2();
	private FOV fov;
	private Entity t;
	
	public StickTarget(){
		super();
	}

	public StickTarget(Entity e,int target,FOV fov) {
		super(e);
		this.target = target;
		this.fov = fov;
	}

	@Override
	public void onEnter() {
		target = fov.getFirstTarget();
		t = getSimulation().getEntity(target);
		if(target != -1 && getSimulation().getEntity(target).hasBehaviour(HeroTAG.class)){
			getSimulation().sendMessage(new ScoreMessage(1));
		}
	}

	@Override
	public void onExit() {
		sendMessage(Vector2.Zero, false, false);
	}

	@Override
	public void onUpdate(float dTime) {
		int newtar = fov.getFirstTarget();
		if(newtar != target){
			t = getSimulation().getEntity(newtar);
			target = newtar;
		}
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
				sendMessage(dir, false, false);
			}else{
				if(dir.y == 0 || pos.y/dir.y < 0){
					//Change dir to y
					dir.x = 0;
					dir.y = -Math.signum(pos.y);
					sendMessage(dir, false, false);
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

	public boolean targetHero() {
	Entity e = getSimulation().getEntity(target);
		return e != null && e.hasBehaviour(HeroTAG.class);
	}

}
