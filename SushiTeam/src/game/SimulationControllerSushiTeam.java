package game;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.SimulationController;
import engine.InputController.InputType;
import game.behavior.SpawnPoint;
import game.behavior.WaveController;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.Laser;
import game.behavior.weapon.Weapon;
import game.entity.Hero;
import game.entity.Infos;
import game.entity.Mob;
import game.entity.Turret;
import game.entity.Wall;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;

public class SimulationControllerSushiTeam extends SimulationController {


	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		int s = 4;
		int nbW = 800/(s*10);
		int nbH = 800/(s*10);
		for(int i = -1 ; i <nbW+1; ++i ){
			for(int j=nbH-1; j>=0; --j) {
				if((i==-1 || i == nbW || j==0 || j == nbH-1)) {
					Wall w = createEntity(Wall.class.getName(), i, j);
					w.getBody().setTransform(
							new Vector2(s/2f+i*s,s/2f+j*s),w.getBody().getAngle());
				}
			}
		}

		createPlayer(Hero.class.getName(), 40, 40,InputType.Keyboard); //scaled
		createPlayer(Hero.class.getName(), 70, 40,InputType.Numpad);
		
//		createEntity(Boss.class.getName(), 10, 10);
		WaveController cont = createEntity(WaveController.class.getName(), 0, 0);
		SpawnPoint w = createTrigger(SpawnPoint.class.getName(), 0, 2, -2);
		Rectangle area = new Rectangle(0,2*s,1,80-4*s);
		w.init(area, Mob.class.getName(),20, 5);
		cont.addWave(w);
		//createTrigger(surpriseTrigger2.class.getName(), 0, 1, -2);
	
		
		createEntity(Turret.class.getName(), 50, 30);
		ConsoBox c = createEntity(ConsoBox.class.getName(), 50, 10);
		c.setWeapon((Weapon) c.createBehavior(TurretKit.class.getName()));
		WeaponBox b = createEntity(WeaponBox.class.getName(),20,20);
		b.setWeapon((Weapon) b.createBehavior(Laser.class.getName()));
		//createEntity(Box.class.getName(), 20, 20);
		
		// affichage infos
		createEntity(Infos.class.getName(), 0, 0);
	}



}
