//print name 5 times using recurrsion
public class PrintNameFiveTimes{
	static int count=0;
	public static void main(String []args){
		callName();
	}
	public static void callName(){
		//Base condition
		if(count==5){
			return;
		}
		System.out.println("ambika");
		count++;
		callName();
	}
}
