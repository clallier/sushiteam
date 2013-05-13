package game.gui;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ArrayMap;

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
	Float time = 1000f;
	Array<Float> timer = new Array<Float>();
	Array<InputData> inputs = new Array<ControlGUI.InputData>();
	boolean slots[];
	boolean taken[];
	Array<PlayerControlInfo> infos = new Array<PlayerControlInfo>();

	public static class InputData{
		public ArrayMap<Action, Integer> binds;
		public Array<Action> actions = new Array<Action>();
		public InputType type;
		public int playerId;

		public InputData(int id,InputType t,ArrayMap<Action, Integer> bind) {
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
		for(int i = 0;i < slots.length;i++){
			PlayerControlInfo info = new PlayerControlInfo(null,this, mSimController);
			infos.add(info);
			layout.add(new Label(""+i, new LabelStyle(new BitmapFont(), Color.WHITE)));
			layout.add(info).width(Constants.screenw/2).height(Constants.screenh/5);
			layout.row();
		}
		layout.setPosition(Constants.screenw/2, Constants.screenh/2);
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
			if(!info.isReady()){
				return;
			}
		}
		System.out.println("launching game");
		SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
		try {
			s.removeEntity(mEntity.getId());
			s.createGameScreen(infos);
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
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

	public static ArrayMap<Action, Integer> getBind(InputType t) {
		ArrayMap<Action, Integer> binds = null;
		binds = getBindPref(t);
		if(binds == null){
			binds = new ArrayMap<Action, Integer>();
			switch(t){
			case J1:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				break;
			case J2:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				break;
			case J3:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				break;
			case J4:
				binds.put(Action.A,0);
				binds.put(Action.B,1);
				binds.put(Action.Interact,2);
				break;
			case Keyboard:
				binds.put(Action.Up,Keys.Z);
				binds.put(Action.Down,Keys.S);
				binds.put(Action.Left,Keys.Q);
				binds.put(Action.Right,Keys.D);
				binds.put(Action.A,Keys.A);
				binds.put(Action.B,Keys.E);
				binds.put(Action.Interact,Keys.SPACE);

				break;
			case Numpad:
				binds.put(Action.Up,Keys.NUM_8);
				binds.put(Action.Down,Keys.NUM_5);
				binds.put(Action.Left,Keys.NUM_4);
				binds.put(Action.Right,Keys.NUM_6);
				binds.put(Action.A,Keys.NUM_7);
				binds.put(Action.B,Keys.NUM_9);
				binds.put(Action.Interact,Keys.NUM_0);

				break;
			default:
				break;
			}
		}	
		return binds;
	}

	private static ArrayMap<Action, Integer> getBindPref(InputType t) {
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
