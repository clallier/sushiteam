package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import game.entity.Mob;

public class Follow extends RandomMotion{
	public Follow(Entity e) {
		super(e);
	}

	@Override
	public void onEnter() {
		super.onEnter();
	}

	@Override
	public void onExit() {
		
	}

	@Override
	public void onUpdate(float dTime) {
		leader = (Mob) getSimulation().getEntity(fov.getFirstLeader());
		if(leader != null){
			Vector2 diff = leader.getBody().getPosition().sub(mEntity.getBody().getPosition()).cpy();
			diff = diff.nor();
			float d = leader.getBody().getPosition().dst(mEntity.getBody().getPosition());
			if(d >= 4*mEntity.getSize().x+2*leader.getSize().x){
				//System.out.println("Mob "+ mEntity.getId() + " follow his leader " + leader.getId());
				sendMessage(diff, false, false);
			}else
				super.onUpdate(dTime);
		}else{
			super.onUpdate(dTime);
		}
	}

	@Override
	public MoveState getClone() {
		return new Follow(mEntity);
	}

	@Override
	public String toString() {
		int id = -1;
		if(leader != null)
			id = leader.getId();
		return super.toString() + " " + id;
	}
}
