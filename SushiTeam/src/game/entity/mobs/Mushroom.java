package game.entity.mobs;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.skill.FireWeapon;
import game.behavior.skill.Skill;
import game.behavior.weapon.Spit;
import game.constants.Constants;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class Mushroom extends Mob{
		
	@Override
	protected void initActions() {
		super.initActions();
		Skill skill = new FireWeapon(new Spit()); skill.setCooldown(3000); skill.setExecTime(100);
		initFsm(skill);
	}
	
	protected void initTexture() {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		dammage.setValues(Constants.spitterHP,	0);
		
		box.setAsBox(Constants.mushSize.x, Constants.mushSize.y);
		setSize(Constants.mushSize.x, Constants.mushSize.y);
		anims.put("default", Models.mushStop);
		anims.put("running", Models.mush);
		anims.put("bash", Models.mushBash);
			
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}

	@Override
	public float getHeatOrientation() {
		// TODO Auto-generated method stub
		return 0;
	}
}
