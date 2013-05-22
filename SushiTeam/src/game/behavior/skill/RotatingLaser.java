package game.behavior.skill;

import game.behavior.weapon.Weapon;

public class RotatingLaser extends Skill{

	Weapon laser;
	private float omega = (float) (Math.PI/8);
	
	public void setLaser(Weapon laser) {
		this.laser = laser;
	}

	@Override
	public void execute() {
		laser.FireToggled(true);
		//mEntity.getBody().setAngularVelocity(omega);
	}

	@Override
	public void end() {
		laser.FireToggled(false);
		mEntity.getBody().setAngularVelocity(0);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		//mEntity.getBody().setAngularVelocity(omega);
	}

	/**
	 * @return the omega
	 */
	public float getOmega() {
		return omega;
	}

	/**
	 * @param omega the omega to set
	 */
	public void setOmega(float omega) {
		this.omega = omega;
	}

}
