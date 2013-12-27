
package game.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.entity.Entity;
import engine.entity.Notification;
import engine.message.BaseMessage;
import engine.message.PlaySound;
import engine.message.PlaySound.Order;
import engine.trigger.ConditionTrigger;
import engine.trigger.PositionTrigger.Target;
import game.SubWaveInfos;
import game.SushiController;
import game.behavior.SpawnPoint;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.conditions.WaveCondition;
import game.constants.Constants;
import game.constants.Constants.Block;
import game.constants.Constants.DropType;
import game.constants.Sounds;
import game.constants.Strings;
import game.factory.DropFactory;
import game.factory.WaveFactory;
import game.gui.WaveGUI;
import game.levels.GameLevel;
import game.message.DestroyWall;
import game.message.GameScoreMsg;
import game.message.ScoreMessage;
import game.message.SushiMessageType;
import game.scene.GameScene;
import game.trigger.MapExit;

/**
 * Use the current level data to produce waves
 * @author Godjam
 *
 */
public class WaveController extends Entity {
	Array<SpawnPoint> spawnPoints = new Array<SpawnPoint>();
	Array<Rectangle> areas = new Array<Rectangle>(); 
	Array<Rectangle> wallToDestroy = new Array<Rectangle>();
	//Array<ConditionTrigger> triggers = new Array<ConditionTrigger>();
	Rectangle dropZone;
	WaveCondition endCondition;
	int waveId = 0;
	int score = 0;
	Boolean isDone = false; 
	
	protected float chainModifierTime = Constants.chainReleaseTime;
	protected float chainModifier = 0;
	int decRate = 1;
	public float gameScore = 0;
	public float timeLimit = Constants.waveTimeLimit;
	private float transitionTime = Constants.waveTransition;

	public float timeAtMax = 0;
	public float time = 0;
	
	boolean n = false;
	boolean p;
	private GameLevel currentLevel;
	private GameScene currentScene;

	public WaveController(GameLevel currentLevel, GameScene currentScene) {
		this.currentLevel = currentLevel;
		this.currentScene = currentScene;
		this.endCondition = currentLevel.getVictoryCondition();
	}

	private void generateZones() {
		float s = SushiController.TILE_SIZE;
		for(int i=0 ; i<currentLevel.getMap().getWidth(); ++i ){
			for(int j=0 ; j<currentLevel.getMap().getHeight(); ++j ){
				
				// spawn points
				if(currentLevel.getMap().get(j, i) == Block.SpawnPoint.ordinal()) {
					areas.add(new Rectangle(i*s, j*s, s, s));
				}
				
				// drop zone
				else if (currentLevel.getMap().get(j, i) == Block.DropZone.ordinal()) {
					dropZone = new Rectangle(i*s, j*s, s, s);
				}
				
				// next level zone
				else if (currentLevel.getMap().get(j, i) == Block.NextLevel.ordinal()) {
					wallToDestroy.add(new Rectangle(i*s, j*s, s, s));
				}
			}
		}
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		generateZones();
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

	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		// update conditionTriggers
		//for(ConditionTrigger t : triggers)
			//t.update();
		
		// chains combo
		chainModifierTime -= dTime;
		if(chainModifierTime <= 0 && chainModifier > 1)
			updateChainModifier(-1);

		if(isDone)	return;
		
		boolean timeOver = (timeLimit <= 0);
		boolean subwavesOver = areSubwavesOver();
		boolean transitionOver = transitionOver();
		
		// cheats
		checkCheatKeys();


		time += dTime;
		if(chainModifier == 50)
			timeAtMax += dTime;
		if(timeLimit >0)
			timeLimit -= dTime;

		// no more mobs : time left -> bonus
		if( subwavesOver && !timeOver ){
			addScore(Math.min(timeLimit, 30*dTime)/1000*37);
			timeLimit -= 30*dTime;
		}
		
		// transition 
		if( subwavesOver && !transitionOver ) {
			transitionTime -= dTime;
		}
			
		// check for a drop and end of level
		if(subwavesOver && transitionOver && !isDone) {
			transitionTime = 0;
				
			// end of wave drop 
			if(waveId> 0) drop(currentLevel.reward(waveId-1));
			
			// checkEndOfLevel
			checkEndOfLevel();
		}	
	
		// ready for the next wave ?
		if(subwavesOver && transitionOver && !isDone) {
			// next wave 
			next();
		}
	}

	private void checkCheatKeys() {
		if(Gdx.input.isKeyPressed(Keys.N) && Constants.cheatEnabled ){
			if(!n){
				n = true;
				next();
			}
		}else
			n = false;
		
		if(Gdx.input.isKeyPressed(Keys.BACKSPACE) && Constants.cheatEnabled) {
			for (SpawnPoint w  : spawnPoints)
				w.killAll();
		}
	}

