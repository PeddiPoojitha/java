package operations;

public class DifferenceCheck {
	
	public static boolean checkDifference(int x,int y,int z) {
		int result = x - y - z;   
        ++result;                 
        return result > 0;        
    }

    public static void main(String[] args) {

        int x = 10;
        int y = 5;
        int z = 3;

        boolean isPositive = checkDifference(x, y, z);
        System.out.println("difference: " + isPositive);
    }
}