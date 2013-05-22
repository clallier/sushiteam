package game.genetics;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.OrderedMap;


public class SkillSetInfo implements Json.Serializable {

	public int mId,sId,bId;

	public SkillSetInfo(){
		super();
	}

	public void init(int mid, int sid,int bid) {
		mId = mid; 
		sId = sid;
		bId = bid;
	}
	
	public void init(SkillSetInfo i) {
		mId = i.mId; 
		sId = i.sId;
		bId = i.bId;
	}

	@Override
	public void write(Json json) {
//		json.writeValue("mId", mId);
//		json.writeValue("sId", sId);
//		json.writeValue("bId", bId);
	}
	
	@Override
	public void read(Json json, OrderedMap<String, Object> jsonData) {
//		mId = ((Float) jsonData.get("mId")).intValue();
//		sId = ((Float) jsonData.get("sId")).intValue();
//		bId = ((Float) jsonData.get("bId")).intValue();
	}
}
