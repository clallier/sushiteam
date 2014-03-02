package game.behavior.weapon;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.SimulationRenderer;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.SushiController;
import game.constants.Constants;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.Bullet;

public abstract class BaseGun extends Weapon {

	protected float power = 20;
	protected float range = 50000;
	protected float maxDeviation = 0.00f; //max
	protected float deviation = 0; //current value
	private float oscil = 0f;
	public float oscilationSpeed = 0.001f;
	public float maxOscil = 0;
	public float oscilSgn = 1;
	
	protected PointLight fireLight;
	protected int fireTiming;
	private int lightTimer = 0; 

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		fireLight = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, Color.PINK, 10f*SushiController.TILE_SIZE, 0, 0);
		fireLight.setActive(false);
	}

	public BaseGun(){
		super();
		weaponTexture = Textures.GUIgun;
	}

	public Array<Vector2> getFirePosition(){
		Vector2 pos = new Vector2(mEntity.getRelativePosition());
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x)+(oscil-maxOscil/2)*sin;
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y)+(oscil-maxOscil/2)*cos;
		Array<Vector2> poss = new Array<Vector2>();
		poss.add(pos);
		return poss;
	}

	public Array<Vector2> getAbsPosition(){
		Vector2 pos = new Vector2(mEntity.getAbsolutePosition());
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x)+(oscil-maxOscil/2)*sin;
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y)+(oscil-maxOscil/2)*cos;
		Array<Vector2> poss = new Array<Vector2>();
		poss.add(pos);
		return poss;
	}
	
	@Override
	protected boolean fire() {
		fireLight.setActive(true);
		fireTiming = 0 ;
		for (Vector2 p : getFirePosition()) {
			float d = (float) (MathUtils.random.nextDouble()*deviation)-deviation/2;
			createProjectile(p, new Bullet(-1,mEntity), power, range,d);
			mSimController.sendMessage(new PlaySound(Sounds.bullet));
		}
		incrementDev();
		return true;
	}

	protected void incrementDev() {
		if(deviation < maxDeviation)
			deviation += 0.1f;
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
		deviation = 0;
	}
	//DEBUG
	@Override
	public void update(float dTime) {
		super.update(dTime);

		
		if(fireLight != null && fireLight.isActive()){
			fireLight.setPosition(getAbsPosition().get(0));
			if(fireTiming > 0)
				fireLight.setActive(false);
			fireTiming += dTime;
		}

	}
	
	@Override
	public void onUpdateWhileToggled(float dt) {
		oscil+=oscilationSpeed*dt*oscilSgn;
		if(oscil > maxOscil){
			oscil = maxOscil;
			oscilSgn = -1;
		}
		if(oscil < 0){
			oscil = 0;
			oscilSgn = 1;
		}
		super.onUpdateWhileToggled(dt);
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}
	
	@Override
	public void dispose() {
		super.dispose();
		System.out.println("dispose " + mEntity.getId());
		fireLight.setActive(true);
		fireLight.remove();
		fireLight = null;
	}
}
