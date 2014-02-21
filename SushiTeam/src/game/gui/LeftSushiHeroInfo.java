package game.gui;

import java.util.Collection;
import java.util.HashMap;

import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

import engine.SimulationController;
import engine.defines.EngineValues;
import engine.gui.HeroInfo;
import game.behavior.stim.SpecialModeStim;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.constants.Constants.DropType;
import game.constants.Textures;
import game.entity.SushiHero;
import game.factory.WeaponFactory;

public class LeftSushiHeroInfo extends Table implements HeroInfo{

	public SushiHero hero;
	public SimulationController sim;
	private Image life;
	private Table weaponTable;
	private LabelledImage currentWeapon;
	private EnergyBar bar;
	private HashMap<String,SushiButton> weapons = new HashMap<String,SushiButton>();
	public float tileSize = 32;
	
	public LeftSushiHeroInfo(SushiHero h,SimulationController sim){
		this.sim = sim;
		this.hero = h;
		initLeftGUI();
	}


	private void initLeftGUI() {
		Skin skin = sim.getSimulationRenderer().getSkin();
		Drawable bg = sim.getAssets().getSkin().getDrawable(Textures.BG_TL);
		Drawable bgL = sim.getAssets().getSkin().getDrawable(Textures.BG_L);
		Drawable bgBar = sim.getAssets().getSkin().getDrawable(Textures.BG_TBAR);
		Drawable bgSmall = sim.getAssets().getSkin().getDrawable(Textures.BG_T_SMALL);

		Drawable select = sim.getAssets().getSkin().getDrawable(Textures.BG_S_T);
		Drawable energy = sim.getAssets().getSkin().getDrawable(Textures.SUPER);
		Drawable full = sim.getAssets().getSkin().getDrawable(Textures.bullet);
		life = new Image(sim.getAssets().getSkin().getDrawable(Textures.GUILife100));
		currentWeapon = new LabelledImage(sim.getAssets().getSkin().getDrawable(Textures.gun),new Label("0",skin, EngineValues.labelStyle),tileSize,tileSize*2);
		BGActor lifeBG = new BGActor(bg, life,tileSize,tileSize);
		BGActor currentWeaponBG = new BGActor(bgL, currentWeapon,2*tileSize,2*tileSize);

		weaponTable = new Table();
		int size = Constants.weapons.size;
		bar = new EnergyBar(bgBar,tileSize*size*0.96f,tileSize*0.6f,energy,full, new Runnable() {
			public void run() {
				if(hero.getSuperCharge() >= 1) {
					hero.createBehavior(new SpecialModeStim());
					hero.resetSuperCharge();
				}
			}
		});
		for (DropType w : Constants.weapons) {
			final Weapon we = WeaponFactory.createWeapon(w);
			LabelledImage img = new LabelledImage(sim.getAssets().getSkin().getDrawable(we.getTexture()), new Label("0",skin, EngineValues.labelStyle),tileSize/2	,tileSize);
			SushiButton wb = new SushiButton(bgSmall,img,select,tileSize,tileSize,new Runnable() {
				public void run() {
					hero.switchWeapon(we.getName());
				}
			});
			weapons.put(we.getName(), wb);
			weaponTable.add(wb).width(tileSize).height(tileSize);
		}
		add(lifeBG).height(2*tileSize).width(2*tileSize);
		Table t = new Table();
		t.add(bar).width(tileSize*size).height(tileSize);
		t.row();
		t.add(weaponTable);
		add(t);
		row();
		add(currentWeaponBG).height(2*tileSize).width(2*tileSize);		
	}

	public float test = 0;
	@Override
	public void update(float dt) {
		Collection<Weapon> weaponList = hero.getWeapons();
		float superCharge = hero.getSuperCharge();
		bar.setLoad(superCharge);
 		Weapon w = hero.getCurrentWeapon();
		updateWeapons(weaponList,w);
		updateLife();
	}
	
	private void updateLife() {
		life.setDrawable(getLifeIcon());
	}

	private void updateWeapons(Collection<Weapon> weaponList, Weapon current) {
		for (SushiButton weapon : weapons.values()) {
			weapon.setVisible(false);
			weapon.setSelected(false);
		}
		
		for (Weapon weapon : weaponList) {
			SushiButton b = weapons.get(weapon.getName());
			b.setVisible(true);
			LabelledImage img = (LabelledImage) b.fg;
			if(weapon.usesAmmo()){
				if(weapon.getAmmo().isEmpty()){
					b.setSelected(false);
					b.setTouchable(Touchable.disabled);
				}else{
					b.setTouchable(Touchable.enabled);
				}
				img.label.setText(""+weapon.getAmmo().getAmmo());
			}
			else
				img.label.setText("--");
		}
		
		SushiButton b = weapons.get(current.getName());
		if(b != null)
			b.setSelected(true);
		LabelledImage img = currentWeapon;
		img.image.setDrawable(sim.getAssets().getSkin().getDrawable(current.getTexture()));
		if(current.usesAmmo())
			img.label.setText(""+current.getAmmo().getAmmo());
		else
			img.label.setText("--");
	}

	private Drawable getLifeIcon() {
		String texture = Textures.GUILife100;
		float r = hero.dammageable.getPV()/hero.dammageable.getmPVMax();

		if(r<=0.75 && r>0.50)
			texture = Textures.GUILife75;
		else if(r<=0.50 && r>0.25)
			texture = Textures.GUILife50;
		else if(r<=0.25 && r>.05)
			texture = Textures.GUILife25;
		else if(r<0.05)
			texture = Textures.GUILife5;

		Skin skin = sim.getSimulationRenderer().getSkin();
		return skin.getDrawable(texture);
	}
} 

