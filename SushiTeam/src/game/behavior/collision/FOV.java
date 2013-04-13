package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import game.entity.Hero;

public class FOV extends Collision{

	private Array<Integer> contacts;
	private Entity subject;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		contacts = new Array<Integer>();
	};
	//TODO Init fov fixture in fov behaviour?
	
	@Override
	public void update(float dTime) {
		
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		if(otherId != subject.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(e instanceof Hero){
				contacts.add(otherId);
			}
		}		
	}
	
	@Override
	protected void onCollisionEnd(int otherId) {
		if(otherId != subject.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(e instanceof Hero){
				contacts.removeValue(otherId, false);
			}
		}		
	}
	
	public void setSubject(Entity subject) {
		this.subject = subject;
	}

	public int getFirstTarget(){
		return contacts.get(0);
	}
	
	public boolean hasTarget() {
		return contacts.size > 0;
	}
	
}
