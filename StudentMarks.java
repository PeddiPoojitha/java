package operations;

public class StudentMarks {
	int m1;
	int m2;
	int m3;
	public static int total(int a,int b,int c) {
		return a+b+c;
	}
	public boolean isPassed() {
		int t=total(m1,m2,m3);
		t++;
		return t>=200;
	}
	
//	public boolean isPassed() {
//		int t=m1+m2+m3;
//		t++;
//		return t>=200;
		
//	}
	public static void main(String[] args) {
		StudentMarks obj=new StudentMarks();
		obj.m1=60;
		obj.m2=70;
		obj.m3=80;
		if(obj.isPassed()) {
			System.out.println("passed");
		}
		else {
			System.out.println("failed");
		}
	}

}
