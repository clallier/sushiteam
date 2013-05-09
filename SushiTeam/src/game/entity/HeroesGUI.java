package game.entity;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import game.gui.HeroInfo;

public class HeroesGUI extends Entity{
	Array<HeroInfo> infos = new Array<HeroInfo>();
	
	@Override
	protected void initFixture() {
		mSimController.toggleEntity(getId(), false);
	}

	@Override
	public void initGUI() {
		super.initGUI();
		for (Entity e : mSimController.getPlayers()) {
			Hero h = (Hero)e;
			HeroInfo i = new HeroInfo(h,mSimController);
			layout.add(i).pad(10);
			layout.row();
			infos.add(i);
		}
		layout.setPosition(100, 700);
	}

	@Override
	protected void updateGUI(float dt) {
		super.updateGUI(dt);
		for (HeroInfo i : infos) {
			i.update();
		}
		
	}

}
