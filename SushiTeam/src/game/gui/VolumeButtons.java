package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;

import engine.SoundPlayer;
import engine.behavior.LayoutBehavior;
import engine.message.SoundMessage;
import game.Constants;
import game.Sounds;
import game.Textures;

public class VolumeButtons extends LayoutBehavior {
	TextButton minus;
	TextButton plus;
	Array<Image> volumeBar;
	int vol = 5;
	int max = 10;
	
	@Override
	protected void initGUI() {
		vol = (int) (SoundPlayer.volume*10);
		volumeBar = new Array<Image>();
		TextureRegionDrawable b = null;
		try {
			b = mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid);
			NinePatchDrawable up = null,down = null;
			up = new NinePatchDrawable(mSimController.mSimulationRenderer.mAssets.getNinePatch(Textures.valid));
			down = new NinePatchDrawable(mSimController.mSimulationRenderer.mAssets.getNinePatch(Textures.pressed));
			BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
			TextButtonStyle text = new TextButtonStyle(up,down,up);
			text.font = fnt;
			minus = new TextButton("-",text);
			plus = new TextButton("+",text);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		for(int i = 0;i < max;i++){
			Image bar = new Image(b);
			volumeBar.add(bar);
		}
		int size = 18;
		layout.add(minus).center().width(size).height(size);
		for(int i = 0;i < max;i++){
			layout.add(volumeBar.get(i)).width(10).height((i+1)*3).align(Align.bottom);
		}
		layout.add(plus).width(size).height(size);
		plus.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				volumeUp();
			}
		});
		minus.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				volumeDown();
			}
		});
		layout.setPosition(Constants.screenw/2-100, -Constants.screenh/2+25);
	}

	protected void volumeUp() {
		if(vol < max)
			vol ++;
		mSimController.sendMessage(new SoundMessage((1f*vol)/max));
		mSimController.sendMessage(new SoundMessage(Sounds.button));
	}

	protected void volumeDown() {
		if(vol > 0)
			vol --;
		mSimController.sendMessage(new SoundMessage((1f*vol)/max));
		mSimController.sendMessage(new SoundMessage(Sounds.button));
	}

	@Override
	protected void updateGUI(float dt) {
		for(int i = 0; i < vol;i++){
			volumeBar.get(i).setVisible(true);
		}
		for(int i = vol;i < max ; i++){
			volumeBar.get(i).setVisible(false);
		}
	}

}
