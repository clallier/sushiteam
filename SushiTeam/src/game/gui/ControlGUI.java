package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import engine.Entity;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.input.AllKeyListener;
import engine.input.KeyInputProcessor.Action;
import game.Constants;
import game.SimulationControllerSushiTeam;


public class ControlGUI extends LayoutBehavior{
	int nbPlayer = 0;
	int currentSlot = 0;
	AllKeyListener in;
	Float time = 400f;
	Array<Float> timer = new Array<Float>();
	Array<InputData> inputs = new Array<ControlGUI.InputData>();
	boolean slots[];
	boolean taken[];
	Label version ; 
	String v = Constants.version;

	Array<PlayerControlInfo> infos = new Array<PlayerControlInfo>();
	private Label anykeytext;
	private Button hard;
	private Button easy;
	public static class InputData{
		public ObjectMap<Action, Integer> binds;
		public Array<Action> actions = new Array<Action>();
		public InputType type;
		public int playerId;

		public InputData(int id,InputType t,ObjectMap<Action, Integer> bind) {
			this.binds = bind;
			for (Action a  : bind.keys()) {
				actions.add(a);
			}
			this.type = t;
			this.playerId = id;
		}

		public InputData(int id,InputType t) {
			this.binds = getBind(t);
			for (Action a  : binds.keys()) {
				actions.add(a);
			}
			this.type = t;
			this.playerId = id;
		}

		public void clearBinds(){
			for (Action a : binds.keys()) {
				binds.put(a, -1);
			}
		}

		public boolean bindKey(Action a,Integer k){
			if(!binds.containsValue(k, false)){
				binds.put(a, k);
				return true;
			}
			return false;
		}

		public Action getAction(int focus) {
			if(actions.size <= focus)
				return null;
			return actions.get(focus);
		}
	}

	public ControlGUI(){
		taken = new boolean[InputType.values().length];
		slots = new boolean[4];
		for(int i = 0; i < slots.length;i++){
			slots[i] = false;
		}
		for(int i = 0; i < taken.length;i++){
			taken[i] = false;
		}
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		in = mSimController.getInputs().getGlobal();
		for (InputType t : InputType.values()) {
			timer.insert(t.ordinal(), time);
		}
	}

	@Override
	public void initGUI() {
		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		anykeytext = new Label("Press anykey Numpad/Keyboard/Gamepad",s);
		version = new Label("v"+v,s);
		try {
			TextureRegionDrawable up = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture("valid"));
			TextureRegionDrawable down = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture("button"));
			TextButtonStyle check = new TextButtonStyle(up,down,down);
			check.font = fnt;
			hard = new TextButton("Hard",check);
			hard.setChecked(true);
			easy = new TextButton("Easy",check);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		layout.add(version);
		layout.row();
		Table difficulty = new Table();
		difficulty.add(easy).width(64).pad(5);
		difficulty.add(hard).width(64);
		layout.add(difficulty).colspan(2);
		layout.row();
		layout.add(anykeytext).colspan(2);
		layout.row();
		for(int i = 0;i < slots.length;i++){
			PlayerControlInfo info = new PlayerControlInfo(null,this, mSimController);
			infos.add(info);
			Label l = new Label(""+i,s);
			layout.add();
			
			layout.add(info).width(Constants.screenw/2).height(Constants.screenh/5);
			layout.row();
		}
		layout.setPosition(Constants.screenw/2, Constants.screenh/2);
	}

	@Override
	protected void updateGUI(float dt) {
		if(easy.isPressed()){
			hard.setChecked(false);
			Constants.hard = false;
		}
		if(hard.isPressed()){
			easy.setChecked(false);
			Constants.hard = true;
		}
		
		checkNewPlayer(dt);
		startCheck();
		setBind();
		for (PlayerControlInfo inf : infos) {
			inf.updateGUI(dt);
		}
	}

	private void setBind() {
		for (PlayerControlInfo inf : infos) {
			if(inf.isRebind()){
				int k = in.getFirstKeyDown(inf.getData().type);
				inf.bind(k);
			}
		}
	}

	private void startCheck() {
		if(nbPlayer == 0)
			return;

		for (PlayerControlInfo info : infos) {
			if(!info.isReady()){
				return;
			}
		}
		System.out.println("launching game");
		SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
		s.removeEntity(mEntity.getId());
		s.createGameScreen(infos);
	}

	public void resetInput(InputData data){
		data.clearBinds();
	}

	private void checkNewPlayer(float dt) {
		for (InputType t : InputType.values()) {
			if(!taken[t.ordinal()] && in.anyKeyDown(t)){
				Float time = timer.get(t.ordinal());
				time -= dt;
				timer.removeIndex(t.ordinal());
				timer.insert(t.ordinal(), time);
			}else{
				timer.removeIndex(t.ordinal());
				timer.insert(t.ordinal(), time);
			}
		}
		for (InputType t : InputType.values()) {
			Float time = timer.get(t.ordinal());
			if(time <= 0){
				newPlayer(t);
			}
		}
	}

	private void newPlayer(InputType t) {
		if(nbPlayer < slots.length){
			currentSlot = getCurrentSlot();
			System.out.println("new player at slot " + currentSlot + " using " + t);
			taken[t.ordinal()] = true;
			slots[currentSlot] = true;
			inputs.insert(currentSlot,new InputData(currentSlot,t,getBind(t)));
			infos.get(currentSlot).setData(inputs.get(currentSlot));
			nbPlayer++;
		}
	}

	public static ObjectMap<Action, Integer> getBind(InputType t) {
		ObjectMap<Action, Integer> binds = null;
		binds = getBindPref(t);
		if(binds == null){
			binds = new ObjectMap<Action, Integer>();
			switch(t){
			case J1:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				binds.put(Action.Unlock,3);

				break;
			case J2:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				binds.put(Action.Unlock,3);

				break;
			case J3:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				binds.put(Action.Unlock,3);

				break;
			case J4:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				binds.put(Action.Unlock,3);

				break;
			case Keyboard:
				binds.put(Action.Up,Keys.UP);
				binds.put(Action.Down,Keys.DOWN);
				binds.put(Action.Left,Keys.LEFT);
				binds.put(Action.Right,Keys.RIGHT);
				binds.put(Action.A,Keys.Q);
				binds.put(Action.B,Keys.E);
				binds.put(Action.Interact,Keys.SPACE);
				binds.put(Action.Unlock,Keys.SPACE);


				break;
			case Numpad:
				binds.put(Action.Up,Keys.NUM_8);
				binds.put(Action.Down,Keys.NUM_5);
				binds.put(Action.Left,Keys.NUM_4);
				binds.put(Action.Right,Keys.NUM_6);
				binds.put(Action.A,Keys.NUM_7);
				binds.put(Action.B,Keys.NUM_9);
				binds.put(Action.Interact,Keys.NUM_0);
				binds.put(Action.Unlock,Keys.NUM_1);


				break;
			default:
				break;
			}
		}	
		return binds;
	}

	private static ObjectMap<Action, Integer> getBindPref(InputType t) {
		return null; //TODO Save user pref
	}

	private int getCurrentSlot() {
		for(int i = 0;i < slots.length;i++){
			if(!slots[i])
				return i;
		}
		return -1;
	}
}
