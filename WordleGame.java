public class WordleGame{

	private String secret;
	private int guessesLeft;
	private boolean solved;
	
	public WordleGame(String secret){
		this.secret = secret;
		guessesLeft = 6;
		solved = false;
	}
	
	public int getGuessesLeft(){
		return guessesLeft;
	}
	
	public boolean isOver(){
		if(guessesLeft<1){
			return true;
		} else if (isSolved()){
			return true;
		}
		return false;
	}
	
	public boolean isSolved(){
		return solved;
	}
	
	public String guess(String word){
		String a = "";
		if(isOver()){
			System.out.print("GAME OVER");
			return a;
		}
		
		for(int i = 0; i<word.length();i++){
			if(word.substring(0+i,1+i).equals(secret.substring(0+i,1+i))){
				a+="G";
			} else if(secret.indexOf(word.substring(0+i,1+i))> -1){
				a+="Y";
			} else {
				a+="-";
			}
		}
		
		guessesLeft--;
		
		if(word.equals(secret)){
			solved = true;
		}
		
		return a;
	}
}
