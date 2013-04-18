package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import game.entity.Hero;

public class FOV extends Collision{

	protected Array<Integer> contacts;
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		contacts = new Array<Integer>();
	};
	
	@Override
	public void update(float dTime) {
		
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		if(otherId != mEntity.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(e instanceof Hero){//TODO Ennemy???
				contacts.add(otherId);
			}
		}		
	}
	
	@Override
	protected void onCollisionEnd(int otherId) {
		if(otherId != mEntity.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(e instanceof Hero){
				contacts.removeValue(otherId, false);
			}
		}		
	}

	public int getFirstTarget(){
		int id =  contacts.get(0);
		if(mSimController.getEntity(id) == null)
		{
			cleanUp();
		}
		if(contacts.size > 0)
			return contacts.get(0);
		else
			return -1;
	}
	
	private void cleanUp() {
		for (int id : contacts) {
			if(mSimController.getEntity(id) == null){
				contacts.removeValue(id, false);
			}
		}
	}

	public boolean hasTarget() {
		return contacts.size > 0;
	}
	
}
