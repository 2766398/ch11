public class VirtualPet{

	private String Name;
	private int hr, hs;
	
	public VirtualPet(String name){
		Name = name;
		hr = 5;
		hs = 5;
	}
	
	public VirtualPet(String name, int hunger, int happiness){
		Name = name;
		hr = hunger;
		hs = happiness;
	}
	
	public String getName(){
		return Name;
	}
	
	public int getHunger(){
		return hr;
	}
	
	public int getHappiness(){
		return hs;
	}
	
	public void feed(){
		if(hr<=3){
			hr = 0;
		}
		if(hr>3){
			hr -= 3;
		}
	}
	
	public void play(){
		if(hr<=9){
			hr++;
		}
		if(hs>=8){
			hs = 10;
		}
		if(hs<8){
			hs += 2;
		}
	}
	
	public boolean isHappy(){
		return(hs>=7&&hr<=4);
	}
	
	public String toString(){
		return(Name + " (hunger " + hr + " , happiness " + hs + ")");
	}
}
