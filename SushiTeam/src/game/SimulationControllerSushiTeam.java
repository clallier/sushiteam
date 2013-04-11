package game;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.ContactListenerImpl;
import engine.Entity;
import engine.SimulationController;
import engine.behavior.Box2DRenderer;
import game.behavior.MoveController;
import game.behavior.weapon.Laser;
import game.entity.Wall;
import game.trigger.surpriseTrigger;

public class SimulationControllerSushiTeam extends SimulationController {

	public enum Tags {Motion};
	
	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

//		for(int i=0; i<10; ++i) {
//			for(int j=0; j<10; ++j) {
//				if((i==0 || i == 10) && (j==0 || j == 10)) {
//					Wall w = createEntity(Wall.class.getName(), i, j);
//					w.createBehavior(WallRenderer.class.getName());
//				}
//			}
//		}
		
		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);

		Entity ent = createEntity(Wall.class.getName(), 40, 40); //scaled
		ent.getBody().setFixedRotation(true);
		ent.getBody().setLinearDamping(0.001f);
		ent.getBody().setType(BodyType.DynamicBody);
		ent.createBehavior(MoveController.class.getName());
		ent.setRenderer(Box2DRenderer.class.getName());

		ent.createBehavior(Laser.class.getName());
		//Uzi u = ent.createBehavior(Uzi.class.getName());
		//u.setReloadTimer(100);
		
		createTrigger(surpriseTrigger.class.getName(), 0, 10, 1);
	}

}
