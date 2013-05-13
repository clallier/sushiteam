package game.behavior.weapon;

import engine.HotPoint;
import game.Models;
import game.Textures;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class DualGun extends BaseGun{

	public DualGun(){
		super();
		range*=1.5;
		maxDeviation = 0.1f;
		weaponTexture = Textures.GUIdualgun;
		oriented = Models.dualgun;
	}
	
	@Override
	protected HotPoint initFirePoint() {
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 3.f;
		float weaponH = 0.3f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
	}

	float gun = 1;
	float doubleShotRate = 0.2f;
	float space = 0.25f;

	@Override
	public Array<Vector2> getFirePosition() {
		Array<Vector2> poss = new Array<Vector2>();
		Vector2 pos = getGunPos();
		poss.add(pos);
		gun*=-1;
		if(MathUtils.random.nextDouble() > 1-doubleShotRate){
			poss.add(getGunPos());
			gun*=-1;
		}
		return poss;
	}

	private Vector2 getGunPos() {
		Body src = mEntity.getBody();
		Vector2 pos = src.getPosition().cpy();
		double cos = MathUtils.cos(src.getAngle());
		double sin = MathUtils.sin(src.getAngle());
		float oscilation = (float) (MathUtils.random.nextDouble()*oscil);
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;

		pos.x += (oscilation+space*gun)*sin;
		pos.y += (oscilation+space*gun)*cos;
		return pos;
	}
	

	@Override
	protected float getShotPerSec() {
		return 4;
	}



}
