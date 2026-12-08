public class DiceLab{
	public static void main(String[] args){
	
	Die one = new Die();
	Die two = new Die();
	
	int total = 0;
	int count = 0;
	int rolls = 0;
	
	while(count < 1000){
		if(one.roll()+two.roll()==7){
			total++;
		}
		count++;
	}
	
	System.out.println("B1a: " + total + " times for a total of " + ((double)total/10) + "%");

	
	Die t1 = new Die();
	Die t2 = new Die();
	Die t3 = new Die();
	Die t4 = new Die();
	Die t5 = new Die();

	while(!(t1.roll()==t2.roll()&&t2.roll()==t3.roll()&&t3.roll()==t4.roll()&&t4.roll()==t5.roll())){
		rolls++;
	}
	
	int current = t1.getValue();
	System.out.println("B1b: value = " + current + ", " + rolls + " taken");
	
	Die twen = new Die(20);
	Die sixone = new Die();
	Die sixtwo = new Die();
	
	int twentimes = 0;
	int doubletime = 0;
	int rollcount1 = 0;
	int rollcount2 = 0;

	
	while(rollcount1<10000){
		if(twen.roll()>=15){
			twentimes++;
		}
		rollcount1++;
	}
	
	while(rollcount2<10000){
		if(sixone.roll()+sixtwo.roll()>=9){
			doubletime++;
		}
		rollcount2++;
	}
	
	String str = "";
	
	if(doubletime>twentimes){
		str = " therefore a 2d6 roll totaling 9 or more is more likely to occur than a d20 roll of 15 or more.";
	} else {
		str = " therefore a 2d6 roll totaling 9 or more is less likely to occur than a d20 roll of 15 or more.";
	}
		
	System.out.println("B1c: rolls (d20 and 2d6, respectively) = " + twentimes + ", " + doubletime + str);
	}
}
