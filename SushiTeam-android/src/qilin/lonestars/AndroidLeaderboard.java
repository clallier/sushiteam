package qilin.lonestars;

import game.Leaderboard;
import game.constants.Constants;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class AndroidLeaderboard extends Leaderboard {

	@Override
	protected String encode(String content, String encoding) {
		try {
			return URLEncoder.encode(content,encoding);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return "";
	}

	@Override
	public void submitStat(int score, int wave, int time, int combo,int nbp) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String leaderboardName() {
		return Constants.leaderBoardNameMobile;
	}
}
