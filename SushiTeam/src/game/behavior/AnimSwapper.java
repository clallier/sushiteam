package game.behavior;

import com.badlogic.gdx.utils.ObjectMap;

import engine.OrientedAnim;
import engine.behavior.Behavior;
import engine.behavior.OrientedTextureRenderer;
import engine.message.BaseMessage;
import game.message.SushiMessageType;
import game.message.SwitchAnim;

public class AnimSwapper extends Behavior{

	ObjectMap<String, OrientedAnim> animations = new ObjectMap<String, OrientedAnim>();
	public AnimSwapper(ObjectMap<String, OrientedAnim> anims){
		this.animations.putAll(anims);
	}
	
	public void addState(String state,OrientedAnim anim){
		animations.put(state, anim);
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.switchAnim){
			SwitchAnim s = (SwitchAnim) msg;
			switchAnim(s.state);
		}
		return false;
	}
	
	private void switchAnim(String state) {
		OrientedTextureRenderer b = (OrientedTextureRenderer) mEntity.getRenderer();
		b.setOrientedTexture(animations.get(state));
	}

	@Override
	public void update(float dTime) {
		
	}
	
}
