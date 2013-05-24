package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.Constants;
import game.message.LockRotMessage;
import game.message.SpeedStimMsg;
import game.message.SushiMessageType;
import game.message.SwitchAnim;

public class MoveController extends Behavior{

	private Vector2 m = new Vector2();
	private float speed = 10;
	private float factor = 1;

	private boolean rotationLocked = Constants.lockRot;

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
			m.x = me.mXY.x;
			m.y = me.mXY.y;
			return true;
		}
		
		if(msg.messageType == SushiMessageType.speedStim){
			SpeedStimMsg s = (SpeedStimMsg) msg;
			factor=s.speedup;
		}
		
		if(msg.messageType == SushiMessageType.LockRotation){
			LockRotMessage m = (LockRotMessage) msg;
			lockRotation(m.lock);
			return true;
		}

		return false;
	}

	@Override
	public void update(float dTime) {
		float s = speed*factor;
//		if(rotationLocked)
//			s = s/2;
		Vector2 v = m.cpy().nor();
		Vector2 vel = new Vector2(v.x*s,v.y*s);
//		if(m.x != 0){
//			vel = new Vector2(m.x*s,0);
//		}
		if(m.x != 0 || m.y != 0)
			mSimController.sendMessage(new SwitchAnim(mEntity.getId(), "running"));
		else
			mSimController.sendMessage(new SwitchAnim(mEntity.getId(), "default"));
		
		mEntity.getBody().setLinearVelocity(vel);
		if(m.y != 0 && !rotationLocked){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (Math.signum(m.y)*Math.PI/2));
			mEntity.updateOrient((float) (Math.signum(m.y)*Math.PI/2));
		}
		if(m.x != 0 && !rotationLocked){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (-Math.PI/2 + Math.signum(m.x)*Math.PI/2));
			mEntity.updateOrient((float) (-Math.PI/2 + Math.signum(m.x)*Math.PI/2));
		}

		
	}

	public void lockRotation(boolean b) {
		rotationLocked = b;
	}

}
