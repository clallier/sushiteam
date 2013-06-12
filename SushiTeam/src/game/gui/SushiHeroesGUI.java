package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.scenes.scene2d.ui.Table;

import engine.defines.EngineTextures;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.gui.HeroesGUI;
import game.entity.SushiHero;

public class SushiHeroesGUI extends HeroesGUI {

	@Override
	protected void initGUI() {
		Table table1 = new Table();
		Table table2 = new Table();
		int i = 0;
		for (Entity e : mSimController.getPlayers()) {
			SushiHero h = (SushiHero)e;
			SushiHeroInfo info = new SushiHeroInfo(h,mSimController);
			Table t = table1;
			if(i%2 == 1)
				t = table2;
			t.add(info).width(EngineValues.screenw/10).pad(20);
			t.row();
			infos.add(info);
			i++;
		}
		layout.add(table1).width(EngineValues.menuH).top();
		layout.row();
		layout.add(table2).width(EngineValues.menuH).bottom();
		try {
			layout.setBackground(mSimController.getSimulationRenderer().mAssets.getTexture(EngineTextures.defaultBtnUp));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		layout.setPosition(-(EngineValues.screenw/2-40), 0);
	}

}
