package game.levels;
import engine.entity.Entity;
import engine.tileMap.ArrayGrid;
import game.Constants;
import game.Constants.ConsoDrop;
import game.Constants.WeaponDrop;
import game.behavior.weapon.Weapon;
import game.entity.boxes.Box;
import game.genetics.GeneticController.waveType;

import com.badlogic.gdx.utils.Array;

/**
 * Represent a game level
 * Used by the SimulationController to store the current level
 * @author Godjam
 *
 */
public abstract class GameLevel {
	protected ArrayGrid<Integer> blocks;
	protected String intro;
	protected Array<waveType> waves;
	protected Array<WeaponDrop> weapons;
	protected Array<ConsoDrop> loots;
	protected Entity victoryCondition;
	
	public GameLevel(int h, int w) {
		blocks = new ArrayGrid<Integer>(w, h);
		intro = new String();
		waves = new Array<waveType>();
		weapons = new Array<WeaponDrop>();
		loots = new Array<ConsoDrop>();
		victoryCondition = new Entity(); // TODO
	}
	
	/**
	 * Permit to set the blocks grid
	 */
	public abstract void init();
	
	private void setGridValue(int x, int y, int value) {
		blocks.add(value, y, x);
	}
	
	private void addWaveInfos(waveType wave, WeaponDrop weapon, ConsoDrop conso) {
		waves.add(wave);
		weapons.add(weapon);
		loots.add(conso);
	}
}
