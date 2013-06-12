package game.gui;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import engine.InputController.InputType;
import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
import engine.defines.EngineValues.lang;
import engine.entity.Entity;
import engine.input.AllKeyListener;
import engine.input.KeyInputProcessor.Action;
import engine.message.PlaySound;
import game.Constants;
import game.SimulationControllerSushiTeam;
import game.Sounds;


public class ControlGUI extends LayoutBehavior{
	int nbPlayer = 0;
	int currentSlot = 0;
	AllKeyListener in;
	Float time = 1f;
	Array<Float> timer = new Array<Float>();
	Array<InputData> inputs = new Array<ControlGUI.InputData>();
	boolean slots[];
	boolean taken[];

	Label version ; 
	PlayerControlInfo numpadInfo;
	PlayerControlInfo keyboardInfo;
	Array<PlayerControlInfo> infos = new Array<PlayerControlInfo>();

	private int max;
	public static class InputData{
		public ObjectMap<Action, Integer> binds;
		public Array<Action> actions = new Array<Action>();
		public InputType type;
		public int playerId;
		public boolean mouseRot;
		public boolean lockRot;
		
		public InputData(int id,InputType t,ObjectMap<Action, Integer> bind) {
			this.binds = bind;
			for (Action a  : Action.values()) {
				if(bind.containsKey(a))
					actions.add(a);
			}
			this.type = t;
			this.playerId = id;
		}

		public InputData(int id,InputType t) {
			this.binds = getBind(t);
			for (Action a  : Action.values()) {
				if(binds.containsKey(a))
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
		if(Gdx.app.getType() == ApplicationType.WebGL){
			max = 2;
		}else{
			max = 2;
		}
		taken = new boolean[InputType.values().length];

		slots = new boolean[max];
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
		BitmapFont fnt = mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		version = new Label("v"+Constants.version,s);
		Label title = new Label("Control selection",s);
		//layout.add(version);
		layout.add(title).pad(20);
		layout.row();

		for(int i = 0;i < slots.length;i++){
			PlayerControlInfo info = new PlayerControlInfo(null,this, mSimController);
			infos.add(info);

			layout.add(info).width(EngineValues.screenw/2).height(EngineValues.screenh/4f);
			layout.row().pad(40);
		}
		layout.setPosition(0,0);
	}

	@Override
	protected void updateGUI(float dt) {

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
			if(info.data != null && !info.isReady()){
				return;
			}
		}
		System.out.println("launching game");
		SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
		mEntity.destroy();
		s.createGameScreen(infos);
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
			mSimController.sendMessage(new PlaySound(Sounds.newPlayer));
			currentSlot = getCurrentSlot();
			System.out.println("new player at slot " + currentSlot + " using " + t);
			taken[t.ordinal()] = true;
			slots[currentSlot] = true;
			inputs.insert(currentSlot,new InputData(currentSlot,t,getBind(t)));
			infos.get(currentSlot).setData(inputs.get(currentSlot));
			nbPlayer++;
			if(t == InputType.Keyboard){
				keyboardInfo = infos.get(currentSlot);
				if(numpadInfo != null){
					keyboardInfo.numpadUsed = true;

				}
			}
			if(t == InputType.NumpadMouse){
				numpadInfo = infos.get(currentSlot);
				if(keyboardInfo != null)
					keyboardInfo.numpadUsed = true;
			}
		}
	}

	public static ObjectMap<Action, Integer> getBind(InputType t) {
		ObjectMap<Action, Integer> binds = null;
		binds = getBindPref(t);
		if(binds == null){
			binds = new ObjectMap<Action, Integer>();
			switch(t){
			case J1:
				binds.put(Action.Fire,0);
				binds.put(Action.Fire2,1);

				break;
			case J2:
				binds.put(Action.Fire,0);
				binds.put(Action.Fire2,1);

				break;
			case J3:
				binds.put(Action.Fire,0);
				binds.put(Action.Fire2,1);
				break;
			case J4:
				binds.put(Action.Fire,0);
				binds.put(Action.Fire2,1);
				break;
			case Keyboard:
				binds.put(Action.rotUp,Keys.I);
				binds.put(Action.rotDown,Keys.K);
				binds.put(Action.rotLeft,Keys.J);
				binds.put(Action.rotRight,Keys.L);
				if(EngineValues.language == lang.fr){
					binds.put(Action.Up,Keys.Z);
					binds.put(Action.Down,Keys.S);
					binds.put(Action.Left,Keys.Q);
					binds.put(Action.Right,Keys.D);
				}else{
					binds.put(Action.Up,Keys.W);
					binds.put(Action.Down,Keys.S);
					binds.put(Action.Left,Keys.A);
					binds.put(Action.Right,Keys.D);
				}
				
				
				binds.put(Action.Fire,Keys.SPACE);
				binds.put(Action.Fire2,Keys.E);

				break;
			case NumpadMouse:
				binds.put(Action.Up,Keys.NUM_8);
				binds.put(Action.Down,Keys.NUM_5);
				binds.put(Action.Left,Keys.NUM_4);
				binds.put(Action.Right,Keys.NUM_6);
				binds.put(Action.Fire2,Keys.NUM_7);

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
