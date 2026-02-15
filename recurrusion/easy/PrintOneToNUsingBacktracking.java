//print name 5 times using recurrsion
public class PrintOneToNUsingBacktracking{
	
	public static void main(String []args){
		call(5,5);
	}
	public static void call(int i, int n){
		//Base condition
		if(i<1){
			return;
		}
		call(i-1,n);
		System.out.print(i);
	}
}
