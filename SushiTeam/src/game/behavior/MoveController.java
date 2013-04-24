package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;
import engine.message.InputMessage;
import game.message.SushiMessageType;

public class MoveController extends Behavior{

	private Vector2 m = new Vector2();
	private float speed = 10;
	private boolean rotationLocked;

	public float getSpeed() {
		return speed;
	}

	public void setSpeed(float speed) {
		this.speed = speed;
	}

	@Override
	public boolean sendMessage(BaseMessage msg) {

		if(msg.destEntityID == mEntity.getId() && msg.messageType == MessageType.Input){
			InputMessage me = (InputMessage) msg;
			m.x += me.mXY.x;
			m.y += me.mXY.y;
			return true;
		}
		if(msg.messageType == SushiMessageType.LockRotation){
			lockRotation(!rotationLocked);
			return true;
		}

		return false;
	}

	@Override
	public void update(float dTime) {
		Vector2 vel = new Vector2(0,m.y*speed);
		if(m.x != 0){
			vel = new Vector2(m.x*speed,0);
		}
		mEntity.getBody().setLinearVelocity(vel);
		if(m.y != 0 && !rotationLocked){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (m.y*Math.PI/2));
		}
		if(m.x != 0 && !rotationLocked){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (-Math.PI/2 + m.x*Math.PI/2));
		}
		
	}

	public void lockRotation(boolean b) {
		rotationLocked = b;
	}

}
