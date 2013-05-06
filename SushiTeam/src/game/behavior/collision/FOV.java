package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.message.BaseMessage;
import engine.message.DeletedMessage;
import engine.message.MessageType;
import game.behavior.tags.HeroTAG;
import game.behavior.tags.Leader;
import game.message.RallyingMessage;
import game.message.SushiMessageType;

public class FOV extends Collision{

	protected Array<Integer> allied = new Array<Integer>();
	protected Array<Integer> leaders = new Array<Integer>();
	protected Array<Integer> ennemies = new Array<Integer>();
	boolean ennemy = false;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
	};

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.RallyPoint){
			RallyingMessage m = (RallyingMessage) msg;
			if(ennemy)
				ennemies.insert(ennemies.size, m.rallyPoint);
			return true;
		}
		if(msg.messageType == MessageType.delete){
			DeletedMessage d = (DeletedMessage) msg;
			int id = d.getId();
			while(ennemies.contains(d.getId(), false)){
				ennemies.removeValue(id, false);
			}
			while(allied.contains(d.getId(), false)){
				allied.removeValue(id, false);
			}
			while(leaders.contains(d.getId(), false)){
				leaders.removeValue(id, false);
			}
		}
		return super.sendMessage(msg);
	}
	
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
			if(e.hasBehavior(HeroTAG.class)){
				if(ennemy){
					ennemies.insert(ennemies.size, otherId);
				}else{
					if(e.hasBehavior(Leader.class)){
						leaders.insert(leaders.size, otherId);
					}else
						allied.insert(allied.size, otherId);
				}
			}
			if(e.hasBehavior(EnnemyTAG.class)){
				if(ennemy){
					if(e.hasBehavior(Leader.class)){
						leaders.insert(leaders.size, otherId);
					}else
						allied.insert(allied.size, otherId);
				}else{
					System.out.println("add " + otherId);
					System.out.println(ennemies + " " + ennemies.contains(otherId, true) + " " + ennemies.contains(otherId, false));
					ennemies.insert(ennemies.size, otherId);
				}
			}
		}		

	}
	
	@Override
	protected void onCollisionEnd(int otherId) {
		if(mEntity.hasBehavior(HeroTAG.class)){
			if(ennemies.contains(otherId, false))
			System.out.println(ennemies + "rm " + otherId);
		}
		allied.removeValue(otherId, false);
		leaders.removeValue(otherId, false);
		ennemies.removeValue(otherId,false);
	}

	public int getFirstTarget(){
		if(ennemies.size > 0){
			return ennemies.get(0);
		}else
			return -1;
	}

	public int getFirstAlly(){
		if(leaders.size > 0)
			return leaders.get(0);
		if(allied.size > 0){
			return allied.get(0);
		}else
			return -1;
	}


	public boolean hasTarget() {
		return ennemies.size > 0;
	}

	public boolean hasAllied() {
		return allied.size > 0 || leaders.size > 0;
	}
}
