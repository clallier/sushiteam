package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.Dammageable;
import game.behavior.tags.AllyTag;
import game.behavior.tags.WallTAG;

public class BarricadeWall extends Entity {

	PolygonShape wall;
	private float height;
	private float width;
	private float speed;
	private float w = 0.5f;
	private float h = 0.5f;
	public void setSize(float w,float h){
		super.setSize(w, h);
		width = w;
		height = h;
		speed = 10;
		setmScale(this.w/width,this.h/height);
		wall.setAsBox(this.w,this.h);
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().setLinearDamping(5f);
		getBody().setAngularDamping(2000f);
		getBody().setType(BodyType.DynamicBody);
		wall = (PolygonShape) getBody().createFixture(s ,1000).getShape();
	}

	@Override
	protected void initActions() {
		Dammageable b = (Dammageable) createBehavior(new Dammageable());
		b.setValues(50, 0); //rock solid .... a bit too solid!
		createBehavior(new WallTAG());
		createBehavior(new AllyTag());
		TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.barricade);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(h <= height){
			h+=speed*dTime/1000;
			wall.setAsBox(w, h);
			setmScale(w/width,h/height);
		}else{
			if(w <= width){
				w +=speed*dTime/1000;
				wall.setAsBox(w, h);
				setmScale(w/width,h/height);
			}
		}
	}

	private void setmScale(float f, float g) {
		setmScale(new Vector2(f,g));
	}
}
