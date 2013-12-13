package game.behavior.collision;

import engine.SimulationController;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.constants.Sounds;
import game.entity.Projectile;
import game.entity.SensorBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class SensorWave extends Explode{
	Vector2 loc;
	int nbWave = 3;
	float range = 5000;
	float power = 5;
	float time = 0;
	Array<Array<Projectile>> waves = new Array<Array<Projectile>>();
	private Entity src;
	private float ttl;
	private float angle; 
	
	public SensorWave(float ttl, int nbWave, Vector2 loc,Entity src) {
		super(src);
		this.loc = loc;
		this.ttl = ttl;
		this.src = src;
		this.nbWave = nbWave;
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		nbBullet = 5;
		super.init(entity, simController);
	}
	
	protected void createProj() {
		float a = MathUtils.PI*2/(nbBullet);
		 angle += MathUtils.PI/8;
		
		for(int i = 0;i < nbBullet;i++){
			SensorBullet bullet = (SensorBullet) mSimController.createParticle(new SensorBullet(src,-1), new Vector2());
			Body b = bullet.getBody();
			b.setActive(false);
			Vector2 pos = new Vector2();
			float cos = MathUtils.cos(a*i+angle);
			float sin = MathUtils.sin(a*i+angle);
			pos.x += (1)*cos;
			pos.y += (1)*sin;
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			b.setTransform(pos, a+angle);
			bullets.add(bullet);
			
		} 
	}
	
	@Override
	protected void createBullets() {
		
		for(int i = 0;i < nbWave;i++){
			createProj();
			waves.add(bullets);
			bullets = new Array<Projectile>();
		}
	}
	
	@Override
	protected void explode() {
		for (Projectile bullet : waves.removeIndex(0)) {
			bullet.getBody().setActive(true);
			Body b = bullet.getBody();
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			pos.add(b.getPosition());
			b.setTransform(pos, mEntity.getAngle());
			bullet.setTTL(600);
		}
		mSimController.sendMessage(new PlaySound(Sounds.bossSensor));

	}
	
	@Override
	public void update(float dTime) {
		time -= dTime;
		ttl-=dTime;
		if((ttl < 0 ||mEntity.getBody().getPosition().dst(loc) < 0.1f) && waves.size > 0 && time <= 0){
			mEntity.getBody().setLinearVelocity(0,0);
			explode();
			nbWave--;
			time = 400;
		}
		
		if(nbWave <= 0){
			mEntity.destroy();
		}
	}
	
	
}
