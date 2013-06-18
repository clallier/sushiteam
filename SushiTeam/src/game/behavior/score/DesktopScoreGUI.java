package game.behavior.score;

public class DesktopScoreGUI extends ScoreGUI {

	public DesktopScoreGUI(float score, int w, int time, int combo) {
		super(score, w, time, combo);
	}


	@Override
	protected void updateGUI(float dt) {
		super.updateGUI(dt);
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
			
			super.setName(n);
		}
	}

}
