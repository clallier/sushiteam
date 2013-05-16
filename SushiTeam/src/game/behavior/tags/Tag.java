package game.behavior.tags;

import engine.behavior.Behavior;
/*Identifiable behavior used to tag an entity. In gwt you can't compare entity using superclass so don't chain inherit tags.
 It probably should be replaced by string */
public class Tag extends Behavior{
	@Override
	public void update(float dTime) {
		
	}

}
