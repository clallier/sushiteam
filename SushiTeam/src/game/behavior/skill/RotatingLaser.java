package game.behavior.skill;

import game.behavior.weapon.Laser;

public class RotatingLaser extends Skill{

	Laser laser;
	private float omega = (float) (Math.PI/8);
	
	public void setLaser(Laser laser) {
		this.laser = laser;
		laser.setChargeMax(200);
	}

	@Override
	public void execute() {
		laser.FireToggled(true);
		mEntity.getBody().setAngularVelocity(omega);
	}

	@Override
	public void end() {
		laser.FireToggled(false);
		mEntity.getBody().setAngularVelocity(0);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		mEntity.getBody().setAngularVelocity(omega);
	}

}
