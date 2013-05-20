package game.message;

import engine.message.BaseMessage;

public class SpeedStimMsg extends BaseMessage{

	public float speedup;

	public SpeedStimMsg(int id,float speedup) {
		super(id,SushiMessageType.speedStim);
		this.speedup = speedup;
	}

}
