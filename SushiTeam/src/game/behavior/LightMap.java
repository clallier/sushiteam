package game.behavior;

import game.GridCoord;

import com.badlogic.gdx.math.Rectangle;


public class LightMap extends Heatmap{

	private int max = 1;

	public LightMap(HeatActor a,int w, int h, float tilesize) {
		super(a, w, h, tilesize);
		debugdisplay = false;
		timer = 100;
	}
	
	@Override
	public void update(float dTime) {
		
		time -= dTime;
		if(time < 0){
			time = timer;
			heatmap.resetData();
			max = 1;
			for (HeatActor actor: actors) {
				applyHeat(actor);
				//printArea(actor.getCenterOfHeat());
			}
			if(debugdisplay)
				debugDisplay();


		}
	}
	
	@Override
	public void addObstacle(Rectangle r) {
		super.addObstacle(r);
		System.out.println("add obstacle to lightmap" + r);
	}

	@Override
	protected void applyHeat(HeatActor actor) {
		GridCoord pos = getGridCoordFromWorld(actor.getCenterOfHeat(), heatmap);
		float r = actor.getRange();
		int range = (int) (r/tilesize);
		for(int i = -range+1;i < range;i++){
			for(int j = -range+1;j < range;j++){
				int line = pos.line+i;
				int col = pos.col+j;
				int d = (int) Math.sqrt(i*i+j*j);
				if(d < range && checkLos(pos,new GridCoord(col, line))){
					Integer h = heatmap.get(line, col);
					if(h == null)
						h = 0;
					int l = range - d;
					if(h+l > max)
						max = h+l;
					heatmap.add(h+l, line, col);
				}
			}
		}

	}

	private boolean checkLos(GridCoord pos, GridCoord tar) {

		int x0 = pos.col;
		int y0 = pos.line;
		int x1 = tar.col;
		int y1 = tar.line;
		boolean swapXY = Math.abs(y1-y0) > Math.abs(x1-x0);
		int tmp;
		if(swapXY){
	        tmp = x0; x0 = y0; y0 = tmp; // swap x0 and y0
	        tmp = x1; x1 = y1; y1 = tmp; // swap x1 and y1
		}
		if(x0 > x1){
	        tmp = x0; x0 = x1; x1 = tmp; // swap x0 and x1
	        tmp = y0; y0 = y1; y1 = tmp; // swap y0 and y1
		}
		int deltax = x1-x0;
		int deltay = Math.abs(y1-y0);
		int error = (int)(deltax/2f);
		int y = y0;
		
		int ystep = 1;
		if(y0 > y1)
			ystep = -1;
		
		if(swapXY){
			for(int line = x0;line < x1+1;line++){
				if(!isFree(line,y)){
					return false;
				}
				error -= deltay;
				if(error < 0){
					y = y+ystep;
					error = error +deltax;
				}
			}
		}else{
			for(int col = x0;col < x1+1;col++){
				if(!isFree(y,col)){
					return false;
				}
				error -= deltay;
				if(error < 0){
					y = y+ystep;
					error = error +deltax;
				}
			}
		}
		return true;
	}


	public void ApplyHeatOnLine(GridCoord start,GridCoord end){

	}

	public int getMax() {
		return max;
	}

}
