package game.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.message.BaseMessage;
import engine.message.SoundMessage;
import game.Ammo.AmmoType;
import game.Constants;
import game.Constants.Drop;
import game.Constants.MobType;
import game.Constants.WeaponDrop;
import game.Sounds;
import game.behavior.MobDropOnDeath.dropType;
import game.behavior.SpawnPoint;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.tags.KO;
import game.behavior.weapon.Weapon;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;
import game.factory.WeaponFactory;
import game.genetics.GeneticController;
import game.genetics.WaveGenome;
import game.gui.WaveGUI;
import game.message.DestroyWall;
import game.message.GameScoreMsg;
import game.message.ScoreMessage;
import game.message.SushiMessageType;

public class WaveController extends Entity {
	Array<SpawnPoint> waves = new Array<SpawnPoint>();
	Array<Rectangle> areas = new Array<Rectangle>();
	GeneticController genc = new GeneticController();
	int id = 0;
	int cycle = Constants.waveCycle;
	int score = 0;
	int maxLvl = 100;

	protected float chainModifierTime = Constants.chainReleaseTime;
	protected float chainModifier = 0;
	public float gameScore = 0;
	public float timeLimit = Constants.waveTimeLimit;
	private float transitionTime = Constants.waveTransition;

	public float timeAtMax = 0;
	public float time = 0;

