package game.behavior;

import java.util.ArrayList;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import engine.message.ShowAnimation;
import engine.message.ShowTransition;
import game.message.SpeedStimMsg;
import game.message.SushiMessageType;

public class MoveController extends Behavior{

	protected Vector2 dir = new Vector2();
	protected float speed = 5f;
	protected float factor = 1;

	public float getSpeed() {
		return speed;
	}

	public void setSpeed(float speed) {
		this.speed = speed;
	}

	@Override
	public boolean handleMessage(BaseMessage msg) {
		if(msg.destEntityID == mEntity.getId() && msg.messageType == MessageType.Input){
			InputMessage me = (InputMessage) msg;
			dir.x = me.mXY.x;
			dir.y = me.mXY.y;
			return true;
		}

		if(msg.messageType == SushiMessageType.speedStim){
			SpeedStimMsg s = (SpeedStimMsg) msg;
			factor=s.speedup;
		}

		return false;
	}

	@Override
	public void update(float dTime) {
		float s = speed*factor;

		Vector2 v = dir.cpy().nor();
		Vector2 vel = new Vector2(v.x*s,v.y*s);
		if(dir.x != 0 || dir.y != 0){
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "running",-1));
		}
		else{
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "default",-1));
		}
		mEntity.getBody().setLinearVelocity(vel);

	}

}
