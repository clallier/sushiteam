package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.fsm.FSM;
import engine.message.BaseMessage;
import engine.message.SoundMessage;
import game.Ammo.AmmoType;
import game.Constants;
import game.Sounds;
import game.SushiGame;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.Weapon;
import game.entity.Boss;
import game.entity.Hero;
import game.entity.Mob;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;
import game.genetics.GeneticController;
import game.genetics.WaveGenome;
import game.gui.WaveGUI;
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
	int id = 1;
	int cycle = 5;
	int score = 0;
	int maxLvl = 100;
	public float timeLimit = Constants.waveTimeLimit;
	float consoDrop = Constants.consoPerCycle/cycle;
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
	public void update(float dTime) {
		super.update(dTime);
		timeLimit -= dTime;
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		areas.add(new Rectangle(Constants.worldw-1,Constants.worldh/2-Constants.worldh/4,1,Constants.worldh/2));
	}

	@Override
	protected void initActions() throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(WaveGUI.class.getName());
		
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

	@Override
	protected void initFixture() {

	}

	public void next() {
		if(SushiGame.simulate){
			clear(); //Clear mobs after every wave for simulation!
			for (Entity p : mSimController.getPlayers()) {
				p.getBody().setTransform(10, Constants.worldh/2, 0);
			}
			submitScore();
			score = 0;
			if(getWaveId() >= maxLvl)
				id = 0;
		}else{
			drop();
		}
		timeLimit = Constants.waveTimeLimit;
		SpawnPoint w = null;
		clearWaves();
		int timer = 1;
		if(SushiGame.simulate)
			timer = 0;
		try {
			if(isBoss() && !(areas.size > 20) && !SushiGame.simulate){
				g = genc.getWave(computeBudget(), 1);
				float x = MathUtils.random(Constants.w/2) + Constants.w/4;
				float y = 0;
				if(MathUtils.random(1) == 0){
					y = (Constants.h-Constants.h/2);
				}
				Rectangle r = new Rectangle(x,y,3*Constants.wallSize,Constants.wallSize);
				areas.add(r);
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, timer, -2);
				Vector2 p = new Vector2(Constants.w/2,Constants.h/2);
				p.x -= r.x;
				p.y -= r.y;
				w.init(g,0,1,r, Boss.class.getName(),1,p,getWaveSpeed());
				addWave(w);
				mSimController.sendMessage(new DestroyWall(r));
			}
			g = genc.getWave(computeBudget(), areas.size);
			int areaid = 0;
			int offset = 0;
			for (Rectangle a : areas) {
				w = mSimController.createTrigger(SpawnPoint.class.getName(), 0, timer, -2);
				Vector2 p = new Vector2(0,0);
				p.x = Constants.w/2;
				p.y = Constants.h/2;
				p.x -= a.x+a.width/2;
				p.y -= a.y+a.height/2;
				w.init(g,offset,g.repartition.get(areaid),a, Mob.class.getName(),3,p,getWaveSpeed());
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

	public enum Drop {Ammo,Conso,Turret,Weapon};

	public void drop()  {
		switch (getWaveId()){
		case 1:		
			drop(Drop.Conso);
			return;
		case 2:
			drop(Drop.Weapon);
			return;
		case 3:
			drop(Drop.Conso);
			return;
		case 4:
			drop(Drop.Ammo);
			return;
		}

		double r = MathUtils.random.nextDouble();
		if(isBoss()){
			float drop = 1-Constants.bossConsoDrop;
			if(r >= drop){
				drop(Drop.Turret);
			}else
				drop(Drop.Weapon);
		}else{
			float drop = 1-Constants.weaponDrop;
			if(r >= drop){
				drop(Drop.Weapon);
				return;
			}
			drop -= consoDrop;
			if(r >=(drop)){
				drop(Drop.Conso);
				return;
			}
			drop(Drop.Ammo);
			return;
		}
	}


	public void drop(Drop d) {
		int x = MathUtils.random.nextInt(Constants.worldw);
		int y = MathUtils.random(Constants.worldh-10)+5;
		try {

			switch (d) {
			case Ammo:
				AmmoBox a;
				a = mSimController.createEntity(AmmoBox.class.getName(), x, y);
				Array<Entity> players = mSimController.getPlayers();
				Hero h = (Hero) players.get(MathUtils.random(players.size-1));
				if(h.getPrimary() != null)
					a.setAmmo(h.getPrimary().getAmmo().getType());
				else
					a.setAmmo(AmmoType.Bullet);
				break;
			case Conso:
				ConsoBox b = mSimController.createEntity(ConsoBox.class.getName(), x, y);
				b.setWeapon((Weapon) b.createBehavior(Constants.conso.get(MathUtils.random.nextInt(Constants.conso.size))));
				break;
			case Weapon:
				int wid = id/cycle;
				wid = Math.min(wid, Constants.weaponsTiers.size);
				WeaponBox c = mSimController.createEntity(WeaponBox.class.getName(), x, y);
				Array<String> we = Constants.weaponsTiers.get(wid);
				c.setWeapon((Weapon)c.createBehavior(we.get(MathUtils.random.nextInt(we.size))));
				break;
			case Turret:
				ConsoBox t = mSimController.createEntity(ConsoBox.class.getName(), x, y);
				t.setWeapon((Weapon) t.createBehavior(TurretKit.class.getName()));
				break;
			default:
				break;
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		mSimController.sendMessage(new SoundMessage(Sounds.drop));
	}

	void submitScore(){
		if(g != null)
			genc.submitWave(g,score);
	}

	void clear(){
		for (SpawnPoint p : waves) {
			p.clear();
		}
	}

	private float computeBudget() {
		if(isBoss()){
			return Constants.BossBaseBudget+Constants.BossIncBudget*(id/cycle);
		}
		return Constants.BaseBudget+Constants.IncBudget*(id/cycle);
	}

	private float getWaveSpeed() {
		return 9+id/5;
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

	public boolean areWavesOver() {
		if(timeLimit < 0 ){
			return true;
		}
		for (SpawnPoint w  : waves) {
			if(!w.isOver() )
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

	public int getRemaining() {
		int cnt = 0;
		for (SpawnPoint p : waves) {
			cnt += p.getRemaining();
		}
		return cnt;
	}



}
