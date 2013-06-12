package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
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
			if(i%2 == 1)
				t = table2;
			t.add(info).width(Constants.screenw/10).pad(20);
			t.row();
			infos.add(info);
			i++;
		}
		layout.add(table1).width(Constants.menuH).top();
		layout.row();
		layout.add(table2).width(Constants.menuH).bottom();
		try {
			layout.setBackground(mSimController.getSimulationRenderer().mAssets.getTexture(Textures.valid));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		layout.setSize(Constants.menuH, Constants.screenh);
		layout.setBackground(new NinePatchDrawable(mSimController.getAssets().getNinePatch(Textures.heroBg)));
		layout.setColor(Color.BLACK);
		layout.setPosition(-(Constants.screenw/2), -Constants.screenh/2);
	}

	@Override
	protected void updateGUI(float dt) {
		for (HeroInfo i : infos) {
			i.update(dt);
		}
		
	}

}
