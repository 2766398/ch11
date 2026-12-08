public class Duration{

	private int hours, minutes, seconds, totalSeconds;
	
	public Duration(int hours, int minutes, int seconds){
		this.hours = minutes/60 + hours;
		this.minutes = minutes%60 + seconds/60;
		this.seconds = seconds%60;
		totalSeconds = hours*3600 + minutes*60 + seconds;
	}
	
	public Duration(int totalSeconds){
		this.totalSeconds = totalSeconds;
		hours = totalSeconds/3600;
		minutes = (totalSeconds%3600)/60;
		seconds = (totalSeconds%3600)%60;
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSeconds(){
		return seconds;
	}
	
	public int getTotalSeconds(){
		return totalSeconds;
	}
	
	public void increment(int secs){
		totalSeconds += secs;
		hours = totalSeconds/3600;
		minutes = (totalSeconds%3600)/60;
		seconds = (totalSeconds%3600)%60;
	}
	
	public Duration add(Duration other){
		return(new Duration(this.getTotalSeconds() + other.getTotalSeconds()));
	}
	
	public boolean equals(Duration other){
		return(this.getTotalSeconds() == other.getTotalSeconds());
	}
	
	private static String twoDigits(int n){
		if(n/10>0){
			return(Integer.toString(n));
		} else {
			return("0" + Integer.toString(n));
		}
	}
	
	public String toString(){
		return(hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds));
	}
}
