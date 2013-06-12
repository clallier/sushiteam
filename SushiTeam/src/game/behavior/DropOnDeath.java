package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.behavior.Behavior;
import engine.entity.Entity;

public class DropOnDeath extends Behavior{

	Array<Entity> entitiesToDrop = new Array<Entity>();
	Vector2 pos = new Vector2();
	public boolean dropped; 
	
	protected void drop() {		
		dropped = true;
		for (Entity s : entitiesToDrop) {
			mSimController.createEntity(s, 0, 0);
			s.getBody().setTransform(pos, 0);
		}
	}

	public void addDrop(Entity name) {
		entitiesToDrop.add(name);
	}

	@Override
	public void dispose() {
		/*Called on entity death?*/
		if(mEntity.isDead() && ! dropped){
			drop();
		}
	}

	@Override
	public void update(float dTime) {
		pos.x = mEntity.getBody().getPosition().x;
		pos.y = mEntity.getBody().getPosition().y;
	}
}
