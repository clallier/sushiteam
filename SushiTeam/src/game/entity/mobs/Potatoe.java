package game.entity.mobs;

import com.badlogic.gdx.utils.ObjectMap;

import engine.render.OrientedAnim;
import game.Constants;
import game.Models;
import game.SlowFog;
import game.behavior.AnimSwapper;
import game.behavior.HasteAura;
import game.behavior.weapon.MobSuicide;

public class Potatoe extends Mob {

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new SlowFog());
	}
		
	@Override
	protected void initTexture () {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();

		dammage.setValues(Constants.masherHP,	0);
		anims.put("default", Models.masherStop);
		anims.put("running", Models.masher);
		anims.put("bash", Models.masherBash);
		box.setAsBox(Constants.masherSize.x, Constants.masherSize.y);
		setSize(Constants.masherSize.x, Constants.masherSize.y);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
		
		if(hasBehaviour(HasteAura.class)) {
			swapper.setMod("karma", Models.karmaBlue);
			
		if(hasBehaviour(SlowFog.class)) {
			swapper.setMod("karma", Models.karmaRed);
			
		setFovRadius(6f);
	}
}
