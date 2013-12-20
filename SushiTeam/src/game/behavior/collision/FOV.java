package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.behavior.tools.Collision;
import engine.entity.Entity;
import engine.message.BaseMessage;
import engine.message.DeletedMessage;
import engine.message.MessageType;
import game.behavior.tags.AllyTag;
import game.behavior.tags.LeaderBehavior;
import game.message.RallyingMessage;
import game.message.SushiMessageType;

public class FOV extends Collision{

	public Array<Integer> allied = new Array<Integer>();
	protected Array<Integer> leaders = new Array<Integer>();
	public Array<Integer> ennemies = new Array<Integer>();
	protected boolean ennemy = false;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
	};

	@Override
	public boolean handleMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.RallyPoint){
			RallyingMessage m = (RallyingMessage) msg;
			if(ennemy)
				ennemies.insert(ennemies.size, m.rallyPoint);
			return true;
		}
		if(msg.messageType == MessageType.Delete){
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
		return super.handleMessage(msg);
	}
	
	public void setEnnemy(boolean ennemy) {
		this.ennemy = ennemy;
	}

	@Override
	public void update(float dTime) {

	}

	@Override
	protected void onCollisionBegin(int otherId) {
		if(otherId != mEntity.getId() && mSimController != null)
		{
			Entity e = mSimController.getEntity(otherId);
			if(e.hasBehaviour(AllyTag.class)){
				if(ennemy){
					ennemies.insert(ennemies.size, otherId);
				}else{
					if(e.hasBehaviour(LeaderBehavior.class)){
						leaders.insert(leaders.size, otherId);
					}else
						allied.insert(allied.size, otherId);
				}
			}
			if(e.hasBehaviour(EnnemyTAG.class)){
				if(ennemy){
					if(e.hasBehaviour(LeaderBehavior.class)){
						leaders.insert(leaders.size, otherId);
					}else
						allied.insert(allied.size, otherId);
				}else{
					ennemies.insert(ennemies.size, otherId);
				}
			}
		}		

	}
	
	@Override
	protected void onCollisionEnd(int otherId) {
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

	public int getFirstLeader(){
		if(leaders.size > 0)
			return leaders.get(0);
		else
			return -1;
	}

	public boolean hasTarget() {
		return ennemies.size > 0;
	}

	public boolean hasAllied() {
		return allied.size > 0 || leaders.size > 0;
	}

	public void clearFov() {
		leaders.clear();
		ennemies.clear();
		allied.clear();
		
	}
}