	private void checkEndOfLevel() {
		if(endCondition.isVerified(currentLevel, this) == false) return;
		
		drop(currentLevel.levelReward());
		mSimController.registerEntity(new Notification(Strings.victory), dropZone.x, dropZone.y);	
		isDone = true;
		System.out.println("EOLvl");
		
		for(Rectangle area : wallToDestroy) {
			mSimController.sendMessage(new DestroyWall(area));
			mSimController.sendMessage(new PlaySound(Sounds.rocketHit));
		}
		
		mSimController.createTrigger(new MapExit(currentScene, new Vector2(mSimController.WORLD_W,mSimController.WORLD_H/2),Target.ALLY),
			0, 0.2f, -2);
	}

	private void addScore(float f) {
		gameScore += (waveId)*f;
	}

	public void next() {
		// nothing to spawn in this case
		if(waveId >= currentLevel.getWaveCount()) return;
		
		upgradeBackup();
		
		//playMusic();
		updateTimeLimit();
		clearSubWaves();
		mSimController.registerEntity(new Notification(Strings.waves + (waveId+1) + " / " +currentLevel.getWaveCount()), dropZone.x, dropZone.y);
		
		int subWaveId = 0;
		for (Rectangle a : areas) {
			System.out.println("wave "+ waveId + " subwave " + subWaveId);
			SubWaveInfos subWave = WaveFactory.create(	currentLevel.getSubWaveType(waveId, subWaveId), 
														currentLevel.getSubWaveToSpawnCount(waveId, subWaveId));
			SpawnPoint w = (SpawnPoint) mSimController.createTrigger(new SpawnPoint(), 0, 1, -2);
			w.init(this, subWave, a, currentLevel.loots(waveId));
			addSpawnPoint(w);
			++subWaveId;
		}
		addScore(137);
		++waveId;
	}

	private void updateTimeLimit() {
		timeLimit = Constants.waveTimeLimit;
		if(isBoss())
			timeLimit+=20000;
		transitionTime = Constants.waveTransition;
	}

	private void playMusic() {
		if(getWaveId()%5 == 0 || isBoss())
			mSimController.sendMessage(new PlaySound(Sounds.breakALeg, -1, true, false, Order.play));
	}

	public void addSpawnPoint(SpawnPoint w){
		spawnPoints.add(w);
	}

	public void upgradeBackup(){
		if(getWaveId() == 5){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new DualGun());
				Constants.weapons.removeValue(DropType.DualGun, false);
			}
		}

		if(getWaveId() == 15){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new SMG());
				Constants.weapons.removeValue(DropType.SMG, false);
			}
		}

		if(getWaveId() == 30){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new Shotgun());
				Constants.weapons.removeValue(DropType.Shotgun, false);
			}
		}

		if(getWaveId() == 50){
			for (Entity e : mSimController.getPlayers()) {
				SushiHero h = (SushiHero) e;
				h.setBackup(new FlameThrower());
				Constants.weapons.removeValue(DropType.FlameThrower, false);
			}
		}
	}
	
	public void drop(DropType d) {
		
		float x = MathUtils.random.nextFloat()*dropZone.width+dropZone.x;
		float y = MathUtils.random.nextFloat()*dropZone.height+dropZone.y;
		DropFactory.createDrop(mSimController, d, x, y);
		mSimController.sendMessage(new PlaySound(Sounds.drop));
	}

	void deleteSpawnPoints(){
		for (SpawnPoint p : spawnPoints) {
			p.clear();
			p.cancel();
		}
	}

	public boolean areSubwavesOver() {
		if(timeLimit <= 0 ){
			return true;
		}
		for (SpawnPoint w  : spawnPoints) {
			if(!w.isOver() )
				return false;
		}
		return true;
	}

	private boolean transitionOver() {
		return transitionTime <= 0;
	}

	public Array<SpawnPoint> getSpawnpoints() {
		return spawnPoints;
	}

	public void clearSubWaves(){
		for (SpawnPoint p : spawnPoints) {
			if(p.isOver())
				p.cancel();
		}
		spawnPoints.clear();
	}

	public int getWaveId(){
		return waveId;
	}

	/**
	 * It's a boss wave if the wavetype is set to boss
	 */
	public boolean isBoss() {
		return currentLevel.isBoss(waveId);
	}

	public int getTimeUntilNextWave(){
		return (int) (timeLimit+transitionTime);
	}

	public int getRemaining() {
		int cnt = 0;
		for (SpawnPoint p : spawnPoints) {
			cnt += p.getRemaining();
		}
		return cnt;
	}

	public void dispose() {
		super.dispose();
		deleteSpawnPoints();
	}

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
