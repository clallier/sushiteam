package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;

import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.defines.EngineTextures;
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
			if(i%2 == 1)
				t = table2;
			t.add(info).width(EngineValues.screenw/10).pad(20);
			t.row();
			infos.add(info);
			i++;
		}
		layout.add(table1).width(Constants.menuH).top();
		layout.row();
		layout.add(table2).width(Constants.menuH).bottom();
		try {
			layout.setBackground(mSimController.getSimulationRenderer().mAssets.getTexture(EngineTextures.defaultBtnUp));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		layout.setPosition(-(EngineValues.screenw/2-40), 0);
	}

	@Override
	protected void updateGUI(float dt) {
		for (HeroInfo i : infos) {
			i.update(dt);
		}
		
	}

}
