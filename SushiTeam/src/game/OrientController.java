package game;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.message.LockRotMessage;
import game.message.SushiMessageType;

public class OrientController extends Behavior{
	protected boolean rotationLocked;
	protected Vector2 m = new Vector2();
	protected boolean def = true;


	public OrientController(boolean lock) {
		this.def = lock;
	}

	@Override
	public boolean handleMessage(BaseMessage msg) {
		
		if(msg.destEntityID == mEntity.getId() && msg.messageType == MessageType.Input){
			InputMessage me = (InputMessage) msg;
			System.out.println("test " + me.mDirXY);
			m.x = me.mDirXY.x;
			m.y = me.mDirXY.y;
			return true;
		}
		if(msg.messageType == SushiMessageType.LockRotation){
			
			LockRotMessage m = (LockRotMessage) msg;
			if(def)
				lockRotation(m.lock);
			return true;
		}
		return false;
	}

	@Override
	public void update(float dTime) {
		if(def){
//			Vector2 d = mEntity.getBody().getLinearVelocity();
//			m.x = d.x;
//			m.y = d.y;
			m.nor();
		}
		if(Math.abs(m.y) >0.5f && !rotationLocked){
			mEntity.updateOrient((float) (Math.signum(m.y)*Math.PI/2));
		}
		if(Math.abs(m.x) >0.5f && !rotationLocked){
			mEntity.updateOrient((float) (-Math.PI/2 + Math.signum(m.x)*Math.PI/2));
		}
	}

	public void lockRotation(boolean b) {
		rotationLocked = b;
	}

	public void setLock(boolean lock) {
		this.def = lock;
	}
}
