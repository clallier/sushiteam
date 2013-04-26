package game.entity;

import engine.Entity;
import game.behavior.renderer.InfosRenderer;

public class Infos extends Entity { 
	
	@Override
	protected void initFixture() {
	}
	
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		setRenderer(InfosRenderer.class.getName());
	}

}
