package game.gui;

import engine.defines.EngineValues;
import engine.gui.HeroesGUI;
import game.entity.SushiHero;

public class SushiHeroesGUI extends HeroesGUI {

	private LeftSushiHeroInfo Linfo;
	private RightSushiHeroInfo Rinfo;

	@Override
	protected void initGUI() {
		Linfo = new LeftSushiHeroInfo((SushiHero) mSimController.getPlayers().get(0), mSimController);
		Rinfo = new RightSushiHeroInfo((SushiHero) mSimController.getPlayers().get(0), mSimController);
		layout.add(Linfo);
		layout.add(Rinfo).padLeft(64).padBottom(64);
		layout.setPosition(0, EngineValues.screenh/2-64);

	}
	
	@Override
	protected void updateGUI(float dt) {
		super.updateGUI(dt);
		Linfo.update(dt);
		Rinfo.update(dt);
	}
}
