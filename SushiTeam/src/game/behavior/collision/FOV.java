package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import game.behavior.tags.HeroTAG;
import game.entity.Hero;

public class FOV extends Collision{

	protected Array<Integer> contacts;
	private boolean ennemy = false;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		contacts = new Array<Integer>();
	};
	
	public void setEnnemy(boolean ennemy) {
		this.ennemy = ennemy;
	}
	
	@Override
	public void update(float dTime) {
		
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		if(otherId != mEntity.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(ennemy && e.hasBehavior(HeroTAG.class)){//TODO Ennemy???
				contacts.add(otherId);
			}
			if(!ennemy  && e.hasBehavior(EnnemyTAG.class)){
				contacts.add(otherId);

			}
		}		
	}
	
	@Override
	protected void onCollisionEnd(int otherId) {
		if(otherId != mEntity.getId())
		{
			contacts.removeValue(otherId, false);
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
