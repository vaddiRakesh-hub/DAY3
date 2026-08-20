package day3;
import java.util.Scanner;
public class Demo4 {
	static void validate(int age) {
		if (age < 18) {
			throw new ArithmeticException("Not Elgible For Voting");
		} else {
			System.out.println("welcome to the voting");
		}
	}
	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			System.out.println("please enter your age ");
			int n = s.nextInt();
			validate(n);
		}
		System.out.println("rest of the code");
	}
}