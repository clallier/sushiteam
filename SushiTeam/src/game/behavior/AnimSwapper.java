package game.behavior;

import java.util.ArrayList;

import com.badlogic.gdx.utils.ObjectMap;

import engine.SimulationController;
import engine.behavior.Behavior;
import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.message.AnimInfo;
import engine.message.BaseMessage;
import engine.message.MessageType;
import engine.message.ShowAnimation;
import engine.message.ShowTransition;
import engine.render.OrientedAnim;

public class AnimSwapper extends Behavior{

	ObjectMap<String, OrientedAnim> animations = new ObjectMap<String, OrientedAnim>();
	ObjectMap<String,OrientedAnim> mods = new ObjectMap<String, OrientedAnim>();
	
	ArrayList<AnimInfo> transition = new ArrayList<AnimInfo>();

	String current = null;
	public int count;
	
	public AnimSwapper(ObjectMap<String, OrientedAnim> anims){
		for (String k : anims.keys()) {
			animations.put(k, new OrientedAnim(anims.get(k)));
		}
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		switchToDefault();
	}

	protected void switchToDefault() {
		switchAnim("default",1);
	}

	public void addState(String state,OrientedAnim anim){
		animations.put(state, anim);
	}

	@Override
	public boolean handleMessage(BaseMessage msg) {
		if(msg instanceof ShowAnimation){
			ShowAnimation s = (ShowAnimation) msg;
			switchAnim(s.state,s.count);
		}
		if(msg instanceof ShowTransition){
			ShowTransition s = (ShowTransition) msg;
			setTransition(s.transition);
		}
		return false;
	}

	private void setTransition(ArrayList<AnimInfo> transition) {
		this.transition.clear(); //Override current anim
		this.transition=transition;
		next();
	}

	private void switchAnim(String state, int count) {
		if(this.count > 0)
			return;
		
			this.count = count;
		if(state != current){
			current = state;
			OrientedTextureRenderer b = (OrientedTextureRenderer) mEntity.getRenderer();
			switchMods(animations.get(state));
			if(animations.containsKey(state)){
				b.setTexture(animations.get(state));
			}else{
				throw new IllegalArgumentException("state " +state + " does not exist");
			}
		}
	}

	public void setMod(String m,OrientedAnim a){
		mods.put(m, a);
		if(current != null)
		animations.get(current).setTextureMod(m, a);
		switchToDefault();
	}
	
	private void switchMods(OrientedAnim to) {
		for (String k : mods.keys()) {
			to.setTextureMod(k, mods.get(k));
		}
	}

	@Override
	public void update(float dTime) {
		OrientedTextureRenderer b = (OrientedTextureRenderer) mEntity.getRenderer();
		if(count > 0 && b.animCounter >= count){
			next();
		}
	}

	private void next() {
		AnimInfo i = getNextAnim();
		System.out.println(transition + "next anim" + i);
		count = -1;
		switchAnim(i.state, i.count);		
}

	private AnimInfo getNextAnim() {
		if(transition.isEmpty())
			return new AnimInfo("default", -1);
		else{
			AnimInfo i = transition.remove(0);
			if(i.count < 0){
				//Infinite loop in transition => clear transition?
				transition.clear();
			}
			return i;
		}
	}
}
