package game.gui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

public class SushiButton extends BGActor{

	Runnable onClick;
	private Drawable selectedT;
	boolean selected = false;
	public SushiButton(Drawable background, Actor fg,Drawable selected, float w, float h,Runnable onClick) {
		super(background, fg, w, h);
		this.selectedT = selected;
		this.onClick = onClick;
		setTouchable(Touchable.enabled);
		addListener(new ButtonListener());
	}
	
	private void toggle(boolean toggled) {
		if(toggled){
			setBackground(selectedT);
		}else{
			setBackground(bg);
		}
	}
	
	public class ButtonListener extends ClickListener{
		@Override
		public void clicked(InputEvent event, float x, float y) {
			super.clicked(event, x, y);
			onClick.run();
		}
		
		@Override
		public boolean touchDown(InputEvent event, float x, float y,
				int pointer, int button) {
			toggle(true);
			return super.touchDown(event, x, y, pointer, button);
			
		}
		@Override
		public void touchUp(InputEvent arg0, float arg1, float arg2, int arg3,
				int arg4) {
			toggle(false);
			super.touchUp(arg0, arg1, arg2, arg3, arg4);
		}
		
		
		
		@Override
		public void enter(InputEvent event, float x, float y, int pointer,
				Actor fromActor) {
			super.enter(event, x, y, pointer, fromActor);
			if(!selected);
				toggle(true);
		}


		@Override
		public void exit(InputEvent event, float x, float y, int pointer,
				Actor toActor) {
			super.exit(event, x, y, pointer, toActor);
			if(!selected);
				toggle(false);
		}
	}

	public void setSelected(boolean selected) {
		
		if(selected){
			toggle(true);
		}else{
			if(this.selected != selected)
				toggle(false);
		}
		this.selected = selected;
	}
}
