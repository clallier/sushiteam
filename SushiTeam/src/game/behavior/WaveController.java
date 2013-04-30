package game.behavior;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.fsm.FSM;
import engine.message.BaseMessage;
import game.GeneticController;
import game.entity.Boss;
import game.entity.Mob;
import game.message.DestroyWall;
import game.state.ControlWaves;
import game.state.NextWave;
import game.state.Wait;
import game.transition.AlwaysTrue;
import game.transition.TimeTransition;
import game.transition.WavesOver;

public class WaveController extends Entity {
	Array<SpawnPoint> waves = new Array<SpawnPoint>();
	Array<Rectangle> areas = new Array<Rectangle>();
	GeneticController genc = new GeneticController();
	int id = 0;
	int cycle = 3;
	int score = 0;

	@Override
	public boolean sendMessage(BaseMessage msg) {
		//TODO score message
		return super.sendMessage(msg);
	}
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		areas.add(new Rectangle(80,0,1,70));
	}

	@Override
	protected void initFixture() {

	}
	
	

	public void next() {
		SpawnPoint w = null;
		clearWaves();
		try {
			if(isBoss()){
				float x = MathUtils.random(Gdx.graphics.getWidth()/2) + Gdx.graphics.getWidth()/4;
				x /= getScaleFactor();
				float y = 0;
				if(MathUtils.random(1) == 0){
					y = (Gdx.graphics.getHeight()-40)/getScaleFactor();
				}
				Rectangle r = new Rectangle(x,y,12,4);
				areas.add(r);
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, 1, -2);
				Vector2 p = new Vector2(r.x,r.y);
				p.x -= 40;
				p.y -= 40;
				w.init(r, Boss.class.getName(),1,1,p,getWaveSpeed());
				addWave(w);
				mSimController.sendMessage(new DestroyWall(r));
			}
			int nbMob = 10 + fnBmob();
			genc.getWave(computeBudget(),areas.size);
			for (Rectangle a : areas) {
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, 1, -2);
				Vector2 p = new Vector2(a.x+a.width/2,a.y+a.height/2);
				p.x -= 40;
				p.y -= 40;
				p.x = -p.x;
				p.y = -p.y;
				w.init(a, Mob.class.getName(),nbMob/10, nbMob/areas.size,p,getWaveSpeed());
				addWave(w);
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

	private float computeBudget() {
		return 10+id*2;
	}

	private float getWaveSpeed() {
		return 10+id/5;
	}

	private int fnBmob() {
		return id;
	}

	public Array<SpawnPoint> getWaves() {
		return waves;
	}

	public void clearWaves(){
		waves.clear();
		id++;
	}

	public void addWave(SpawnPoint w){
		waves.add(w);
	}

	public int getWaveId(){
		return id;
	}
	
	public int getCycle() {
		return cycle;
	}

	@Override
	protected void initActions() throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {
		super.initActions();
		FSMBehaviour fsmb = createBehavior(FSMBehaviour.class.getName());		
		FSM fsm = fsmb.getFsm();
		ControlWaves c = (ControlWaves) fsm.createState(new ControlWaves(this));
		Wait w = (Wait) fsm.createState(new Wait());
		NextWave n = (NextWave) fsm.createState(new NextWave(this));

		fsm.createTransition(new WavesOver(this), c.getId(),w.getId());
		TimeTransition t = (TimeTransition) fsm.createTransition(new TimeTransition(2000),w.getId(),n.getId());
		n.setTransition(t);
		fsm.createTransition(new AlwaysTrue(), n.getId(), c.getId());
	}


	public boolean areWavesOver() {
		for (SpawnPoint w  : waves) {
			if(!w.isOVer())
				return false;
		}
		return true;
	}

	public boolean isBoss() {
		return id%cycle == 0;
	}

}
