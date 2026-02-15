//print name 5 times using recurrsion
public class PrintLinearlyOneToN{
	static int count=1;
	public static void main(String []args){
		call();
	}
	public static void call(){
		//Base condition
		if(count==6){
			return;
		}
		System.out.print(count++);
		call();
	}
}
