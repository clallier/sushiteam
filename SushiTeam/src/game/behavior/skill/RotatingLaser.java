package game.behavior.skill;

import game.behavior.weapon.Laser;

public class RotatingLaser extends Skill{

	Laser laser;
	private float omega = (float) (Math.PI/2);
	
	public void setLaser(Laser laser) {
		this.laser = laser;
	}

	@Override
	public void execute() {
		laser.FireToggled();
		mEntity.getBody().setAngularVelocity(omega);
	}

	@Override
	public void end() {
		laser.FireToggled();
	}

}
