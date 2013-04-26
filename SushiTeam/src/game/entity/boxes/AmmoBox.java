package game.entity.boxes;

import engine.behavior.Box2DRenderer;
import game.Ammo;
import game.behavior.collision.collectable.AmmoContainer;

public class AmmoBox extends Box{
	private AmmoContainer container;

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
			container = createBehavior(AmmoContainer.class.getName());
			setRenderer(Box2DRenderer.class.getName());
	}
	
	public void setAmmo(Ammo.AmmoType type){
		System.out.println("create ammo " +type);
		container.setAmmo(type);
	}
}
