package game.behavior.skill;

import engine.Entity;
import engine.SimulationController;
import game.behavior.weapon.Weapon;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class FireWeapon extends Skill{

	Weapon weapon;
	
	public FireWeapon(){
		super();
	}
	
	public FireWeapon(Weapon w){
		setweapon(w);
	}
	
	public void setweapon(Weapon weapon) {
		this.weapon = weapon;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		if(weapon != null)
			entity.createBehavior(weapon);
		entity.getRenderer().setColor(Color.GREEN);
	}
	
	@Override
	public void execute() {
		selectOrientation();
		weapon.FireToggled(true);
	}

	private void selectOrientation() {
		Array<Entity> players = mSimController.getPlayers();
		if(players.size == 0)
			return;
		Entity p = players.get(MathUtils.random.nextInt(players.size));
		Vector2 pos = p.getBody().getPosition();
		mEntity.lookAt(pos);
	}

	@Override
	public void end() {
		weapon.FireToggled(false);
		mEntity.getBody().setAngularVelocity(0);
	}
	float blinkTime = 500;
	@Override
	public void update(float dTime) {
		super.update(dTime);

	}

}
