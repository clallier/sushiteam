package game.behavior.consumable.placable;

import engine.entity.Entity;
import game.SushiController;
import game.behavior.consumable.Consumable;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public abstract class Placable extends Consumable{
	boolean selected = false;
	private Entity model;
	Color grey = new Color(0.5f,.5f,0.5f,.7f);
	Color red = new Color(0.5f,0,0,.7f);
	protected float pad = 2*SushiController.TILE_SIZE;
	public float angleOffset = 0;

	@Override
	protected boolean fire() {
		if(selected){
			if(use()){
				mEntity.removeBehavior(this);
				model.destroy();
				return true;
			}
		}else{
			selected = true;
			model = getModel();
			mSimController.registerEntity(model, new Vector2());
			model.getRenderer().setColor(grey);
			model.getBody().setActive(false);
			preview();
			return false;
		}
		return false;
	}


	@Override
	protected boolean use() {
		Entity e =  mSimController.registerEntity(getModel(), 0, 0); 
		e.updateOrient(mEntity.getAngle());
		model.setLocalTransform(getPosition(), mEntity.getAngle()+angleOffset);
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
		model.updateOrient(mEntity.getAngle());
		model.setLocalTransform((getPosition()), mEntity.getAngle()+angleOffset);
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(selected)
			preview();
	}

}
