package game.behavior.consumable;

import engine.entity.Entity;
import game.Textures;
import game.entity.Turret;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class TurretKit extends Consumable{
	
	public TurretKit() {
		weaponTexture = Textures.turretR;
	}

	@Override
	protected boolean use() {
		Entity e = mSimController.createEntity(new Turret(), 0, 0);
		Body src = mEntity.getBody();
		Body b = e.getBody();
		Vector2 pos = src.getPosition();
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		pos.x += (mEntity.getSize().x+1)*cos;
		pos.y += (mEntity.getSize().x+1)*sin;
		b.setTransform(pos, mEntity.getAngle());
		e.updateOrient(mEntity.getAngle());
		return true;
	}

	@Override
	public String getName() {
		return "T-6.28318530718 Construction kit \n (Defense turret)";
	}
	
}
