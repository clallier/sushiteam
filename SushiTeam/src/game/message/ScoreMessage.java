package game.message;

import engine.message.BaseMessage;

public class ScoreMessage extends BaseMessage{

	public int score;

	public ScoreMessage(int score) {
		super(SushiMessageType.Score);
		this.score = score;
	}


}
