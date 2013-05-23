package game.behavior;

import java.io.FileNotFoundException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.ILeaderboard;
import game.SimulationControllerSushiTeam;
import game.Textures;

public class ScoreGUI extends LayoutBehavior{
	float score;
	int wave, boss;
	int nbline = 10;
	Array<Label> scoreTable = new Array<Label>();
	Label end ;
	Label end2 ;
	Label name ;
	Label version ; 
	String v = Constants.version;
	Label scoreLabel ;
	Button restart;
	Button valid;
	char nameArr[] = new char[3];
	int cnt = 0;
	int time = 0;
	private Array<String> names;
	private Array<String> scores;
	private TextButton refresh;

	public ScoreGUI(float score,int w,int bossKill){ //TODO Put info somewhere else
		this.score = score;
		this.wave = w;
		this.boss = bossKill;
	}

	@Override
	protected void initGUI() {
		SimulationControllerSushiTeam ss = (SimulationControllerSushiTeam) mSimController;
		ILeaderboard le = ss.getBoard();
		le.submitScore("test", "t e s", (int) score);

		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		if(!Constants.hard)
			scoreLabel = new Label("PONEY" + " pts. No score for you, easy player!" ,s);
		else
			scoreLabel = new Label((int)(score) + " pts.",s);
		name = new Label("_ _ _",s);
		name.setFontScale(3);
		version = new Label("v"+v,s);
		end = new Label("The last of the Lonestars has fallen.\n Vegan will now thrive...",s);
		end2 = new Label("Or be killed by frenzied mecharrots, their sensors are quite buggy!",s);
		end.setFontScale(1f);
		end2.setFontScale(0.5f);
		end.setAlignment(Align.center);
		end2.setAlignment(Align.center);
		layout.add(version);
		layout.row();
		TextureRegionDrawable up = null;
		TextureRegionDrawable down = null;
		try {
			up = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid));
			down = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		for(int i = 0; i < nbline;i++){
			Label l = new Label((i+1)+"",s);
			scoreTable.add(l);
			layout.add(l).align(Align.left);
			layout.row();
			switch(i){
			case 0:
				l.setColor(Color.YELLOW);
				break;
			case 1:
				l.setColor(Color.LIGHT_GRAY);
				break;
			case 2:
				l.setColor(Color.PINK);
				break;
			}
		}	

		layout.setPosition(Constants.viewportw/2, Constants.viewporth/2);	
		TextButtonStyle st = new TextButton.TextButtonStyle(up,down,up);
		st.font = fnt;
		valid = new TextButton("Go", st);
		//		refresh = new TextButton("Refresh",st);
		restart = new TextButton("Restart",st);
		layout.add(scoreLabel);
		layout.row();
		Table t = new Table();

		t.add(name);
		t.add(valid).width(20).height(20);
		layout.add(t);
		layout.row();
		layout.add(end);
		layout.row();
		layout.add(end2);
		layout.row();
		layout.add(restart).width(Constants.screenw/8).height(Constants.screenh/8);
		//layout.add(refresh).width(Constants.screenw/8).height(Constants.screenh/8);

	}
	private boolean inserted = false;
	private int myRank = 11;
	private boolean submited = false;

	@Override
	protected void updateGUI(float dt) {
		if(cnt >= 3){
			restart.setVisible(true);
			if(Constants.hard)
				valid.setVisible(true);
		}else{
			restart.setVisible(false);
			valid.setVisible(false);
		}
		SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
		ILeaderboard l = s.getBoard();
		if(!inserted){
			names = l.getNames();
			scores = l.getScores();
			if( scores != null ) {
				inserted = true;
				int ind = 0;
				for (String string : scores) {
					Float i = Float.parseFloat(string);
					if(score > i)
						break;
					ind++;
				}
				myRank = ind;
				scores.insert(ind, ""+(int)score);
				names.insert(ind, name.getText().toString());
			}
		}

		if(!submited && Gdx.input.isKeyPressed(Keys.BACKSPACE) && cnt > 0){
			cnt--;
			nameArr[cnt] = '_';
		}

		Character c = mSimController.getInputs().getGlobal().consumeKey();
		if(c != null && isAccepted(c)  && cnt < 3 ){
			nameArr[cnt] = c;
			cnt++;
		}
		if(cnt < 4){
			time += dt;
			String n = "";
			for(int i = 0 ; i < cnt;i++)
				n+=nameArr[i]+" ";
			if(cnt < 3){
				if(((time/100)&2) == 0){
					n+="_ ";
				}else{
					n+="  ";
				}
				for(int i = cnt+1;i < 3;i++){
					n+="_ ";
				}
			}
			name.setText(n);
		}

		for(int i = 0;i < nbline;i++) {
			Label lab = scoreTable.get(i);
			String n = "",sc = "";
			if(inserted && names.size > i)
				n = names.get(i);
			if(inserted && scores.size >i){
				sc = scores.get(i);
			}
			lab.setText((i+1)+" : " + n + " " + sc);
		}

		if(inserted){
			names.set(myRank, name.getText().toString());
			if(myRank < nbline){
				scoreTable.get(myRank).setColor(Color.RED);
			}
		}

		//valid button

		if(submited){
			valid.remove();
		}else{
			if(valid.isPressed() && cnt >= 3){
				submited = true;
				s.getBoard().submitScore("test", name.getText().toString(), (int) score);	
			}
		}

		//		if(refresh.isChecked()){
		//			refresh.setChecked(false);
		//			s.getBoard().getLeaderboard("test");
		//		}

		if(restart.isPressed() && cnt >= 3 ){
			if(!submited)
				s.getBoard().submitScore("test", name.getText().toString(), (int) score);	
			submited = true;
			s.removeEntity(mEntity.getId());
			s.restart();
		}
	}

	private boolean isAccepted(Character c) {
		return Character.isLetterOrDigit(c);
	}

}
