package game;

import com.badlogic.gdx.utils.OrderedMap;

import engine.IPlayerScore;

public class PlayerScore implements IPlayerScore{
	public String name = "_ _ _";
	public int score = 0;
	public int time = 100000;
	public int lvl = 0;
	public int maxComboTime = 100000;

	public void read(OrderedMap<String, Object> object){
		name = (String) object.get("name");
		score = Integer.parseInt((String)object.get("score"));
		if(object.containsKey("time"))
			time = Integer.parseInt((String)object.get("time"));
		if(object.containsKey("level"))
			lvl = Integer.parseInt((String)object.get("level"));
		if(object.containsKey("comboTime"))
			maxComboTime = Integer.parseInt((String)object.get("comboTime"));

	}

	@Override
	public int getScore() {
		return score;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getTime() {
		return time;
	}

	@Override
	public int getLvl() {
		return lvl;
	}

	@Override
	public int getMaxComboTime() {
		return maxComboTime;
	}

}
