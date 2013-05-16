package game.gui;

import java.io.FileNotFoundException;

import engine.SimulationController;
import game.Constants;
import game.entity.Hero;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

public class HeroInfo extends Table{
	public Hero h;
	public Label life;
	public Actor primary;
	public Actor secondary;
	private Label ammo;
	private Label loaders;
	SimulationController sim;
	private Image ammoImg;
	private Image weapon;
	private Image loader;
	private Image secWeapon;
	Skin skin;

	public HeroInfo(Hero h,SimulationController sim){
		this.sim = sim;
		this.h = h;
		setFillParent(true);
		skin = new Skin();
		skin.add("default", sim.mSimulationRenderer.mAssets.getFont("data/font/default.fnt"));
		LabelStyle s = new LabelStyle();
		s.font = skin.getFont("default");
		skin.add("default", s);
		life = new Label(h.dammageable.getPV() + " / " + h.dammageable.getmPVMax(),skin);
		add(life);
		row();
		primary = createPrimary(); 
		add(primary);
		row();
		secondary =  createSecondary();
		add(secondary);
		row();	
	}

	private Actor createSecondary() {
		Table t = new Table();
		t.align(Align.left);
		t.setFillParent(true);
		try {
			secWeapon = new Image((sim.mSimulationRenderer.mAssets.getTexture("default")));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		secWeapon.setScaling(Scaling.stretch);
		t.add(secWeapon).width(Constants.screenw/20).height(Constants.screenw/20);
		return t;
	}

	private Actor createPrimary() {
		Table t = new Table();
		try {
			weapon = new Image((sim.mSimulationRenderer.mAssets.getTexture("default")));
			ammo = new Label(" ", new LabelStyle(skin.getFont("default"), Color.WHITE));
			ammoImg = new Image((sim.mSimulationRenderer.mAssets.getTexture("default")));
			loaders = new Label(" ", new LabelStyle(skin.getFont("default"), Color.WHITE));
			loader = new Image(sim.mSimulationRenderer.mAssets.getTexture("default"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		weapon.setScaling(Scaling.stretch);
		loader.setScaling(Scaling.stretch);
		ammoImg.setScaling(Scaling.stretch);
		t.add(weapon).width(Constants.screenw/20).height(Constants.screenw/20);
		t.row();
		t.add(ammo);
		t.add(ammoImg).width(Constants.screenw/20).height(Constants.screenw/20);
		t.row();
		t.add(loaders);
		t.add(loader).width(Constants.screenw/20).height(Constants.screenw/20);
		t.align(Align.left);
		return t;
	}

	private void  refreshPrimary(){
		try {
			weapon.setDrawable(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(h.primary.getWeaponTexture())));
			ammoImg.setDrawable(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(h.primary.getAmmoTexture())));
			loader.setDrawable(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(h.primary.getLoaderTexture())));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	private void  refreshSecondary(){
		try {
			secWeapon.setDrawable(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(h.secondary.getWeaponTexture())));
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

	public void update(){
		life.setText(h.dammageable.getPV() + " / " + h.dammageable.getmPVMax());
		refreshWeapons();
		if(h.primary != null){
			ammo.setText(""+h.primary.getAmmo().getAmmo());
			loaders.setText(""+h.primary.getAmmo().getLoaders());
			primary.setVisible(true);
		}else{
			primary.setVisible(false);
		}
		if(h.secondary == null)
			secondary.setVisible(false);
		else{
			secondary.setVisible(true);
		}
	}
}
