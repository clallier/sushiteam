package game.behavior.weapon;

public class MiniGun extends BaseGun{

	public MiniGun(){
		super();
		weaponTexture = "minigun";
	}
	
	@Override
	protected float getShotPerSec() {
		return 10;
	}

}
