package game;

import com.badlogic.gdx.utils.Array;

public class Ammo {

	public AmmoType getType() {
		return type;
	}

	public enum AmmoType {Bullet,Energy,Oil,Shell,Rocket, Consumable};


	AmmoType type;
	int capacity;
	int maxLoader;
	int current = 0;
	Array<Integer> loaders;
	float power;

	public Ammo(AmmoType type,int capacity,int max) {
		this.type= type;
		this.capacity = capacity;
		this.maxLoader = max;
		loaders = new Array<Integer>();
		current = capacity;
	}

	public void nextCharger(){
		if(loaders.size > 0){
			current = loaders.removeIndex(0);
		}
	}

	public int getAmmo(){
		return current;
	}

	public boolean isEmpty(){
		return current == 0 && loaders.size == 0;
	}

	public void rmAmmo(int nb){
		if(!isEmpty()){
			current -= nb;
			if(current < 0)
				current = 0;
		}
	}

	public void removeCharger(){
		if(!isEmpty()){
			loaders.removeIndex(0);
			nextCharger();
		}
	}

	public boolean addCharger(int n){
		current+=1;
		return true;
	}

	@Override
	public String toString() {
		return type.toString() + " " + getAmmo() + " | " + loaders.size + " / " + maxLoader;
	}

	public int getLoaders() {
		return loaders.size;
	}

	public boolean isFull() {
		
		return loaders.size >= maxLoader;
	}

	public float getAmmoRatio() {
		if(capacity == 0)
			return 1;
		float c = current;
		return c/capacity;
	}

	public int getCapacity() {
		return capacity;
	}
}
