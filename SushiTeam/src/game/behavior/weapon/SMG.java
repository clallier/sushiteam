package game.behavior.weapon;


public class SMG extends BaseGun {

	public SMG(){
		super();
		weaponTexture = "smg";
	}
	
	@Override
	protected float getShotPerSec() {
		return 5;
	}	


}
