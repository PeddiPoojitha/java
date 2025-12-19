package operations;

public class CounterDemo {
	int count;
	public void updateAndPrint() {
		count++;
		System.out.println("countafter:"+count);
		++count;
		System.out.println("countbefore:"+count);
		
		
	}
	public static void main(String[] args) {
		CounterDemo obj=new CounterDemo();
		obj.count=2;
		obj.updateAndPrint();
	}

}
