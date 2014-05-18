package game.behavior;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import engine.behavior.LayoutBehavior;
import engine.render.OrientedAnim;
import game.constants.Constants.HeroIdentity;
import game.constants.Models;
import game.constants.Textures;
import game.factory.HeroAnimFactory;

public class PersoSelectorGUI extends LayoutBehavior {

	Image jeep;
	Array<Button> heros;
	float t = 0;
	
	@Override
	protected void initGUI() {
		heros = new Array<Button>();
		
		Skin skin = mSimController.getSimulationRenderer().getSkin();
		jeep = new Image(skin.newDrawable(Textures.jeep0));
		jeep.scale(4, 4);
		layout.add(jeep);
		
		for(int i=0; i<HeroIdentity.values().length; ++i) {
			final HeroIdentity id = HeroIdentity.values()[i];
			ObjectMap<String, OrientedAnim> hero = HeroAnimFactory.create(id);
			Drawable up = hero.get("default").east().getTexture(0);
			Button b = new Button(up);
			b.addListener(new ClickListener() {
				@Override
				public void clicked (InputEvent event, float f1, float f2) {
					mEntity.destroy();
					HeroAnimFactory.heroIdentity = id;
					mSimController.switchScene("Scenario", true);
				}
			});
			
			heros.add(b);
			layout.add(b).width(up.getMinWidth()*4).height(up.getMinHeight()*4);
		}
		layout.pack();
		layout.setX(-layout.getWidth()/2);
		layout.setY(-layout.getHeight()/2);
	}

	@Override
	protected void updateGUI(float dt) {
		t += dt;
		jeep.setDrawable(Models.jeep.east().getTexture(t));
		for(int i=0; i<heros.size; ++i) {
			ObjectMap<String, OrientedAnim> hero = HeroAnimFactory.create(HeroIdentity.values()[i]);
			Drawable up = hero.get("default").east().getTexture(t);
			heros.get(i).setStyle(new ButtonStyle(up, null, null));
		}
		
		if(t>10000)
			mSimController.switchScene("Scenario", true);
	}

}
