package operations;

public class SumProductCheck {
	
	public static boolean checkSumVsProduct(int a,int b) {
		int sum=a++ + b++;
		int product=a*b;
		return sum>product;
		
	}
	public static void main(String args[]) {
		int a=5;
		int b=3;
		boolean result= checkSumVsProduct(a,b);
		System.out.println(result);
	
		
	}

}
