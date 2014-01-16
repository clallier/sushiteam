package game.gui;

import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

public class LabelledImage extends Table{
	
	public Label label;
	public Image image;
	LabelledImage(Drawable img,Label label, float w, float h){
		this.image = new Image(img);
		this.label = label;
		add(image).width(w).height(3*h/4);
		row();
		add(label).width(w).height(h/2);
	}
	
}
