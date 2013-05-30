package game.gui;

import engine.InputController.InputType;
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
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ObjectMap;

public class PlayerControlInfo extends Table{
	InputData data;

	ControlGUI controler;
	SimulationController sim;
	Table binds;
	Table buttons;
	private Table options;
	private Table body;
	Label hint;
	ObjectMap<Action,Label> bindsText = new ObjectMap<Action,Label>();
	TextButton readyButton;
	TextButton reset;
	boolean ready = false;
	boolean rebind = false;
	boolean dualRot = false;
	private boolean mouseRot;
	public boolean numpadUsed = false; 
	Action focus = null;
	Label typeLabel;
	int maxline = 10;
	TextButton def,mouse,dual;

	private TextButtonStyle style;

	private TextButtonStyle check;

	private LabelStyle labelstyle;


	public void bind(int key){
		if(key < 0)
			return;
		if(rebind){
			if(data.bindKey(focus,key)){
				int id = focus.ordinal();
				id++;
				while(id < data.actions.size ){
					focus = data.actions.get(id);
					if(isNecessary(focus))
						break;
					id++;
				}
				if(id >= data.actions.size)
					focus = null;
				else
					focus = data.actions.get(id);
			}
		}
		if(focus == null)
			rebind = false;
	}

	public boolean isNecessary(Action a){
		if(!dualRot && ( a == Action.rotDown  || a == Action.rotUp || a == Action.rotLeft || a == Action.rotRight)){
			return false;
		}
		return true;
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
			options.setVisible(false);
			buttons.setVisible(false);
			ready = true;
		}else{
			ready = false;
			options.setVisible(true);
			setBackground((Drawable)null);
			binds.setVisible(true);
			buttons.setVisible(true);
			if(data.type != InputType.Keyboard){
				def.remove();
				dual.remove();
				mouse.setChecked(true);
			}
			if(data.type == InputType.NumpadMouse){
				hint.setText("Fire : Mouse1  Secondary : Mouse2");
			}
			setBinds();
		}
	}

	private void updateInputs() {
		if(numpadUsed){
			mouse.remove();
			if(!dual.isChecked() && def.isChecked())
				def.isChecked();
		}
		typeLabel.setText(data.type.name());
		for (Action a : data.actions) {
			if(data.binds.containsKey(a)){
				if(isNecessary(a)){
					Label l = bindsText.get(a);
					l.setVisible(true);
					if(a == focus){
						l.setColor(Color.RED);
					}else
						l.setColor(Color.WHITE);
					String text = getActionText(a);
					l.setText(text + " : " + KeyNames.getName(data.type,data.binds.get(a)));
					l.setFontScale(0.5f);
				}else{
					Label l = bindsText.get(a);
					l.setVisible(false);

				}
			}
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
		case Up:
			return "Up";
		case rotDown:
			return "Look down";
		case rotLeft:
			return "Look left";
		case rotRight:
			return "Look right";
		case rotUp:
			return "Look up";
		default:
			break;
		}
		return "";
	}

	public void createPlayerGUI(){
		TextureRegionDrawable up = null,down = null;
		try {
			up = new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture("valid"));

			down = new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture("button"));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		BitmapFont fnt = sim.mSimulationRenderer.mAssets.getFont(Constants.font);
		labelstyle = new LabelStyle(fnt,Color.WHITE);
		hint = new Label("",labelstyle);
		hint.setFontScale(0.5f);
		check = new TextButtonStyle(up,down,down);
		check.over = down;
		style = new TextButtonStyle(up,down,up);
		style.font = sim.mSimulationRenderer.mAssets.getFont(Constants.font);
		check.font = style.font;
		typeLabel = new Label("",labelstyle);
		typeLabel.setFontScale(0.5f);

		body = new Table();
		body.add(typeLabel);
		body.row();
		body.add(createBindView()).width(Constants.screenw/2);
		body.row();
	
		body.add(createOptions()).width(Constants.screenw/2);
		add(body);
		try {
			add(createButtons());
			setBackground(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(Textures.valid)));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		if(data == null){
			binds.setVisible(false);
			buttons.setVisible(false);
			options.setVisible(false);
		}
	}

	private Actor createOptions() {
		options = new Table();
		ButtonGroup g = new ButtonGroup();
		g.setMaxCheckCount(1);
		mouse = new TextButton("Mouse",check);
		mouse.getLabel().setFontScale(0.6f);
		dual = new TextButton("Dual \nkeyset",check);
		dual.getLabel().setFontScale(0.6f);
		def = new TextButton("Lock \non fire", check);
		def.getLabel().setFontScale(0.6f);
		Label l = new Label("Rotate charater \nusing :",labelstyle);
		l.setFontScale(0.5f);
		g.add(def);
		g.add(dual);
		g.add(mouse);
		options.add(l);
		options.add(def).width(90);
		options.add(dual).width(90);
		options.add(mouse).width(90);
		return options;
	}

	public void toggleReady(){
		ready = !ready;
	}

	private Actor createButtons() throws FileNotFoundException {
		buttons = new Table();

		readyButton = new TextButton("ready",check);
		readyButton.addListener(new ChangeListener(){
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				toggleReady();
			}
		});
		readyButton.setChecked(ready);

		buttons.add(readyButton).width(Constants.screenw/8);
		buttons.row();
		reset = new TextButton("rebind",style);

		buttons.add(reset).width(Constants.screenw/8);
		return buttons;
	}
	
	public void setBinds(){
		int i = 0;
		for(Action a : data.actions){
			if(i%2 == 0)
				binds.row();
			Label l = new Label(""+i, labelstyle);
			bindsText.put(a,l);
			l.setVisible(false);
			binds.add(l).width(Constants.screenw/5);
			i++;
		}
		binds.row();
		binds.add(hint).colspan(2);
	}
	
	private Actor createBindView() {
		binds = new Table();
		try {
			binds.setBackground(new TextureRegionDrawable(sim.mSimulationRenderer.mAssets.getTexture(Textures.valid)));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return binds;
	}

	public void updateGUI(float dt){

		dualRot = dual.isChecked();
		mouseRot = mouse.isChecked();
		if(data != null){
		data.lockRot = def.isChecked();
		data.mouseRot = mouseRot;
		}
		
		if(reset.isPressed() && !reset.isChecked()){
			ready = false;
			rebind = true;
			data.clearBinds();
			readyButton.setChecked(false);
			focus = data.actions.get(0);
		}
		if(rebind){
			readyButton.setVisible(false);
			reset.setChecked(true);
		}else{
			readyButton.setVisible(true);
			reset.setChecked(false);
		}

		if(data != null)
			updateInputs();
		else{
			typeLabel.setText(Constants.anyKeyText);
		}
	}

}
