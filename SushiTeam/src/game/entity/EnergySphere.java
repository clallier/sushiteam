package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.SimulationRenderer;
import engine.behavior.TextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import game.SushiController;
import game.behavior.collision.Dammage;
import game.constants.Textures;

public class EnergySphere extends Projectile{


	private PointLight l;
	public EnergySphere(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		createBehavior(new Dammage());
	}

	@Override
	protected void initFixture() {

	}

	@Override
	protected float getDammage() {
		return 1;
	}

	protected void initActions() {
		l = new PointLight(SimulationRenderer.rayHandler, 256,Color.BLUE, 0*SushiController.TILE_SIZE, 0, 0);	
		l.attachToBody(getBody(), 0,0);
		renderer = (TextureRenderer) setRenderer(new TextureRenderer());
		renderer.setTexture(Textures.laser);
	};


	public void release(float ttl, Vector2 velocity){
		if(ttl > 0)
			tmp = (Temporary)createBehavior(new Temporary(ttl));

		dammage = (Dammage) createBehavior(new Dammage());
		dammage.ennemy = ennemy;
		dammage.src = srcId;
		dammage.friendlyFire = friendlyFire;
		dammage.setDammage(getDammage());
		getBody().setLinearVelocity(velocity);
	}

	float max = 2;
	float maxAng = 10*MathUtils.PI;
	float maxLight = 4;
	Color lightc = Color.WHITE;
	public float oscil = 0;
	public float oscilSpeed = 0.0005f;
	public float oscilAcc = 1;
	public float oscilMax = 0.2f;
	
	boolean full = false;
	public void setCharge(float p) {
		renderer.setSize(p*max, p*max);
		getBody().setAngularVelocity(maxAng*p);
		if(p >= 1){
			full = true;
		}else{
			lightc.a = p;
			l.setColor(lightc);
			l.setDistance(maxLight*p);	
		}
	}

	public void update(float dTime) {
		if(full){
			oscil+=oscilAcc*oscilSpeed*dTime;
			if(oscil > oscilMax)
			{
				oscilAcc = -1;
				oscil = oscilMax;
			}
			if(oscil < 0){
				oscilAcc = 1;
				oscil = 0;
			}
			lightc.a = 1-oscil;   
			l.setColor(lightc);
			l.setDistance(maxLight*(1-oscil));
			renderer.setSize(max*(1-oscil), max*(1-oscil));
		}
	}
}
