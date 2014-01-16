package game.gui;

import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import engine.defines.EngineValues;
import engine.gui.HeroesGUI;
import game.entity.SushiHero;

public class SushiHeroesGUI extends HeroesGUI {

	private SushiHeroInfo info;

	@Override
	protected void initGUI() {
		Skin skin = mSimController.getSimulationRenderer().getSkin();

//		Table table1 = new Table();
//		Table table2 = new Table();
//		int i = 0;
//		for (Entity e : mSimController.getPlayers()) {
//			SushiHero h = (SushiHero)e;
//			SushiHeroGUI2 info = new SushiHeroGUI2(h,mSimController);
//			Table t = table1;
//			if(i%2 == 1)
//				t = table2;
//			t.add(info).width(EngineValues.screenw/10).pad(20);
//			t.row();
//			infos.add(info);
//			i++;
//		}
//		layout.add(table1).width(EngineValues.menuH).top();
//		layout.row();
//		layout.add(table2).width(EngineValues.menuH).bottom();
//
//		layout.setSize(EngineValues.menuH, EngineValues.screenh);
//		layout.setColor(Color.BLACK);
//		layout.setPosition(-EngineValues.viewportW/2, -EngineValues.viewportH/2);
		info = new SushiHeroInfo((SushiHero) mSimController.getPlayers().get(0), mSimController);
		layout.add(info).width(512).height(512);
		layout.setPosition(0, EngineValues.screenh/2-100);
	}
	
	@Override
	protected void updateGUI(float dt) {
		super.updateGUI(dt);
		info.update(dt);
	}
}
