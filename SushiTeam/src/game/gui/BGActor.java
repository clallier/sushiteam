package game.gui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.esotericsoftware.tablelayout.Cell;

public class BGActor extends Table{
	public float w;
	public float h;
	public Actor fg;
	@SuppressWarnings("rawtypes")
	public Cell cell;
	public Drawable bg;
	
	public BGActor(Drawable background,Actor foreground, float w, float h){
		super();
		this.bg = background;
		this.fg = foreground;
		this.w = w;
		this.h = h;
		setBackground(background);
		cell = add(foreground).width(w).height(h);
	}
}
