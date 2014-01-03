package game.behavior.collision;

import engine.SimulationRenderer;
import engine.behavior.tools.Collision;
import engine.defines.EngineValues;

public class BulletHitEffect extends Collision {
	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void onCollisionEnd(int otherId) {
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		SimulationRenderer.particleEffect.findEmitter("hit").setPosition(mEntity.getRelativePosition().x*EngineValues.bodyScale, mEntity.getRelativePosition().y*EngineValues.bodyScale);
		SimulationRenderer.particleEffect.findEmitter("hit").start();
	}
}
