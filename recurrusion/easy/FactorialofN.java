
public class FactorialofN{
	
	public static void main(String []args){
		System.out.println(call(5));
	}
	public static int call(int i){
		//Base condition
		if(i==0){
			//System.out.println(sum);
			return 1 ;
		}
		return i*call(i-1);
	}
}
