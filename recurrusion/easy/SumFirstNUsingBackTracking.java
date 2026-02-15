
public class SumFirstNUsingBackTracking{
	
	public static void main(String []args){
		call(1,5,0);
	}
	public static void call(int i, int n, int sum){
		//Base condition
		if(i>n){
			System.out.println(sum);
			return;
		}
		call(i+1,n,sum+i);
	}
}
