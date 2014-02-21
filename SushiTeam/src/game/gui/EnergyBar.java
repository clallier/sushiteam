package game.gui;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

public class EnergyBar extends BGActor{
	
	Image energy;
	private Drawable full;
	private Drawable load;
	private float ratio = 0;
	Runnable onClick;
	
	public EnergyBar(Drawable bg,float w,float h,Drawable load,Drawable full, Runnable runnable) {
		super(bg,new Image(), w, h);
		cell.align(Align.left);
		cell.width(w).height(h);

		this.energy = (Image) fg;
		this.load = load;
		this.full = full;
		setLoad(0);
		onClick = runnable;
		addListener(new ClickListener() {
			
			@Override
			public boolean touchDown(InputEvent event, float x, float y,
					int pointer, int button) {
				onClick.run();
				return super.touchDown(event, x, y, pointer, button);
				
			}
		});
	}
	
	public void setLoad(float f){
		ratio = f;
		if(ratio >= 1){
			energy.setDrawable(full);
			ratio = 1;
		}else{
			energy.setDrawable(load);
		}
		int width = (int) (ratio*w);
		energy.setSize(width, h);
	}

}
