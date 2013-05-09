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
	int current = 0;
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
			current++;
			if(current >= loaders.size)
				current = 0;
		}
	}

	public int getAmmo(){
		if(isEmpty())
			return 0;
		return loaders.get(current);
	}

	public boolean isEmpty(){
		return loaders.size == 0;
	}

	public void rmAmmo(int nb){
		if(!isEmpty()){
			Integer a = loaders.get(current);
			a -= nb;
			if(a <= 0)
				removeCharger();
			else
				loaders.set(current, a);
		}
	}

	public void removeCharger(){
		if(!isEmpty()){
			loaders.removeIndex(current);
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
