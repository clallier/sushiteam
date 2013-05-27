package game.behavior.skill;

import com.badlogic.gdx.math.MathUtils;

import engine.Entity.Orientation;

import game.behavior.weapon.Weapon;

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
		mEntity.setOrient(Orientation.values()[MathUtils.random(3)]);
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
