package game;


public class GridCoord{
	public int col;
	public int line;
	private int hash;
	
	public GridCoord(int col,int line){
		this.col = col;
		this.line = line;
		String s = col+ " " + line;
		hash = s.hashCode();
	}

	@Override
	public String toString() {
		return "["+col+","+line+"]";
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof GridCoord){
			GridCoord g = (GridCoord) obj;
			return col == g.col && line == g.line;
		}
		return false;
	}

	@Override
	public int hashCode() {
		return hash;
	}
}