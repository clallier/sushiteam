package game.gui;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.behavior.LayoutBehavior;
import game.Constants;
import game.entity.Hero;

public class HeroesGUI extends LayoutBehavior {
	Array<HeroInfo> infos = new Array<HeroInfo>();

	@Override
	protected void initGUI() {
		for (Entity e : mSimController.getPlayers()) {
			Hero h = (Hero)e;
			HeroInfo info = new HeroInfo(h,mSimController);
			layout.add(info);
			layout.row();
			infos.add(info);
		}
		layout.setPosition(Constants.viewportw/8, Constants.viewporth-mSimController.getPlayers().size*Constants.viewporth/4);
	}

	@Override
	protected void updateGUI(float dt) {
		for (HeroInfo i : infos) {
			i.update();
		}
		
	}

}
