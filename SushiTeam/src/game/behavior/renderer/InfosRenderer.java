package game.behavior.renderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationRenderer;
import engine.behavior.Renderer;
import game.behavior.Dammageable;
import game.entity.Hero;
import game.entity.Infos;

public class InfosRenderer extends Renderer {
	
	String status;
	Array<String> mPW; //primary weapons
	Array<String> mSW; //secondary weapons
	Array<Float> mPV; 
	
	public InfosRenderer() {
		mPV = new Array<Float>();
		mPW = new Array<String>();
		mSW = new Array<String>();
	}
	
	@Override
	public void update(float dTime) {
		mPV .clear();
		mPW.clear();
		mSW.clear();
		
		Array<Entity> players = mSimController.getPlayers();
		
		for (Entity e : players) {
			Hero h = (Hero)e;
			mPV.add(h.getDammageable().getPV());
			
			if(h.getPrimary() != null)
				mPW.add(h.getPrimary().getClass().getSimpleName());// + "("+h.getPrimary().getAmmo().getAmmo()+")");
			else
				mPW.add("");
			
			
			if(h.getSecondary() != null)
				mSW.add(h.getSecondary().getClass().getSimpleName()); //+ "("+h.getSecondary().getAmmo().getAmmo()+")");
			else 
				mSW.add("");
		}
		
		//mSimController.getWaveController();
		
		
	}

	@Override
	public void render(SimulationRenderer simulationRenderer) {
		for(int i=0; i<mPV.size; ++i) {
			status = "PV: " + mPV.get(i) + " PW: " + mPW.get(i) + " SW: " + mSW.get(i);
			simulationRenderer.getTextBatcher().add(status, new Vector2(0, 320+i*15));
		}
		// + " wave: " + simulation.wave + " score: " + simulation.score;
	}

}
