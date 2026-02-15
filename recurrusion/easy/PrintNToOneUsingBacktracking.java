
public class PrintNToOneUsingBacktracking{
	
	public static void main(String []args){
		call(1,5);
	}
	public static void call(int i, int n){
		//Base condition
		if(i>5){
			return;
		}
		call(i+1,n);
		System.out.print(i);
	}
}
