public class VendingMachine{
	private String type;
	private int stock, price, credit, tempC;
	
	private static int totalSold = 0;
	
	public VendingMachine(String type, int stock, int price){
		this.type = type;
		this.stock = stock;
		this.price = price;
		credit = 0;
	}
	
	public String toString(){
		return("Chips: " + stock + " left @ " + price + "c, credit " + credit + "c");
	}
	
	public boolean insert(int a){
		if(stock>0){
			credit += a;
			return true;
		}
		return false; 
	}
	
	public static int getTotalSold(){
		return totalSold;
	}
	
	public int getCredit(){
		return credit;
	}
	
	public boolean isSoldOut(){
		return(stock<1);
	}
	
	public int purchase(){
		if(credit<price){
			return -1;
		} else {
			stock--;
			totalSold++;
			tempC = credit-price;
			credit = 0;
			return tempC;
		}
	}
	
	public int cancel(){
		int a = tempC;
		tempC = 0;
		return a;
	}
}

/*	
	behavior:
	print
	getter for total sold, initial 0
	insert does NOT print
	purchase returns -1 after puttingf in 100 OR redurns remaining credit (which is not enough, price is 150)
	credit starts at 0, there are two 100 ihnserts to become 200
	purchase dercreases stock by 1(?) and decrements credit IF enough credit
	credit is always 0 (excess is removed)
	insert is boolean, returns false when outta stock
	cancel returns change
	totalsold is a static variable across all vebnding machines
	cancel -> gives the credit unused. 
*/
	
