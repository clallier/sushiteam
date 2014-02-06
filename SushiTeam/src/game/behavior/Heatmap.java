package game.behavior;

import java.util.ArrayList;
import java.util.HashMap;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.SimulationRenderer.Layer;
import engine.behavior.Behavior;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import engine.tileMap.ArrayGrid;
import game.GridCoord;
import game.constants.Textures;

public class Heatmap extends Behavior{

	public boolean debugdisplay = false;

	ArrayGrid<Integer> heatmap;
	ArrayGrid<Vector2> vectorField;
	ArrayGrid<Integer> obstacles;
	
	ArrayList<HeatActor> actors = new ArrayList<HeatActor>();
	ArrayList<HeatActor> targets = new ArrayList<HeatActor>();
	ArrayGrid<GridDebugTile> debug;
	protected int w,h;
	protected float tilesize;

	public Heatmap(int w, int h,float tilesize) {
		this.w = w; 
		this.h = h;
		this.tilesize = tilesize;

		heatmap = new ArrayGrid<Integer>(w, h);
		vectorField = new ArrayGrid<Vector2>(w, h);
		obstacles = new ArrayGrid<Integer>(w,h);
		debug = new ArrayGrid<GridDebugTile>(w,h);
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		if(debugdisplay){
			for(int col = 0; col < w;col ++){
				for(int line = 0; line < h ;line++){
					GridDebugTile t = (GridDebugTile) mSimController.registerEntity(new GridDebugTile(),
							col*tilesize+tilesize/2,
							line*tilesize+tilesize/2);
					GridCoord c = getGridCoordFromWorld(t.getRelativePosition(), debug);
					debug.add(t, c.line, c.col);
				}
			}
		}
	}

	public void addActor(HeatActor a){
		actors.add(a);
		if(a.isTarget())
			targets.add(a);
	}

	public void addObstacle(Rectangle r) {
		GridCoord v = getGridCoordFromWorld(new Vector2(r.x,r.y), heatmap);
		int col = v.col;
		int line = v.line;
		int w = (int) (r.width/tilesize);
		int h = (int) (r.height/tilesize);
		for(int c = 0;c < w;c++)
			for(int l = 0;l < h;l++){
				obstacles.add(1,line-l,c+col);
			}
	}

	public void removeObstacle(Rectangle r){

	}

	float timer = 800;
	float time = timer;
	
	@Override
	public void update(float dTime) {
        		
		if(targets == null)
			return;
		time -= dTime;
		if(targets == null)
			return;
		
		if(time < 0){
			time = timer;
			heatmap.resetData();
			vectorField.resetData();
			for (HeatActor target: targets) {
				initHeat(target.getCenterOfHeat());
			}
			for (HeatActor actor: actors) {
				applyHeat(actor);
			}
			
			computeVectorField();
			//heatmap.print();
			
			if(debugdisplay){
				debugDisplay();
			}
		}
	}

	protected void debugDisplay() {
		for(int col = 0; col < debug.getWidth();col ++){
			for(int line = 0; line < debug.getHeight() ;line++){
				GridDebugTile t = debug.get(line, col);
				t.setHeat(heatmap.get(line, col),2*w);
			}
		}
	}

	private void computeVectorField() {
		for(int line = 0;line < vectorField.getHeight();line++){
			for(int col = 0;col < vectorField.getWidth();col++){
				if(isFree(line,col))
					vectorField.add(computeVector(line,col),line,col);
			}
		}
	}


	private Vector2 computeVector(int line, int col) {
		Vector2 v = new Vector2();
		Integer left, right,up,down;
		Integer center = getHeat(line, col, 0);
		left = getHeat(line,col-1,null);
		right =  getHeat(line, col+1,null);
		up =  getHeat(line+1, col,null);
		down =  getHeat(line-1, col,null);

		if(center == null)
			return null;

		if(up != null && up < center){
			v.y = -1;
		}else
			if(down != null && down < center){
				v.y = 1;
			}else{
				v.y = 0;
			}

		if(right != null && right < center){
			v.x = 1;
		}else
			if(left != null && left < center){
				v.x = -1;
			}else{
				v.x = 0;
			}

		return v;
	}


	private Integer getHeat(int line, int col,Integer def) {
		if(heatmap.isIn(line, col)){
			Integer i = heatmap.get(line,col);
			if(i == null)
				return def;
			return i;
		}
		return def;
	}


	public Vector2 getVector(Vector2 position) {
		GridCoord c = getGridCoordFromWorld(position, heatmap);
		int col = (int) c.col;
		int line = (int) c.line;
		if(vectorField.isIn(line, col))
			return vectorField.get(line,col);
		return new Vector2();
	}

	protected void applyHeat(HeatActor actor) {
		GridCoord center = getGridCoordFromWorld(actor.getCenterOfHeat(), heatmap);
		int h = actor.getHeatValue();
		int col = (int) (center.col);
		int line = (int) (center.line);
		if(isFree(line, col)){
			Integer v = getHeat(line, col, 0)+h;
			heatmap.add(v, line, col);
		}
	}

