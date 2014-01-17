package game.behavior.consumable;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.consumable.placable.Placable;
import game.constants.Textures;
import game.entity.TestWall;

import com.badlogic.gdx.math.MathUtils;

public class Barricade extends Placable{

	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		angleOffset = MathUtils.PI/2;
	}
	
	public Barricade() {
		super();
		weaponTexture = Textures.GUIbarricade;
	}

	@Override
	public String getName() {
		return "Insta-Wall";
	}

	@Override
	public Entity getModel() {
		return new TestWall();
	}

}
