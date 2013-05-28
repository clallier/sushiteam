package game.gui;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.behavior.LayoutBehavior;
import game.Constants;
import game.entity.Hero;

public class HeroesGUI extends LayoutBehavior {
	Array<HeroInfo> infos = new Array<HeroInfo>();

	@Override
	protected void initGUI() {
		Table table1 = new Table();
		Table table2 = new Table();
		int i = 0;
		for (Entity e : mSimController.getPlayers()) {
			Hero h = (Hero)e;
			HeroInfo info = new HeroInfo(h,mSimController);
			Table t = table1;
			if(i >= 2)
				t = table2;
			t.add(info).width(Constants.screenw/8);
			infos.add(info);
		}
		layout.add(table1).width(Constants.screenw/4);
		layout.add().width(Constants.screenw/2);
		layout.add(table2).width(Constants.screenw/4);
		layout.setPosition(0, Constants.screenh/2-50);
	}

	@Override
	protected void updateGUI(float dt) {
		for (HeroInfo i : infos) {
			i.update();
		}
		
	}

}
