package game.levels;

public class Scenario {
	static int level = 0; 

	public static GameLevel createLevel(int i) {
		if(i == 0)
			return new Level5();
		else if (i == 1)
			return new Level2();
		else if (i == 2)
			return new Level3();
		else if (i == 3)
			return new Level4();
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
