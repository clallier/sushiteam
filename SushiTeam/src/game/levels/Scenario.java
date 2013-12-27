package game.levels;

public class Scenario {
	static int level = 0; 

	public static GameLevel createLevel(int i) {
		if(i == 0)
			return new Level1();
		else
		return new Level1();
	}

	public static GameLevel getNext() {
		return createLevel(level++);
	}

	public static void reset() {
		level = 0;		
	}
}
