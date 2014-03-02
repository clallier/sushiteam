package game.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.Particle;
import game.constants.Textures;

public class OscilatingTrail extends  Particle{

	public float alphaSpeed = .00f;
	public Vector2 startPos;
	
	public OscilatingTrail(float ttl,Vector2 size,float dx, boolean V,float timer) {
		super(ttl);
		setSize(size.x, size.y);
		alphaSpeed = 1/ttl/2;
		this.timer = timer;
		this.dx = dx;
		this.V = V;
	}
	
	@Override
	protected Vector2 initSize() {
		return getSize();
	}
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		this.startPos = pos.cpy();
		super.init(id, simController, pos);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.laser);
		renderer.setSize(getSize().x,getSize().y);
		renderer.setColor(Color.LIGHT_GRAY);
	}
	
	float timer = 250;
	float time = 0;
	float dx = 0;
	float sgn = 1;
	private boolean V;
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(time > timer){
			time = 0;
			sgn *= -1;
			Vector2 pos = startPos.cpy();
			if(V)
				getBody().setTransform(pos.add(sgn*dx,0),getBody().getAngle());
			else
				getBody().setTransform(pos.add(0,sgn*dx),getBody().getAngle());

		}else
			time += dTime;
		
		Color c = renderer.getColor();
		c.a-= alphaSpeed*dTime;
		renderer.setColor(c);
	}
}
