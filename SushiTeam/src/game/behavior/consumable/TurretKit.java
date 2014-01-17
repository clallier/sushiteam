package game.behavior.consumable;

import engine.entity.Entity;
import game.behavior.consumable.placable.Placable;
import game.constants.Textures;
import game.entity.Turret;

public class TurretKit extends Placable{
	
	public TurretKit() {
		super();
		weaponTexture = Textures.turretR;
	}

	@Override
	public String getName() {
		return "T6-2831 Defence kit\n(turret)";
	}

	@Override
	public Entity getModel() {
		return new Turret();
	}
	
}
