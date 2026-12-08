public class Hero{
	
	private String name;
	private int maxHp, power, hp;
	
	public static int total = 0;
	
	public Hero(String name, int maxHp, int power){
		this.name = name;
		this.maxHp = maxHp;
		this.power = power;
		hp=maxHp;
		total++;
	}
	
	public int getHp(){
		return hp;
	}
	
	public int getPower(){
		return power;
	}
	
	public String getName(){
		return name;
	}
	
	public static int getHeroCount(){
		return total;
	}
	
	public boolean isDefeated(){
		return(hp==0);
	}
	
	public void takeDamage(int amount){
		if(hp<=amount){
			hp = 0;
		} else {
			hp -= amount;
		}
	}
	
	public void heal(int amount){
		if(!(isDefeated())){
			if(hp+amount>=maxHp){
				hp = maxHp;
			} else {
				hp += amount;
			}
		}
	}
	
	public boolean attack(Hero target){
		if((target.hp<=0)||(hp<=0)||(target.getName()).equals(name)){
			return false;
		} else {
			target.takeDamage(power);
			return true;
		}
	}
	
	public String toString(){
		if(this.isDefeated()){
			return(name + " [DEFEATED]");
		} else {
			return(name + " [HP " + hp + "/" + maxHp + "]");
		}
	}
}
