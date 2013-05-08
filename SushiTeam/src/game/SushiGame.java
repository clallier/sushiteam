package game;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import engine.Assets;
import engine.GameScreen;
import engine.SimulationRenderer;

public class SushiGame extends Game {
	Assets mAssets;
	GameScreen gameScreen;
	public static final boolean simulate = false;

	@Override
	public void create() {
		mAssets = new Assets();
		Map<String, Class<?>> toLoad = new HashMap<String, Class<?>>();
		for (String s : Sounds.sounds) {
			toLoad.put(Sounds.soundDir+s, Sound.class);
		}
		for (String s : Sounds.musics) {
			toLoad.put(Sounds.musicDir+s, Music.class);
		}
		toLoad.put("data/font/default.fnt", 	BitmapFont.class);
		mAssets.loadAll(toLoad, true);

		if(simulate){ //Simulates game at high speed to generate waves genomes
			gameScreen = new SimulationGameScreen(
					new SimulationControllerSushiTeam(),
					new SimulationRenderer(mAssets));
			Gdx.graphics.setVSync(false);
		}else{
			gameScreen = new GameScreen(
					new SimulationControllerSushiTeam(),
					new SimulationRenderer(mAssets));

		}
		setScreen(gameScreen);
		Skin s = new Skin();
		s.add("test", new Texture("data/texture/button.png"));
		s.add("test1", new Texture("data/texture/valid.png"));
		Table t = new Table();
		t.add(new ImageButton(s.getDrawable("test"),s.getDrawable("test1")));
		t.row();
		t.add(new ImageButton(s.getDrawable("test"),s.getDrawable("test1")));
		t.row();
		t.setPosition(20, 700);
		gameScreen.getSim().mSimulationRenderer.addActor(t);

		Gdx.input.setInputProcessor(gameScreen.getInputProcessors());

	}

	@Override
	public void dispose() {
		super.dispose();
		gameScreen.dispose();
	}
}
