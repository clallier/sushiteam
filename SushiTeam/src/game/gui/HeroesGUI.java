package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;

import engine.behavior.LayoutBehavior;
import engine.entity.Entity;
import game.Constants;
import game.Textures;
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
			t.add(info).width(Constants.screenw/8).pad(20);
			infos.add(info);
			i++;
		}
		layout.add(table1).width(Constants.screenw/4).left();
		layout.add().width(Constants.screenw/2.5f);
		layout.add(table2).width(Constants.screenw/4).right();
		try {
			layout.setBackground(mSimController.getSimulationRenderer().mAssets.getTexture(Textures.valid));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		layout.setPosition(0, Constants.screenh/2-50);
	}

	@Override
	protected void updateGUI(float dt) {
		for (HeroInfo i : infos) {
			i.update(dt);
		}
		
	}

}
