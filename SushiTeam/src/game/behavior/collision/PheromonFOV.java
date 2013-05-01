package game.behavior.collision;

import engine.message.BaseMessage;
import game.message.PheromoneMessage;
import game.message.SushiMessageType;

/*FOV that detects pheromons*/
public class PheromonFOV extends FOV {

	@Override
	public boolean sendMessage(BaseMessage msg) {
		boolean b = super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.Pheromone){
			PheromoneMessage p = (PheromoneMessage) msg;
			if(!ennemies.contains(p.pheroId, false));
			ennemies.insert(0,p.pheroId);
		}
		return b;
	}

}
