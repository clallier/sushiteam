package game.behavior.consumable;

import com.badlogic.gdx.math.MathUtils;

import engine.SimulationController;
import engine.entity.Entity;
import game.Textures;
import game.behavior.consumable.placable.Placable;
import game.entity.testWall;

public class Barricade extends Placable{

	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		angleOffset = MathUtils.PI/2;
	}
	
	public Barricade() {
		weaponTexture = Textures.GUIbarricade;
	}

	@Override
	public String getName() {
		return "Insta-Wall";
	}

	@Override
	public Entity getModel() {
		return new testWall();
	}

}
