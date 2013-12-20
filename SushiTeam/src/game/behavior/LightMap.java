package game.behavior;

import game.GridCoord;

import com.badlogic.gdx.math.Rectangle;


public class LightMap extends Heatmap{

	private int max = 1;

	public LightMap(HeatActor a,int w, int h, float tilesize) {
		super(a, w, h, tilesize);
		debugdisplay = false;
		timer = 0;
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

	long t = 0;
	@Override
	protected void applyHeat(HeatActor actor) {
		t = System.currentTimeMillis();
		GridCoord pos = getGridCoordFromWorld(actor.getCenterOfHeat(), heatmap);
		float r = actor.getRange();
		int range = (int) (r/tilesize);
		int raycount1 = 0,raycount2 = 0;
		float angle = actor.getHeatAngle();
		float a = actor.getHeatOrientation();
		double theta1 = mod2KPI(a-angle);
		double theta2 = mod2KPI(a+angle);

		for(int i = -range;i <= range;i++){
			for(int j = -range;j <= range;j++){
				int line = pos.line+i;
				int col = pos.col+j;
				int d = (int) Math.sqrt(i*i+j*j);
				if(d >= range-1 && d < range+1 ){
					int reali = -i;
					double t = Math.atan2(reali, j);
					double alpha = mod2KPI(t);
					if((alpha > theta1 && alpha <= mod2KPI(a+2*Math.PI)) || (alpha < theta2 && alpha >= a)){
						rayCast(pos,new GridCoord(col, line),range);
						raycount1++;
					}
				}
			}
		}

		t = System.currentTimeMillis()-t;
		//System.out.println("light computed in " +t + " ms with " + raycount1 + " periph rays " + raycount2 + " add ray");
	}
	
	public double mod2KPI(double alpha){
		if(alpha > Math.PI*2)
			alpha -= 2*Math.PI;
		if(alpha < 0)
			alpha += 2*Math.PI;
		return alpha ;

	}

	private void rayCast(GridCoord pos,GridCoord tar,int range) {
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
		int deltax = Math.abs(x1-x0);
		int deltay = Math.abs(y1-y0);
		int error = (int)(deltax/2f);
		int y = y0;

		int ystep = 1;
		if(y0 > y1)
			ystep = -1;
		if(swapXY){
			if(x1 < x0){
				for(int line = x0;line > x1;line--){
					if(!isFree(line,y)){
						return ;
					}
					litUp(line,y,pos,range);
					error -= deltay;
					if(error < 0){
						y = y+ystep;
						error = error +deltax;
					}

				}
			}else{
				for(int line = x0;line < x1+1;line++){
					if(!isFree(line,y)){
						return ;
					}
					litUp(line,y,pos,range);
					error -= deltay;
					if(error < 0){
						y = y+ystep;
						error = error +deltax;
					}
				}
			}

		}else{
			if(x1 < x0){
				for(int col = x0;col > x1;col--){
					if(!isFree(y,col)){
						return ;
					}

					litUp(y,col,pos,range);
					error -= deltay;
					if(error < 0){
						y = y+ystep;
						error = error +deltax;
					}
				}
			}else{
				for(int col = x0;col < x1+1;col++){
					if(!isFree(y,col)){
						return ;
					}

					litUp(y,col,pos,range);
					error -= deltay;
					if(error < 0){
						y = y+ystep;
						error = error +deltax;
					}
				}
			}
		}
	}		

	private void litUp(int line, int col,GridCoord pos,int range) {
		int i = pos.line-line;
		int j = pos.col-col;
		litUp(line, col, (int)Math.sqrt(i*i+j*j), range);
	}

	private void litUp(int line, int col, int distance,int range) {
		Integer h = heatmap.get(line, col);
		if(h == null)
			h = 0;
		int l = range - distance;
		if(l > h){
			if(l > max)
				max = l;
			heatmap.add(l, line, col);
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
