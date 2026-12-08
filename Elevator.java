public class Elevator{

	private int topFloor, currentFloor, floorsTravelled;
	
	public Elevator(int topFloor){
		if(topFloor>=1){
			this.topFloor = topFloor;
			currentFloor = 1;
			floorsTravelled = 0;
		}
	}
	
	public int getCurrentFloor(){
		return currentFloor;
	}
	
	public int getFloorsTravelled(){
		return floorsTravelled;
	}
	
	public boolean goTo(int Floor){
		if((topFloor>=Floor)&&(Floor>0)&&(currentFloor!=Floor)){
			floorsTravelled += Math.abs(currentFloor-Floor);
			currentFloor = Floor;
			return true;
		}
		return false;
	}
	
	public String toString(){
		return("Floor " + currentFloor + " of " + topFloor);
	}
}
