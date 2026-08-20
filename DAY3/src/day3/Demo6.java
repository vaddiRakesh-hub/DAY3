package day3;
public class Demo6 extends  Thread {
	public void run() {
		for (int i=0;i<5;i++) {
			System.out.println("method" +i);
		}
	}
	public static void main(String[] args) {
		Demo6 bb=new Demo6();
		bb.start();
		for(int i=0;i<5;i++) {
			System.out.println("main method" +i);
		}
	}
}