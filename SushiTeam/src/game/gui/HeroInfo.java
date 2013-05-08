package game.gui;

import game.entity.Hero;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

public class HeroInfo extends Table{
	public Hero h;
	public Label life;
	public Label primary;
	public Label secondary;
	
	public HeroInfo(Hero h){
		this.h = h;
		Skin skin = new Skin();
		skin.add("default", new BitmapFont());
		LabelStyle s = new LabelStyle();
		s.font = skin.getFont("default");
		skin.add("default", s);
		life = new Label(h.dammageable.getPV() + " / " + h.dammageable.getmPVMax(),skin);
		add(life);
		row();
		primary = new Label(" ",skin);
		add(primary);
		row();
		secondary = new Label(" ",skin);
		add(secondary);
		row();
	}
	
	public void update(){
		life.setText(h.dammageable.getPV() + " / " + h.dammageable.getmPVMax());

		if(h.primary != null)
			primary.setText(h.primary.toString());
		else
			primary.setText(" ");
		if(h.secondary != null)
			secondary.setText(h.secondary.toString());
		else
			secondary.setText(" ");
	}
}
