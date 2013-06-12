
package game.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.message.BaseMessage;
import engine.message.PlaySound;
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
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.Weapon;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.LifeBox;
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
	boolean p;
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

		if(Gdx.input.isKeyPressed(Keys.TAB) && Constants.cheatEnabled ){
			if(!p){
				p = true;
				EngineValues.box2DDebug = !EngineValues.box2DDebug;
			}
		}else
			p = false;
		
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
			upgradeBackup();
			drop();	
		}
		id++;
		
		timeLimit = Constants.waveTimeLimit;
		if(isBoss())
			timeLimit+=20000;
		transitionTime = Constants.waveTransition;
		
		SpawnPoint w = null;
		clearWaves();
		
		int timer = 1;
		if(Constants.simulation)
			timer = 0;
		
		float x = 0;
		float y = 0;


		if(isBoss() && !(areas.size > 20) && !Constants.simulation){
			x = (Constants.worldw/8 + MathUtils.random(Constants.worldw/2));
			y = (Constants.worldh-Constants.buildinSize.y*2);

			SpawnBoss(timer,new Vector2(x,y));
			x = (Constants.worldw/8 + MathUtils.random(Constants.worldw/2));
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
				if(getWaveId()%3 == 0){
					drops.add(dropType.weapon);
				}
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
		int size = 2;
		Rectangle area = new Rectangle(x-Constants.buildinSize.x*2*size/2,y,size*Constants.buildinSize.x*2,Constants.buildinSize.y*2);
		areas.add(area);
		SpawnPoint w = (SpawnPoint) mSimController.createTrigger(new SpawnPoint(), 0, timer, -2);
		Vector2 p = new Vector2(Constants.w/2,Constants.h/2);
		p.x -= area.x;
		p.y -= area.y;
		Array<dropType> drops = new Array<dropType>();
		drops.add(dropType.overdrive);
		w.init(this, g,area, MobType.Boss,2,p,getWaveSpeed(),drops);
		addWave(w);
		size = 4;
		Rectangle r = new Rectangle(x-Constants.buildinSize.x*2*size/2,y-2*Constants.buildinSize.y,size*Constants.buildinSize.x*2,Constants.buildinSize.y*8);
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

	public void upgradeBackup(){
		if(getWaveId() == 10){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new DualGun());
				Constants.weapons.removeValue(WeaponDrop.DualGun, false);
			}
		}

		if(getWaveId() == 20){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new SMG());
				Constants.weapons.removeValue(WeaponDrop.SMG, false);
			}
		}

		if(getWaveId() == 30){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new Shotgun());
				Constants.weapons.removeValue(WeaponDrop.Shotgun, false);
			}
		}

		if(getWaveId() == 40){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new FlameThrower());
				Constants.weapons.removeValue(WeaponDrop.FlameThrower, false);
			}
		}
	}
	
	public void drop()  {
		if(getWaveId()%10 == 0){
			drop(Drop.revive);
			return;
		}

		if(isBoss()){
			drop(Drop.life);
		}
		
		if(getWaveId()%3 == 1){
			drop(Drop.Conso);
			return;
		}
		
	}


	public void drop(Drop d) {
		float x = MathUtils.random.nextInt((int) Constants.worldw/4)+5;
		float y = (int) (MathUtils.random(Constants.worldh/2)+Constants.worldh/4);

		switch (d) {
		case Ammo:
			AmmoBox a = (AmmoBox) mSimController.createEntity(new AmmoBox(), x, y);
			Array<Entity> players = mSimController.getPlayers();
			SushiHero h = (SushiHero) players.get(MathUtils.random(players.size-1));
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
		case life:
			mSimController.createEntity(new LifeBox((int) (Constants.heroHp/2)), x,y);
			break;
		default:
			break;
		}
		mSimController.sendMessage(new PlaySound(Sounds.drop));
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

	int decRate = 1;
	public float updateChainModifier(float modifier) {
		float v = 1f + chainModifier * Constants.chainBonus;
		if((modifier <0 &&chainModifier > 0) || (modifier >0 && chainModifier < Constants.maxChain))
			chainModifier += modifier;
		if(modifier < 0){
			decRate += 1;
		}else{
			decRate = 1;
		}
		chainModifierTime = Constants.chainReleaseTime/decRate;
		return v;
	}

	public float getChainModifier() {
		return chainModifier;
	}


}
