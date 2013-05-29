package game.gui;

import engine.KeyNames;
import engine.SimulationController;
import engine.input.KeyInputProcessor.Action;
import game.Constants;
import game.Textures;
import game.gui.ControlGUI.InputData;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;

public class PlayerControlInfo extends Table{
	InputData data;

	ControlGUI controler;
	SimulationController sim;
	Table binds;
	Table buttons;
	Array<Label> bindsText = new Array<Label>();
	TextButton readyButton;
	TextButton reset;
	boolean ready = true;
	boolean rebind = false;
	int focus = -1;

	private Label typeLabel;

	public void bind(int key){
		if(key < 0)
			return;
		if(rebind){
			if(data.bindKey(data.getAction(focus),key))
				focus++;
		}

		if(focus >= data.actions.size)
			rebind = false;
	}

	public InputData getData() {
		return data;
	}

	public boolean isReady() {
		return ready;
	}

	public boolean isRebind() {
		return rebind;
	}

	public PlayerControlInfo(InputData d,ControlGUI controler,SimulationController sim){
		this.data = d;
		this.sim = sim;
		this.controler = controler;
		createPlayerGUI();
	}

	public void setData(InputData d){
		this.data = d;
		if(data == null){
			try {
				setBackground(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(Textures.valid)));
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			binds.setVisible(false);
			buttons.setVisible(false);
			ready = true;
		}else{
			ready = false;
			setBackground((Drawable)null);
			binds.setVisible(true);
			buttons.setVisible(true);
		}
	}

	private void updateInputs() {
		int i = 0;
		typeLabel.setText(data.type.name());
		for (Action a : data.actions) {

			if(data.binds.containsKey(a)){
				Label l = bindsText.get(i);
				if(i == focus){
					l.setColor(Color.RED);
				}else
					l.setColor(Color.WHITE);
				String text = getActionText(a);
				l.setText(text + " : " + KeyNames.getName(data.type,data.binds.get(a)));
				l.setFontScale(0.5f);
				i++;
			}
		}
		for(;i < bindsText.size;i++){
			bindsText.get(i).setVisible(false);
		}
	}

	private String getActionText(Action a) {
		switch (a){
		case Down:
			return "Down";
		case Fire:
			return "Primary Fire";
		case Fire2:
			return "Secondary fire";
		case Left:
			return "Left";
		case Right:
			return "Right";
		case Unlock:
			return "Unlock rotation";
		case Up:
			return "Up";
		default:
			break;
		}
		return "";
	}

	public void createPlayerGUI(){
		BitmapFont fnt = sim.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		typeLabel = new Label("",s);
		typeLabel.setFontScale(0.5f);
		add(typeLabel);
		row();
		add(createBindView()).width(Constants.screenw/2);
		try {
			add(createButtons());
			setBackground(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(Textures.valid)));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		binds.setVisible(false);
		buttons.setVisible(false);

	}

	public void toggleReady(){
		ready = !ready;
	}

	private Actor createButtons() throws FileNotFoundException {
		buttons = new Table();
		TextureRegionDrawable up = new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture("valid"));
		TextureRegionDrawable down = new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture("button"));
		TextButtonStyle check = new TextButtonStyle(up,down,down);
		check.over = down;
		TextButtonStyle s = new TextButtonStyle(up,down,up);
		s.font = sim.mSimulationRenderer.mAssets.getFont(Constants.font);
		check.font = s.font;
		readyButton = new TextButton("ready",check);
		readyButton.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				toggleReady();
			}
		});
		buttons.add(readyButton).width(Constants.screenw/8);
		buttons.row();
		reset = new TextButton("rebind",s);
		reset.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				if(!ready){
					controler.resetInput(data);
					rebind = true;
					focus = 0;
				}
			}
		});
		buttons.add(reset).width(Constants.screenw/8);
		return buttons;
	}

	private Actor createBindView() {
		binds = new Table();
		try {
			binds.setBackground(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(Textures.valid)));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		BitmapFont fnt = sim.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);

		for(int i = 0;i < 8;i++){
			if(i%2 == 0)
				binds.row();
			Label l = new Label(""+i, s);
			bindsText.add(l);
			binds.add(l).width(Constants.screenw/5);
		}

		return binds;
	}

	public void updateGUI(float dt){
		if(data != null)
			updateInputs();
		else{
			typeLabel.setText(Constants.anyKeyText);
		}
	}

}
