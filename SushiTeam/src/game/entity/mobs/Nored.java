package game.entity.mobs;

import engine.SimulationController;
import engine.SimulationRenderer.Layer;
import game.SushiController;
import game.behavior.DropBodyOnDeath;
import game.behavior.InertiaMoveController;
import game.behavior.collision.Bash;
import game.constants.Constants.CollideType;
import game.constants.Textures;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

public abstract class Nored extends Mob {

	Array<Nored> next;
	boolean connected;
	
	public Nored() {
		super();
		next = new Array<Nored>();
		connected = true;
	}

	@Override
	protected void initActions() {
		super.initActions();
		removeBehavior(InertiaMoveController.class);
		removeBehavior(Bash.class);		
		removeBehavior(DropBodyOnDeath.class);
		createBehavior(new DropBodyOnDeath(Textures.obstacle + "0"));
		initFsm(null);
		getRenderer().setLayer(Layer.Debug);
	}

	protected void initFixture() {
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.enemyHit.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() | CollideType.bullet.v());
		fixture.density 			= 1f;
		fixture.restitution 		= .2f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}

	public void setNext(Nored e) {
		next.add(e);
	}
	
	@Override
	public void destroy() {
		super.destroy();
		deconnect();
	}

	protected void deconnect() {
		connected = false;
		for(Nored n : next)
			n.deconnect();
	}
	
	public Array<Nored> getNext() {
		return next;
	}
	
	@Override
	public String toString() {
		String s = "["+ (int)(getAbsolutePosition().x / SimulationController.TILE_SIZE) + " " + (int)(getAbsolutePosition().y / SimulationController.TILE_SIZE) + "]";
		if(next.size == 0) s += "/\t";
		else s += ">";
		for(Nored n : next)
			s += n.toString();
		
		return s;
	}
	
	public boolean isNeighbor(Nored e) {
		int x = (int) (getAbsolutePosition().x / SimulationController.TILE_SIZE); 
		int y = (int) (getAbsolutePosition().y / SimulationController.TILE_SIZE);
		int i = (int) (e.getAbsolutePosition().x / SimulationController.TILE_SIZE);
		int j = (int) (e.getAbsolutePosition().y / SimulationController.TILE_SIZE);
		boolean b = ( Math.abs((x-i))+Math.abs((y-j)) == 1);
		return b;
	}
	
}