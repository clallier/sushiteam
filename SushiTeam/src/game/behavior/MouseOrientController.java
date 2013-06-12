package game.behavior;

import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.OrientController;

public class MouseOrientController extends OrientController{

	public MouseOrientController() {
		super(false);
	}

	@Override
	public boolean handleMessage(BaseMessage msg) {
		if(msg.destEntityID == mEntity.getId() && msg.messageType == MessageType.Input){
			InputMessage me = (InputMessage) msg;
			m.x = me.mDirXY.x;
			m.y = me.mDirXY.y;
			return true;
		}
		return false;
	}
	
	
}
