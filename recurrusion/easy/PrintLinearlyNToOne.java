
public class PrintLinearlyNToOne{
	static int count=5;
	public static void main(String []args){
		call();
	}
	public static void call(){
		//Base condition
		if(count==0){
			return;
		}
		System.out.print(count--);
		call();
	}
}
