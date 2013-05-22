package game.message;

import engine.message.BaseMessage;

public class GameScoreMsg extends BaseMessage{

	public float score;

	public GameScoreMsg(float score2) {
		super(SushiMessageType.GameScore);
		this.score = score2;
	}

}
