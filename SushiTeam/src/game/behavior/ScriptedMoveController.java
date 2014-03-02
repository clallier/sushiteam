package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.behavior.Behavior;
import engine.message.ShowAnimation;

public class ScriptedMoveController extends Behavior{
	public enum Move {Up,Down,Right,Left,UR,UL,DR,DL};
	public Array<MoveCommand> moves = new Array<MoveCommand>();
	
	public class MoveCommand{
		public Move move;
		public float time;
		
		public MoveCommand(Move move,float t){
			this.move=move;
			this.time = t;
		}
	}
	
	public void addMove(Move m ,float tMillisec){
		if(current == null){
			current = new MoveCommand(m,tMillisec);
		}else
			moves.add(new MoveCommand(m, tMillisec));
	}

	
	
	MoveCommand current;
	private float speed = 1;
	
	@Override
	public void update(float dTime) {
		
		if(current != null){
			applyMove();
			current.time-=dTime;
			if(current.time < 0)
				current = null;
		}else{
			if(moves.size >0)
				current = moves.removeIndex(0);
		}
	}

	private void applyMove() {
		Vector2 v = new Vector2(); 
		switch (current.move) {
		case DL:
			v.x = -.5f;
			v.y = -.5f;
			break;
		case DR:
			v.x = .5f;
			v.y = -.5f;
			break;
		case Down:
			v.x = 0;
			v.y = -1f;
			break;
		case Left:
			v.x = -1f;
			v.y = 0f;
			break;
		case Right:
			v.x = 1f;
			v.y = 0f;
			break;
		case UL:
			v.x = -.5f;
			v.y = .5f;
			break;
		case UR:
			v.x = .5f;
			v.y = .5f;
			break;
		case Up:
			v.x = 0;
			v.y = 1f;
			break;
		}
		mEntity.getBody().setLinearVelocity(v.scl(speed *10));
		if(v.x != 0 || v.y != 0){
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "running",-1));
		}
		else{
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "default",-1));
		}
	}
	
	
}
