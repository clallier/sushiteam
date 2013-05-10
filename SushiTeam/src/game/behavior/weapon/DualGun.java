package game.behavior.weapon;

import engine.message.SoundMessage;
import game.Models;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class DualGun extends BaseGun{

	public DualGun(){
		super();
		range*=2;
		weaponTexture = Textures.GUIdualgun;
		oriented = Models.dualgun;
	}

	float gun = 1;
	float doubleShotRate = 0.2f;
	@Override
	protected boolean fire() {

		try {
			Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			Vector2 pos = src.getPosition();
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (mEntity.getSize().x +1)*cos+(gun*MathUtils.random.nextDouble()*2)*sin;
			pos.y += (mEntity.getSize().y +1)*sin+(gun*MathUtils.random.nextDouble()*2)*cos;
			gun*=-1;
			b.setTransform(pos, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			Temporary t = bullet.createBehavior(Temporary.class.getName());
			mSimController.sendMessage(new SoundMessage(Sounds.bullet));
			t.setTimer(range/power);
			if(MathUtils.random.nextDouble() > 1-doubleShotRate){
				bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
				src = mEntity.getBody();
				b = bullet.getBody();
				pos = src.getPosition();
				cos = MathUtils.cos(src.getAngle());
				sin = MathUtils.sin(src.getAngle());
				pos.x += (mEntity.getSize().x +1)*cos+(gun*MathUtils.random.nextDouble()*2)*sin;
				pos.y += (mEntity.getSize().y +1)*sin+(gun*MathUtils.random.nextDouble()*2)*cos;
				gun*=-1;
				b.setTransform(pos, src.getAngle());
				vel = new Vector2((float)(power*cos),(float)(power*sin));
				b.setLinearVelocity(vel);
				t = bullet.createBehavior(Temporary.class.getName());
				mSimController.sendMessage(new SoundMessage(Sounds.bullet));
				t.setTimer(range/power);
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;		
	}

	@Override
	protected float getShotPerSec() {
		return 4;
	}

}
