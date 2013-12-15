package game.behavior.score;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.Array;

import engine.ILeaderboard;
import engine.IPlayerScore;
import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineTextures;
import engine.defines.EngineValues;
import engine.message.PlaySound;
import engine.message.PlaySound.Order;
import game.PlayerScore;
import game.SushiController;
import game.constants.Constants;
import game.constants.Sounds;
import game.levels.Scenario;

public abstract class ScoreGUI extends LayoutBehavior{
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
	int cnt = 0;
	int time = 0;
	private Array<IPlayerScore> scores;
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
			index.setFontScale(0.5f);
			name = new Label("",s);
			name.setFontScale(0.5f);
			score = new Label("",s);
			score.setFontScale(0.5f);
			time = new Label("",s);
			time.setFontScale(0.5f);
			combo = new Label("",s);
			combo.setFontScale(0.5f);
			wave = new Label("",s);
			wave.setFontScale(0.5f);
			add(index).pad(5).width(32);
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
		SimulationController.initInternetTest();
	}

	@Override
	protected void initGUI() {
		SushiController ss = (SushiController) mSimController;
		ILeaderboard le = ss.getBoard();
		le.submitStat(player.score, player.lvl, player.time, player.maxComboTime,Constants.nbPlayer);
		
		Skin skin = mSimController.getSimulationRenderer().getSkin();
		NinePatchDrawable up = (NinePatchDrawable) skin.getDrawable(EngineTextures.defaultBtnUp);
		NinePatchDrawable down = (NinePatchDrawable) skin.getDrawable(EngineTextures.defaultBtnDown);
		BitmapFont fnt = skin.getFont(EngineValues.font);

		fnt.setScale(0.5f);
		
		TextButtonStyle st = new TextButton.TextButtonStyle(up,down,up, fnt);
		
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		
		if(!Constants.hard)
			scoreLabel = new Label("000" + " pts. No score for you, easy player!" ,s);
		else
			scoreLabel = new Label(player.score + " pts.",s);
		name = new Label("_ _ _",s);
		end = new Label("The last of the Lonestars has fallen.\n Vegan will now thrive...",s);
		end2 = new Label("Or be killed by frenzied mecharrots, their sensors are quite buggy!",s);
		end2.setFontScale(0.5f);
		end.setAlignment(Align.center);
		end2.setAlignment(Align.center);
		layout.setPosition(0,0);	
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
		Table score = new Table();
		score.add(scoreLabel).center();
		if(SimulationController.isMobileDevice()) {
			score.add(name).pad(20).center().pad(20);
			layout.add(score).colspan(1).right();
		}
		else {
			score.add(name).pad(20).center();
			layout.add(score).colspan(1).center();
		}
		layout.row();
		
		Table b = new Table();
		b.add(valid);
		b.add(reset);
		layout.add(b).colspan(1);
		layout.row().pad(20);
		
		layout.add(t).colspan(1);
		layout.row();

		layout.add(end);
		layout.row();

		layout.add(end2);
		layout.row().pad(5);
		
		layout.add(restart);
		
		// stop music
		mSimController.sendMessage(new PlaySound(Sounds.breakALeg, -1, true, false, Order.stop));
	}

	private boolean inserted = false;
	private int myRank = 11;
	private boolean submited = false;
	protected float timeToListen = 1000f;
	int nbchar = 3;
	char nameArr[] = new char[nbchar];

	@Override
	protected void updateGUI(float dt) {
		if(cnt >= nbchar){
			reset.setVisible(true);
			if(Constants.hard)
				valid.setVisible(true);
		}else{
			reset.setVisible(false);
			valid.setVisible(false);
		}
		
		Character c = mSimController.getInputs().getGlobal().consumeKey();
		if(c != null && isAccepted(c)  && cnt < nbchar && timeToListen  < 0){
			nameArr[cnt] = c;
			cnt++;
		}else{
			timeToListen-=dt;
		}
		
		//Backspace
		if(!submited && Gdx.input.isKeyPressed(Keys.BACKSPACE) && cnt > 0){
			cnt--;
			nameArr[cnt] = '_';
		}

		//Insert score in array when retrieved
		SushiController s = (SushiController) mSimController;
		ILeaderboard l = s.getBoard();
		if(!inserted){
			scores = l.getScores();
			if( scores != null ) {
				inserted = true;
				int ind = 0;
				for (IPlayerScore p : scores) {
					int i = p.getScore();
					if(player.score > i)
						break;
					ind++;
				}
				myRank = ind;
				scores.insert(ind,player);
			}
		}
		
		//Score retrieved , show them!
		if(scores != null){
			int i = 0;
			for(IPlayerScore p : scores){
				if(i >= nbline)
					break;
				scoreRow row = scoreTable.get(i);
				row.index.setText("#"+(i+1)+":");
				row.score.setText(""+p.getScore());
				row.name.setText(p.getName());
				row.time.setText(getTimeString(p.getTime()));
				row.wave.setText(p.getLvl()+"");
				row.combo.setText(getTimeString(p.getMaxComboTime()));
				i++;
			}
			if(myRank < nbline)
				scoreTable.get(myRank).setColor(Color.RED);
		}

		//display blinking char
		if(cnt < nbchar+1){
			time += dt;
			String n = "";
			for(int i = 0 ; i < cnt;i++)
				n+=nameArr[i]+" ";
			if(cnt < nbchar){
				if(((time/100)&2) == 0){
					n+="_ ";
				}else{
					n+="  ";
				}
				for(int i = cnt+1;i < nbchar;i++){
					n+="_ ";
				}
			}
			name.setText(n);
		}
		
		//valid button
		if(submited){
			valid.remove();
			reset.remove();
		}else{
			if(valid.isPressed() && cnt >= nbchar){
				submited = true;
				s.getBoard().submitScore(mSimController.leaderBoardName()+"-"+Constants.nbPlayer,player);	
			}
			if(reset.isPressed()){
				cnt = 0;
				nameArr[0] = '_';
				nameArr[1] = '_';
				nameArr[2] = '_';
			}
		}

		if(restart.isPressed()){
			if(!submited)
				s.getBoard().submitScore(mSimController.leaderBoardName()+"-"+Constants.nbPlayer, player);	

			submited = true;
			mEntity.destroy();
			Scenario.reset();
			mSimController.switchScene("Scenario", true);
}
	}

	private String getTimeString(int time) {
		int h = time/3600;
		time -= h*3600;
		int m = (int) (time/60f);
		time -= m*60;
		int s = time;
		String hh = ""+h;
		String mm = ""+m;
		String ss = ""+s;
		if(h < 10)
			hh = "0"+h;
		if(m < 10)
			mm = "0"+m;
		if(s < 10)
			ss = "0"+s;
		return hh+":"+mm+":"+ss;
	}	protected boolean isAccepted(Character c) {
		return Character.isLetterOrDigit(c) || c.equals(' ');
	}


}
