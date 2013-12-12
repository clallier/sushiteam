package game.behavior.weapon;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.SensorRocket;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;


public class SMG extends BaseGun {

	private float baseRange;
	private float baseP;

	public SMG(){
		super();
		weaponTexture = Textures.GUIsmg;
		oriented = Models.smg;
		range*=1.2f;
		oscil = 0.3f;
		maxDeviation = 0.3f;
		if(Constants.hard){
			range = Constants.HSMGRange*Constants.rangeScale;
			power = Constants.HSMGPower*Constants.powerScale;
		}
		baseRange = range;
		baseP = power;
	}
	
	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Bullet,Constants.smgAmmo, 3);
		return a;
	}
	
	@Override
	protected boolean fire() {
		if(!special){
			return super.fire();
		}else{
			for (Vector2 p : getFirePosition()) {
				float d = (float) (MathUtils.random.nextDouble()*deviation)-deviation/2;
				float r = MathUtils.random()*0.5f+0.5f;
				createProjectile(p, new SensorRocket((range/power)*r,1,mEntity,2), power, range,d);
				mSimController.sendMessage(new PlaySound(Sounds.bullet));
			}
			incrementDev();
			return true;
		}
	}
	
	
	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*4;
		power = baseP*4;
		setShotPerSec(getShotPerSec()*4);
		maxDeviation= 0.6f;
	}
	
	
	@Override
	public void specialOff() {
		super.specialOff();
		setShotPerSec(getShotPerSec());
		maxDeviation= 0.3f;
		range = baseRange;
		power = baseP;

	}
	
	@Override
	public float getShotPerSec() {
		return 6.5f;
	}	
	
	@Override
	protected HotPoint initFirePoint() {
		 weaponW = 1.6f;
		 weaponH = 0.5f;
		return super.initFirePoint();
	}


}
