package game.gui;

import java.util.HashMap;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

import engine.SimulationController;
import engine.defines.EngineValues;
import engine.gui.HeroInfo;
import game.behavior.consumable.Consumable;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.constants.Constants.DropType;
import game.constants.Textures;
import game.entity.SushiHero;
import game.factory.WeaponFactory;

public class RightSushiHeroInfo extends Table implements HeroInfo{

	public SushiHero hero;
	public SimulationController sim;
	private HashMap<String,LabelledImage> weapons = new HashMap<String,LabelledImage>();
	public float tileSize = 32;
	
	public RightSushiHeroInfo(SushiHero h,SimulationController sim){
		this.sim = sim;
		this.hero = h;
		initRightGUI();
	}

	private void initRightGUI() {
		Skin skin = sim.getSimulationRenderer().getSkin();
		Drawable bg = sim.getAssets().getSkin().getDrawable(Textures.BG_T);
		Drawable select = sim.getAssets().getSkin().getDrawable(Textures.BG_S_T);
		for (DropType w : Constants.consumables) {
			final Weapon we = WeaponFactory.createConso(w);
			LabelledImage img = new LabelledImage(sim.getAssets().getSkin().getDrawable(we.getTexture()), new Label("0",skin, EngineValues.labelStyle),tileSize,tileSize*2);
			SushiButton wb = new SushiButton(bg,img,select,tileSize,tileSize,new Runnable() {
				public void run() {
					hero.useConso(we.getName());
				}
			});
			weapons.put(we.getName(), img);
			add(wb).width(tileSize*2).height(tileSize*2);
		}
	}
	
	public float test = 0;
	@Override
	public void update(float dt) {
		for (Consumable w : hero.inventory.values()) {
			LabelledImage img = weapons.get(w.getName());
			img.label.setText("x"+w.getNumber());
		}
	}
	
} 

