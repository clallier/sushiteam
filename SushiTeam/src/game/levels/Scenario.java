package game.levels;

public class Scenario {
	static int level = 0; 

	public static GameLevel createLevel(int i) {
		return new Empty();
	}

	public static GameLevel getNext() {
		return createLevel(level++);
	}

	public static void reset() {
		level = 0;		
	}
}
