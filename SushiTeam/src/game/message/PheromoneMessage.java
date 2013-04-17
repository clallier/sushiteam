package game.message;

import engine.message.BaseMessage;

public class PheromoneMessage extends BaseMessage {

	public int pheroId;

	public PheromoneMessage(int id) {
		super(SushiMessageType.Pheromone);
		this.pheroId = id;
	}

}
