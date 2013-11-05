package game;

import com.badlogic.gdx.utils.JsonValue;

import engine.IPlayerScore;

public class PlayerScore implements IPlayerScore{
	public String name = "_ _ _";
	public int score = 0;
	public int time = 100000;
	public int lvl = 0;
	public int maxComboTime = 100000;

	public void read(JsonValue current){
		name = current.getString("name");
		score = current.getInt("score");
		
		if(current.hasChild("time"))
			time = current.getInt("time");
		
		if(current.hasChild("level"))
			lvl = current.getInt("level");
		
		if(current.hasChild("comboTime"))
			maxComboTime = current.getInt("comboTime");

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