	private void initHeat(Vector2 v) {
		ArrayList<GridCoord> neighbors = new ArrayList<GridCoord>();
		ArrayList<GridCoord> nextNeighbors = new ArrayList<GridCoord>();
		HashMap<GridCoord, Integer> distances = new HashMap<GridCoord, Integer>();
		ArrayList<GridCoord> swap;

		//Init bfs
		int depth = 0;
		GridCoord start = getGridCoordFromWorld(v,heatmap);
		neighbors.add(start);

		while(!neighbors.isEmpty()){
			for (GridCoord n : neighbors) {
				if(!distances.containsKey(n)){
					if(isFree(n.line,n.col)){
						distances.put(n, depth);
						nextNeighbors.addAll(getNeighbors(n.line,n.col));
						setMin(depth, n.line, n.col);
					}
				}
			}

			//Swap lists of neighbours for second round
			neighbors.clear();
			swap = neighbors;
			neighbors = nextNeighbors;
			nextNeighbors = swap;
			swap = null;
			depth++;
		}
	}



	private void setMin(int depth, int line, int col) {
		Integer v = heatmap.get(line, col);
		// v == null => set depth
		// v != null && v <= depth => alright
		// v != null && v > depth => set depth
		if((v==null)  || (v != null && v > depth))
			heatmap.add(depth, line, col);
		
	}

	protected boolean isFree(int l,int c) {
		return obstacles.get(l, c) == null;
	}

	private ArrayList<GridCoord> getNeighbors(int line, int col) {

		ArrayList<GridCoord> n = new ArrayList<GridCoord>();
		if(heatmap.isIn(line,col)){
			n.add(new GridCoord(col,line+1));
			n.add(new GridCoord(col,line-1));

			n.add(new GridCoord(col+1,line));
			n.add(new GridCoord(col-1,line));
		}
		return n;

	}


	public GridCoord getGridCoordFromWorld(Vector2 v,ArrayGrid<?> grid) {
		float acc = 100;
		int x = (int) (Math.round(v.x*acc)/tilesize/acc);
		int y = (int) (Math.round(v.y*acc)/tilesize/acc);
		return new GridCoord(x,grid.getHeight()-1-y);
	}
	

	public Vector2 getWorldCoord(int l, int c,ArrayGrid<?> grid) {
		return new Vector2(c*tilesize,l*tilesize);
	}


	public void printArea(Vector2 position) {
		
		GridCoord v = getGridCoordFromWorld(position,heatmap);
		int c = v.col;
		int l = v.line;
		if(debugdisplay){
			debug.get(l, c).getRenderer().setColor(Color.GREEN);
			System.out.println(position+ " " + debug.get(l, c).getRelativePosition() );
		}
		System.out.println("----- Print area " + v + " -------");

		System.out.println("  " + getHeat(l-1, c,-1)+ "  ");
		System.out.println(getHeat(l, c-1,-1)+" " + getHeat(l, c,-1)+ " " + getHeat(l, c+1,-1) );
		System.out.println("  " + getHeat(l+1, c,-1)+ "  ");
		System.out.println("----- Print vector " + v + " -------");

		System.out.println("  " + vectorField.get(l-1, c)+ "  ");
		System.out.println(vectorField.get(l, c-1)+" " + vectorField.get(l, c)+ " " + vectorField.get(l, c+1) );
		System.out.println("  " + vectorField.get(l+1, c)+ "  ");
		System.out.println("----- Print obstacles " + v + " -------");

		System.out.println("  " + obstacles.get(l-1, c)+ "  ");
		System.out.println(obstacles.get(l, c-1)+" " + obstacles.get(l, c)+ " " + obstacles.get(l, c+1) );
		System.out.println("  " + obstacles.get(l+1, c)+ "  ");

	}



	public class GridDebugTile extends Entity{

		@Override
		protected void initFixture(){
			PolygonShape p = new PolygonShape();
			p.setAsBox(tilesize/2, tilesize/2);
			Fixture body = getBody().createFixture(p,1f);
			getBody().setType(BodyType.StaticBody);
			body.setSensor(true);
		}

		@Override
		protected void initActions() {
			super.initActions();
			TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
			r.setTexture(Textures.def);
			r.setSize(tilesize, tilesize);
			r.setLayer(Layer.AbsoluteGUI);
		}

		public void setHeat(Integer heat,int max){

			if(heat == null)
				getRenderer().setColor(new Color(0,0,255,0.7f));
			else{
				float v = (float)heat/(float)max;
				java.awt.Color c = java.awt.Color.getHSBColor(v, 0.85f, 1f);
				getRenderer().setColor(new Color(c.getRed()/255f,c.getGreen()/255f,c.getBlue()/255f,0.6f));
			}
		}
	}

	public void removeActor(Entity entity) {
		actors.remove(entity);
	}

	/*
	public void setTarget(HeatActor a) {
		this.targets = a;		
	}*/
	
	public ArrayGrid<Integer> getHeatmap() {
		return heatmap;
	}
	
	public float getTilesize() {
		return tilesize;
	}

}