	float consoDrop = Constants.consoPerCycle/cycle;
	private WaveGenome g;

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		areas.add(new Rectangle(Constants.worldw-1,Constants.worldh/2-Constants.worldh/4,1,Constants.worldh/2));
	}

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new WaveGUI());
	}

	@Override
	protected void initFixture() {

	}

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.Score){
			ScoreMessage m = (ScoreMessage) msg;
			score += m.score;
			return true;
		}
		if(msg.messageType == SushiMessageType.GameScore){
			GameScoreMsg m = (GameScoreMsg) msg;
			gameScore+=m.score;

			return true;
		}
		return super.sendMessage(msg);
	}

	boolean n = false;
	@SuppressWarnings("unused")
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(Gdx.input.isKeyPressed(Keys.N) && Constants.cheatEnabled ){
			if(!n){
				n = true;
				next();
			}
		}else
			n = false;

		if(Gdx.input.isKeyPressed(Keys.V) && Constants.cheatEnabled ){
			if(!n){
				n = true;
				drop(Drop.Weapon);
			}
		}else
			n = false;
		
		time += dTime;
		if(chainModifier == 50)
			timeAtMax += dTime;
		if(timeLimit >0)
			timeLimit -= dTime;

		if(areWavesOver()){
			if(timeLimit > 0){
				addScore(Math.min(timeLimit, 30*dTime)/1000*37);
				timeLimit -= 30*dTime;
			}
			if(transitionOver()){
				transitionTime = 0;
				next();
			}else{
				transitionTime -= dTime;
			}
		}

		chainModifierTime -= dTime;
		if(chainModifierTime <= 0 && chainModifier > 1)
			updateChainModifier(-1);

	}

	private void addScore(float f) {
		gameScore += (id)*f;
	}

	public void next() {
		if(Constants.simulation){
			deleteWaves(); //Clear mobs after every wave for simulation!
			for (Entity p : mSimController.getPlayers()) {
				p.getBody().setTransform(10, Constants.worldh/2, 0);
			}
			submitScore();
			score = 0;
			if(getWaveId() >= maxLvl)
				id = 0;
		}else{
			for (Entity p  : mSimController.getPlayers()) {
				drop();	
				if(p.hasBehaviour(KO.class))	
					drop(Drop.revive);
			}
		}
		id++;

		timeLimit = Constants.waveTimeLimit;
		if(isBoss())
			timeLimit+=20;
		transitionTime = Constants.waveTransition;
		SpawnPoint w = null;
		clearWaves();
		int timer = 1;
		if(Constants.simulation)
			timer = 0;
		float x = 0;
		float y = 0;
		
		
		if(isBoss() && !(areas.size > 20) && !Constants.simulation){
			x = (Constants.worldw-Constants.worldw/2);
			y = (Constants.worldh-Constants.buildinSize.y*2);
				
			SpawnBoss(timer,new Vector2(x,y));
			y = Constants.buildinSize.y*2;
			if(getWaveId() >6)
				SpawnBoss(timer,new Vector2(x,y));
		}
		int  area = 0;

		for (Rectangle a : areas) {
			g = genc.getWave(computeBudget()/areas.size,getWaveId());
			w = (SpawnPoint) mSimController.createTrigger(new SpawnPoint(), 0, timer, -2);
			Vector2 p = new Vector2(0,0);
			p.x = Constants.worldw/2;
			p.y = Constants.worldh/2;
			p.x -= a.x+a.width/2;
			p.y -= a.y+a.height/2;
			Array<dropType> drops = new Array<dropType>();
			if(area == 0){
				drops.add(dropType.life);
				drops.add(dropType.ammo);
				drops.add(dropType.ammo);
				drops.add(dropType.stim);
			}
			area ++;

			w.init(this, g,a, MobType.Mob,g.getRepartition(0)/10f,p,getWaveSpeed(),drops);
			addWave(w);
		}
		addScore(137);
	}


	private void SpawnBoss(int timer,Vector2 pos) {
		g = genc.getBoss();
		float x = pos.x;
		float y = pos.y;
		
		Rectangle r = new Rectangle(x,y,3*Constants.buildinSize.x*2,Constants.buildinSize.y*2);
		areas.add(r);
		SpawnPoint w = (SpawnPoint) mSimController.createTrigger(new SpawnPoint(), 0, timer, -2);
		Vector2 p = new Vector2(Constants.w/2,Constants.h/2);
		p.x -= r.x;
		p.y -= r.y;
		Array<dropType> drops = new Array<dropType>();
		drops.add(dropType.overdrive);
		w.init(this, g,r, MobType.Boss,2,p,getWaveSpeed(),drops);
		addWave(w);
		mSimController.sendMessage(new DestroyWall(r));
	}

	public void addWave(SpawnPoint w){
		waves.add(w);
	}

	private float computeBudget() {
		float w = (1f*id)/cycle;
		if(isBoss()){
			return mSimController.getPlayers().size*Constants.BossBaseBudget+mSimController.getPlayers().size*Constants.BossIncBudget*(w-1);
		}
		return mSimController.getPlayers().size*Constants.BaseBudget+mSimController.getPlayers().size*Constants.IncBudget*(w);
	}

	private float getWaveSpeed() {
		return Constants.mobSpeed;//(6+id/cycle);
	}

	public void drop()  {
	
		
		
		switch (getWaveId()){
		case 0:
			return;
		case 1:		
			drop(Drop.Conso);
			return;
		case 2:
			drop(Drop.Weapon);
			return;
		}

		double r = MathUtils.random.nextDouble();
		if(isBoss()){
			drop(Drop.revive);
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
			return;
		}
	}


	public void drop(Drop d) {
		int x = MathUtils.random.nextInt((int) Constants.worldw/2)+Constants.worldw/4;
		int y = (int) (MathUtils.random(Constants.worldh/2)+Constants.worldh/4);

		switch (d) {
		case Ammo:
			AmmoBox a = (AmmoBox) mSimController.createEntity(new AmmoBox(), x, y);
			Array<Entity> players = mSimController.getPlayers();
			Hero h = (Hero) players.get(MathUtils.random(players.size-1));
			if(h.getPrimary() != null)
				a.setAmmo(h.getPrimary().getAmmo().getType());
			else
				a.setAmmo(AmmoType.Bullet);
			break;
		case Conso:
			ConsoBox b = (ConsoBox) mSimController.createEntity(new ConsoBox(), x, y);
			b.setWeapon((Weapon) b.createBehavior(WeaponFactory.createRandomConso()));
			break;
		case Weapon:
			int wid = id/cycle;
			wid = Math.min(wid, Constants.weaponsTiers.size-1);
			WeaponBox c = (WeaponBox) mSimController.createEntity(new WeaponBox(), x, y);
			Array<WeaponDrop> we = Constants.weaponsTiers.get(wid);
			WeaponDrop drop = we.get(MathUtils.random.nextInt(we.size));
			c.setWeapon((Weapon)c.createBehavior(WeaponFactory.createWeapon(drop)));
			break;
		case Turret:
			ConsoBox t = (ConsoBox) mSimController.createEntity(new ConsoBox(), x, y);
			t.setWeapon((Weapon) t.createBehavior(new TurretKit()));
			break;
		case revive:
			t = (ConsoBox) mSimController.createEntity(new ConsoBox(), x, y);
			t.setWeapon((Weapon) t.createBehavior(new Revive()));
			break;

		default:
			break;
		}
		mSimController.sendMessage(new SoundMessage(Sounds.drop));
	}

	void submitScore(){
		if(g != null)
			genc.submitWave(g,score);
	}

	void deleteWaves(){
		for (SpawnPoint p : waves) {
			p.clear();
			p.cancel();
		}
	}

	public boolean areWavesOver() {
		if(timeLimit <= 0 ){
			return true;
		}
		for (SpawnPoint w  : waves) {
			if(!w.isOver() )
				return false;
		}
		return true;
	}

	private boolean transitionOver() {
		return transitionTime <= 0;
	}

	public Array<SpawnPoint> getWaves() {
		return waves;
	}

	public void clearWaves(){
		for (SpawnPoint p : waves) {
			if(p.isOver())
				p.cancel();
		}
		waves.clear();
	}

	public int getWaveId(){
		return id;
	}

	public int getCycle() {
		return cycle;
	}

	public boolean isBoss() {
		return getWaveId()%cycle == 0;
	}

	public int getTimeUntilNextWave(){
		return (int) (timeLimit+transitionTime);
	}

	public int getRemaining() {
		int cnt = 0;
		for (SpawnPoint p : waves) {
			cnt += p.getRemaining();
		}
		return cnt;
	}

	public void dispose() {
		super.dispose();
		deleteWaves();
		//genc.saveGenomes();
	}

	public float updateChainModifier(float modifier) {
		float v = 1f + chainModifier * Constants.chainBonus;
		if((modifier <0 &&chainModifier > 0) || (modifier >0 && chainModifier < Constants.maxChain))
			chainModifier += modifier;
		chainModifierTime = Constants.chainReleaseTime;
		return v;
	}

	public float getChainModifier() {
		return chainModifier;
	}


}
