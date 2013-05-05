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
import game.SushiGame;
import game.entity.Boss;
import game.entity.Mob;
import game.genetics.GeneticController;
import game.genetics.WaveGenome;
import game.message.DestroyWall;
import game.message.ScoreMessage;
import game.message.SushiMessageType;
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
	int cycle = 5;
	int score = 0;
	private WaveGenome g;

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.Score){
			ScoreMessage m = (ScoreMessage) msg;
			score += m.score;
			return true;
		}
		return super.sendMessage(msg);

	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		areas.add(new Rectangle(79,35,1,30));
	}

	@Override
	protected void initFixture() {

	}

	int maxLvl = 100;

	public void next() {
		if(SushiGame.simulate){
			clear(); //Clear mobs after every wave for simulation!
			for (Entity p : mSimController.getPlayers()) {
				p.getBody().setTransform(10, 40, 0);
			}
			submitScore();
			score = 0;
			if(getWaveId() >= maxLvl)
				id = 0;
		}
		SpawnPoint w = null;
		clearWaves();
		int timer = 1;
		if(SushiGame.simulate)
			timer = 0;
		try {
			if(isBoss() && !(areas.size > 20) && !SushiGame.simulate){
				g = genc.getWave(computeBudget(), 1);
				float x = MathUtils.random(Gdx.graphics.getWidth()/2) + Gdx.graphics.getWidth()/4;
				x /= getScaleFactor();
				float y = 0;
				if(MathUtils.random(1) == 0){
					y = (Gdx.graphics.getHeight()-40)/getScaleFactor();
				}
				Rectangle r = new Rectangle(x,y,12,4);
				areas.add(r);
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, timer, -2);
				Vector2 p = new Vector2(r.x,r.y);
				p.x -= 40;
				p.y -= 40;
				w.init(g,0,1,r, Boss.class.getName(),1,p,getWaveSpeed());
				addWave(w);
				mSimController.sendMessage(new DestroyWall(r));
			}
			g = genc.getWave(computeBudget(), areas.size);
			int areaid = 0;
			int offset = 0;
			for (Rectangle a : areas) {
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, timer, -2);
				Vector2 p = new Vector2(a.x+a.width/2,a.y+a.height/2);
				p.x -= 40;
				p.y -= 40;
				p.x = -p.x;
				p.y = -p.y;
				w.init(g,offset,g.repartition.get(areaid),a, Mob.class.getName(),10,p,getWaveSpeed());
				offset += g.repartition.get(areaid);
				addWave(w);
				areaid++;
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		id++;
	}

	void clear(){
		for (SpawnPoint p : waves) {
			p.clear();
		}
	}


	void submitScore(){
		if(g != null)
			genc.submitWave(g,score);
	}

	private float computeBudget() {
		return 10*(1+id/cycle);
	}

	private float getWaveSpeed() {
		return 10+id/5;
	}

	public Array<SpawnPoint> getWaves() {
		return waves;
	}

	public void clearWaves(){
		for (SpawnPoint p : waves) {
			p.cancel();
		}
		waves.clear();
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

	public void dispose() {
		genc.saveGenomes();
	}

}
