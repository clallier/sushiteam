package game.behavior.skill;

import engine.Entity;
import engine.Entity.Orientation;
import game.behavior.weapon.Weapon;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class FireWeapon extends Skill{

	Weapon weapon;
	
	public void setweapon(Weapon weapon) {
		this.weapon = weapon;
	}

	@Override
	public void execute() {
		selectOrientation();
		weapon.FireToggled(true);
	}

	private void selectOrientation() {
		Array<Entity> players = mSimController.getPlayers();
		Entity p = players.get(MathUtils.random.nextInt(players.size));
		Vector2 pos = p.getBody().getPosition();
		mEntity.lookAt(pos);
		//mEntity.setOrient(Orientation.values()[MathUtils.random(3)]);
	}

	@Override
	public void end() {
		weapon.FireToggled(false);
		mEntity.getBody().setAngularVelocity(0);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
	}
	
	@Override
	public String toString() {
		return weapon.getClass().getSimpleName();
	}
}
