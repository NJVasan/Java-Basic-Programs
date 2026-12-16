import java.util.*;
public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number:");
		int a = sc.nextInt();
		int prev = 0;
		int next ;
		int curr = 1;
		int i = 0;
		while(i<a) {
			
			System.out.print(" "+prev);

			next = prev + curr;
			prev = curr;
			curr = next;
			i++;
		}

	}

}
