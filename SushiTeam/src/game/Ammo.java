package game;

import com.badlogic.gdx.utils.Array;

public class Ammo {

	public AmmoType getType() {
		return type;
	}

	public enum AmmoType {Bullet,Energy,Oil,Shell,Rocket};


	AmmoType type;
	int capacity;
	int maxLoader;
	Array<Integer> loaders;
	float power;

	public Ammo(AmmoType type,int capacity,int max) {
		this.type= type;
		this.capacity = capacity;
		this.maxLoader = max;
		loaders = new Array<Integer>();
		loaders.add(capacity);
	}

	public void nextCharger(){
		if(!isEmpty()){
			loaders.removeIndex(0);
		}
	}

	public int getAmmo(){
		if(isEmpty())
			return 0;
		return loaders.get(0);
	}

	public boolean isEmpty(){
		return loaders.size == 0;
	}

	public void rmAmmo(int nb){
		if(!isEmpty()){
			Integer a = loaders.get(0);
			a -= nb;
			loaders.set(0, a);
		}
	}

	public void removeCharger(){
		if(!isEmpty()){
			loaders.removeIndex(0);
			nextCharger();
		}
	}

	public boolean addCharger(){
		if(loaders.size < maxLoader){
			loaders.add(capacity);
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return type.toString() + " " + getAmmo() + " | " + loaders.size + " / " + maxLoader;
	}

	public int getLoaders() {
		return loaders.size;
	}
}
