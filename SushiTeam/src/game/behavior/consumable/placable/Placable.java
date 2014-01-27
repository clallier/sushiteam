package game.behavior.consumable.placable;

import engine.entity.Entity;
import game.SushiController;
import game.behavior.consumable.Consumable;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public abstract class Placable extends Consumable{
	boolean selected = false;
	private Entity model;
	Color grey = new Color(0.5f,.5f,0.5f,.7f);
	Color red = new Color(0.5f,0,0,.7f);
	protected float pad = 2*SushiController.TILE_SIZE;
	public float angleOffset = 0;

	public void select(){
		if(canFire()){
			selected = true;
			model = getModel();
			mSimController.registerEntity(model, new Vector2());
			model.getRenderer().setColor(grey);
			model.getBody().setActive(false);
			preview();
		}
	}

	@Override
	protected boolean fire() {
		if(selected){
			if(use()){
				if(getAmmo().isEmpty()){
					deselect();
				}
				return true;
			}
		}
		return false;
	}


	private void deselect() {
		selected = false;
		model.destroy();
		model = null;
	}

	@Override
	protected boolean use() {
		Vector2 pos = getPosition();
		Entity e =  mSimController.registerEntity(getModel(), pos.x, pos.y); 
		e.updateOrient(mEntity.getAngle());
		model.setLocalTransform(pos, mEntity.getAngle()+angleOffset);
		if(e.isObstacle())
			mSimController.addObstacle(e);
		return true;
	}

	public abstract Entity getModel();

	public Vector2 getPosition(){
		Vector2 grid = mEntity.getRelativePosition();
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		grid.x += (pad)*cos;
		grid.y += (pad)*sin;
		grid = SushiController.snapToGrid(grid);
		grid.x += model.getSize().x;
		grid.y += model.getSize().y;
		return  grid;
	}

	private void preview() {
		System.out.println("test preview");
		model.updateOrient(mEntity.getAngle());
		model.setLocalTransform((getPosition()), mEntity.getAngle()+angleOffset);
	}

	@Override
	public void onDisabled() {
		super.onDisabled();
		if(model != null){
			model.destroy();
			model = null;
			selected = false;
		}
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(selected)
			preview();
	}

}
