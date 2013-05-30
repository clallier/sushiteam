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
import game.PlayerScore;
import game.SimulationControllerSushiTeam;
import game.Textures;

public class ScoreGUI extends LayoutBehavior{
	int nbline = 10;
	Array<scoreRow> scoreTable = new Array<scoreRow>();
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
	private Array<PlayerScore> scores;
	PlayerScore player;
	private TextButton reset;
	
	public class scoreRow extends Table{
		public Label index;
		public Label name;
		public Label wave;
		public Label score;
		public Label time;
		public Label combo;
		
		public scoreRow(int i ,LabelStyle s){
			super();
			setTransform(true);
			index = new Label(i+"",s);
			name = new Label("",s);
			score = new Label("",s);
			time = new Label("",s);
			time.setFontScale(0.5f);
			combo = new Label("",s);
			combo.setFontScale(0.5f);
			wave = new Label("",s);
			add(index).pad(5).width(128);
			add(name).pad(5).width(128);
			add(score).pad(5).width(128);
			add(wave).pad(5).width(128);
			add(time).pad(5).width(128);
			add(combo);
		}
		
		@Override
		public void setColor(Color color) {
			index.setColor(color);
			name.setColor(color);
			score.setColor(color);
			time.setColor(color);
			wave.setColor(color);
			combo.setColor(color);
		}
	}
	
	
	public ScoreGUI(float score,int w,int time,int combo){ //TODO Put info somewhere else
		this.player = new PlayerScore();
		this.player.score = (int) score;
		player.lvl = w;
		player.time = time;
		player.maxComboTime = combo;
	}

	@Override
	protected void initGUI() {
//		SimulationControllerSushiTeam ss = (SimulationControllerSushiTeam) mSimController;
//		ILeaderboard le = ss.getBoard();
//		le.submitScore("test", "t e s", (int) score);

		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		
		if(!Constants.hard)
			scoreLabel = new Label("000" + " pts. No score for you, easy player!" ,s);
		else
			scoreLabel = new Label(player.score + " pts.",s);
		name = new Label("_ _ _",s);
		version = new Label("v"+v,s);
		end = new Label("The last of the Lonestars has fallen.\n Vegan will now thrive...",s);
		end2 = new Label("Or be killed by frenzied mecharrots, their sensors are quite buggy!",s);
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
		layout.setPosition(0,0);	
		TextButtonStyle st = new TextButton.TextButtonStyle(up,down,up);
		st.font = fnt;
		valid = new TextButton("Send", st);
		reset = new TextButton("Reset", st);
		//		refresh = new TextButton("Refresh",st);
		restart = new TextButton("Restart",st);
		Table t = new Table();
		scoreRow legend = new scoreRow(0,s);
		legend.index.setText("#:");
		legend.score.setText("Score");
		legend.time.setText("Time");
		legend.name.setText("Name");
		legend.wave.setText("Wave");
		legend.combo.setText("X50");
		t.add(legend).left();
		t.row();
		for(int i = 0; i < nbline;i++){
			scoreRow row = new scoreRow(i+1, s);
			scoreTable.add(row);
			t.add(row).align(Align.left);
			t.row();
			switch(i){
			case 0:
				row.setColor(Color.YELLOW);
				break;
			case 1:
				row.setColor(Color.LIGHT_GRAY);
				break;
			case 2:
				row.setColor(Color.PINK);
				break;
			}
		}	

		layout.add(t).colspan(2);
		layout.row();
		Table score = new Table();
		score.add(scoreLabel);
		score.add(name).pad(20);
		layout.add(score);
		layout.row();
		Table b = new Table();
		b.add(valid).width(80).height(30);
		b.add(reset).width(80).height(30);
		layout.add(b);
		layout.row();
		layout.add(end);
		layout.row();
		layout.add(end2);
		layout.row();
		layout.add(restart).width(Constants.screenw/7).height(Constants.screenh/7);
		//layout.add(refresh).width(Constants.screenw/8).height(Constants.screenh/8);

	}
	private boolean inserted = false;
	private int myRank = 11;
	private boolean submited = false;
	private float timeToListen = 1000f;

	@Override
	protected void updateGUI(float dt) {
		if(cnt >= 3){
			restart.setVisible(true);
			reset.setVisible(true);
			if(Constants.hard)
				valid.setVisible(true);
		}else{
			restart.setVisible(false);
			reset.setVisible(false);
			valid.setVisible(false);
		}
		//Backspace
		if(!submited && Gdx.input.isKeyPressed(Keys.BACKSPACE) && cnt > 0){
			cnt--;
			nameArr[cnt] = '_';
		}
		
		//Insert score in array when retrieved
		SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
		ILeaderboard l = s.getBoard();
		if(!inserted){
			scores = l.getScores();
			if( scores != null ) {
				inserted = true;
				int ind = 0;
				for (PlayerScore p : scores) {
					int i = p.score;
					if(player.score > i)
						break;
					ind++;
				}
				myRank = ind;
				scores.insert(ind,player);
			}
		}
		//Score retrived , show them!
		if(scores != null){
			int i = 0;
			for(PlayerScore p : scores){
				if(i >= nbline)
					break;
				scoreRow row = scoreTable.get(i);
				row.index.setText("#"+(i+1)+":");
				row.score.setText(""+p.score);
				row.name.setText(p.name);
				row.time.setText(getTimeString(p.time));
				row.wave.setText(p.lvl+"");
				row.combo.setText(getTimeString(p.maxComboTime));
				i++;
			}
			if(myRank < nbline)
				scoreTable.get(myRank).setColor(Color.RED);
		}
		
		//Char array for name
		Character c = mSimController.getInputs().getGlobal().consumeKey();
		if(c != null && isAccepted(c)  && cnt < 3 && timeToListen  < 0){
			nameArr[cnt] = c;
			cnt++;
		}else{
			timeToListen-=dt;
		}
		
		//Name line edit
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
			player.name = name.getText().toString();
		}

		//valid button
		if(submited){
			valid.remove();
			reset.remove();
		}else{
			if(valid.isPressed() && cnt >= 3){
				submited = true;
				s.getBoard().submitScore("test",player);	
			}
			if(reset.isPressed()){
				cnt = 0;
				nameArr[0] = '_';
				nameArr[1] = '_';
				nameArr[2] = '_';
			}
		}

		if(restart.isPressed() && cnt >= 3 ){
			if(!submited)
				s.getBoard().submitScore("test", player);	
			
			submited = true;
			mEntity.destroy();
			s.restart();
		}
	}

	private String getTimeString(int time) {
		int h = time/3600;
		time -= h*3600;
		int m = (int) (time/60f);
		time -= m*60;
		int s = time%60;
		String hh = ""+h;
		String mm = ""+h;
		String ss = ""+h;
		if(h < 10)
			hh = "0"+h;
		if(m < 10)
			mm = "0"+m;
		if(s < 10)
			ss = "0"+s;
		return hh+":"+mm+":"+ss;
	}

	private boolean isAccepted(Character c) {
		return Character.isLetterOrDigit(c) || c.equals(' ');
	}

}
