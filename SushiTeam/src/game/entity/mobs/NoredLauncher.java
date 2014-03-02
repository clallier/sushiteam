package game.entity.mobs;

import engine.SimulationController;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import engine.message.PlaySound;
import engine.message.ShowAnimation;
import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.gui.MobGUI;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

public class NoredLauncher extends Nored {
	
	float timeout =8000, currentTime = timeout; 
	float power, range;
	
	@Override
	protected void initActions() {
		super.initActions();
		getDammage().setValues(Constants.noredLaucherHP, 0);
		
		power = Constants.powerScale;
		range = 20000*Constants.rangeScale;
		currentTime -=  MathUtils.random()*1000;
	}
	
	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.noredLauncher);
		anims.put("off", Models.noredLauncherOff);
		setSize(s, s/2);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		if(connected)
			currentTime -= dTime;
		
		if(currentTime <= 0) {
			fire(); 
			currentTime = timeout;
		}
	}
	
	protected boolean fire() {
		float angle = MathUtils.PI/2;
		float cos = MathUtils.cos(angle);
		float sin = MathUtils.sin(angle);
		NoredRocket r = (NoredRocket) mSimController.registerEntity(new NoredRocket(this), getRelativePosition());
		r.setLocalTransform(getRelativePosition(), angle);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		r.getBody().setLinearVelocity(vel);
		r.createBehavior(new Temporary(range/power));
		Vector2 pos = getRelativePosition();
		pos.x += r.getSize().x/2*cos;
		pos.y += r.getSize().x/2*sin;
		r.setPosition(pos);
		mSimController.sendMessage(new PlaySound(Sounds.rocketBlast));
		
		// targets
		Array<Entity> targets = mSimController.getPlayers();
		
		if(targets.size > 0) {
			r.setTarget(targets.get(MathUtils.random(targets.size-1)));
			r.setThrust(100);
		}
		
		return true;
	}
	
	@Override
	protected void deconnect() {
		super.deconnect();
		swapper.handleMessage(new ShowAnimation(mId, "off", -1));
		removeBehavior(MobGUI.class);
		
	}
}
