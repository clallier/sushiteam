package game.gui;

import engine.SimulationController;
import engine.defines.EngineValues;
import engine.gui.HeroInfo;
import game.Textures;
import game.behavior.weapon.Weapon;
import game.entity.SushiHero;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

public class SushiHeroInfo extends Table implements HeroInfo{

	public SushiHero h;
	public Image life;
	public Label lifeCnt;

	public Actor primary;
	public Actor secondary;
	private Label ammo;
	private Label loaders;
	private SimulationController sim;
	private Image ammoImg;
	private Image weapon;
	private Image portrait;
	private Image loader;
	private Image secWeapon;
	private Skin skin;
	private Label secLabel;
	private Label killCount;

	public SushiHeroInfo(SushiHero h,SimulationController sim){
		this.sim = sim;
		this.h = h;
		portrait = new Image(h.getPortrait());
		skin = new Skin();
		skin.add("default", sim.getSimulationRenderer().mAssets.getFont(EngineValues.font));
		LabelStyle s = new LabelStyle();
		
		s.font = skin.getFont("default");
		skin.add("default", s);
		Table lifeT = new Table();
		life = new Image(getLifeIcon());
		lifeCnt = new Label("",skin);
		lifeCnt.setFontScale(0.5f);
		killCount = new Label("",skin);
		killCount.setFontScale(0.5f);
		lifeT.add(portrait).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);
		lifeT.add(life).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);
		lifeT.row();
		lifeT.add(lifeCnt).left();
		lifeT.add(killCount).left();
		
		add(lifeT);
		row();
		primary = createPrimary(); 
		add(primary).colspan(1);
		setBackground(new NinePatchDrawable(sim.getAssets().getNinePatch(Textures.heroBg)));
		setColor(Color.BLACK);


	}

	private Drawable getLifeIcon() {
		String texture = Textures.GUILife100;
		float r = h.dammageable.getPV()/h.dammageable.getmPVMax();

		if(r<=0.75 && r>0.50)
			texture = Textures.GUILife75;
		else if(r<=0.50 && r>0.25)
			texture = Textures.GUILife50;
		else if(r<=0.25 && r>.05)
			texture = Textures.GUILife25;
		else if(r<0.05)
			texture = Textures.GUILife5;

		try {
			return new TextureRegionDrawable(sim.getSimulationRenderer().mAssets.getTexture(texture));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return null;
	}

	private Actor createSecondary() {
		Table t = new Table();
		t.setTransform(true);
		try {
			secWeapon = new Image((sim.getSimulationRenderer().mAssets.getTexture("default")));
			secLabel = new Label("secondary",new LabelStyle(skin.getFont("default"), Color.WHITE));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		t.add(secWeapon).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);
		//t.add(secLabel);
		return t;
	}

	private Actor createPrimary() {
		Table t = new Table();
		t.align(Align.left);
		try {
			weapon = new Image((sim.getSimulationRenderer().mAssets.getTexture("default")));
			ammo = new Label(" ", new LabelStyle(skin.getFont("default"), Color.WHITE));
			ammoImg = new Image((sim.getSimulationRenderer().mAssets.getTexture("default")));
			loaders = new Label(" ", new LabelStyle(skin.getFont("default"), Color.WHITE));
			loader = new Image(sim.getSimulationRenderer().mAssets.getTexture("default"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		weapon.setScaling(Scaling.stretch);
		loader.setScaling(Scaling.stretch);
		ammoImg.setScaling(Scaling.stretch);
		t.add(weapon).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize).pad(5);
		secondary =  createSecondary();
		t.add(secondary).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);	

		t.row();

		t.add(ammo);
		t.add(ammoImg).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);

//		t.row();
//		t.add(loaders);
//		t.add(loader).width(EngineValues.GUIIconSize).height(EngineValues.GUIIconSize);
		t.row();
		return t;
	}

	private void  refreshPrimary(){
		try {
			weapon.setDrawable(new TextureRegionDrawable(sim.getSimulationRenderer().mAssets.getTexture(h.primary.getWeaponTexture())));
			ammoImg.setDrawable(new TextureRegionDrawable(sim.getSimulationRenderer().mAssets.getTexture(h.primary.getAmmoTexture())));
			loader.setDrawable(new TextureRegionDrawable(sim.getSimulationRenderer().mAssets.getTexture(h.primary.getLoaderTexture())));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	private void  refreshSecondary(){
		try {
			secWeapon.setDrawable(new TextureRegionDrawable(sim.getSimulationRenderer().mAssets.getTexture(h.secondary.getWeaponTexture())));
			secLabel.setText(h.getSecondary().getName());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	void refreshWeapons(){
		if(h.primary != null)
			refreshPrimary();
		if(h.secondary != null)
			refreshSecondary();
	}
	int blinkt = 500;
	int time = blinkt;
	private boolean newPrim;
	private boolean lowLife;
	private boolean reload;
	private boolean overload;
	public void update(float dt){
		time -= dt;
		life.setDrawable(getLifeIcon());
		killCount.setText(h.nbKill + "KS ");
		lifeCnt.setText(""+(int)(h.dammageable.getPV())+"hp");
		refreshWeapons();
		if(h.primary != null){
			if(h.getPrimary().usesAmmo()){
				ammo.setText(""+h.primary.getAmmo().getAmmo());
			}else{
				ammo.setText("--");
			}
			loaders.setText(""+h.primary.getAmmo().getLoaders());

			showPrimary(true);
		}else{
			showPrimary(false);
		}
		if(h.secondary == null)
			showSecondary(false);
		else{
			showSecondary(true);
		}
		if(h.getPrimary()!= null){
			Weapon p = h.getPrimary();
			reload = p.getAmmo().getAmmoRatio() < 0.2f;
			overload = p.special;	
		}else{
			reload = false;
			overload = false;
		}

		lowLife = h.dammageable.getRatio() < 0.5f;

		blink(dt);
	}

	private void blink(float dt) {
//		if(newSec){
//			if(time < 250){
//				secWeapon.setColor(Color.CYAN);
//			}else{
//				secWeapon.setColor(Color.WHITE);
//			}
//		}else{
//			secWeapon.setColor(Color.WHITE);
//		}
		if(newPrim){
			if(time < 250){
				weapon.setColor(Color.RED);
			}else{
				weapon.setColor(Color.WHITE);
			}
		}else{
			weapon.setColor(Color.WHITE);
		}
		if(lowLife){
			if(time < 250){
				lifeCnt.setColor(Color.RED);
				life.setColor(Color.RED);
				portrait.setColor(Color.RED);
			}else{
				lifeCnt.setColor(Color.WHITE);
				life.setColor(Color.WHITE);
				portrait.setColor(Color.WHITE);
			}
		}else{
			lifeCnt.setColor(Color.WHITE);
			life.setColor(Color.WHITE);
			portrait.setColor(Color.WHITE);
		}

		if(reload){
			if(time < 250){
				ammo.setColor(Color.RED);
			}else{
				ammo.setColor(Color.WHITE);
			}
		}else{
			ammo.setColor(Color.WHITE);
		}

		if(overload){
			if(time < 250){
				ammo.setColor(Color.GREEN);
			}else{
				ammo.setColor(Color.WHITE);
			}
		}else{
			ammo.setColor(Color.WHITE);
		}

		time -= dt;
		if(time < 0)
			time = blinkt;
	}

	private void showSecondary(boolean b) {
		secondary.setVisible(b);
	}

	private void showPrimary(boolean b) {
		weapon.setVisible(b);
		ammo.setVisible(b);
		ammoImg.setVisible(b);
		loaders.setVisible(b);
		loader.setVisible(b);
	}
} 

