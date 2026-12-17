import java.util.*;
public class Reverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number :");
		int i = sc.nextInt();
		int a =i;
		int rev = 0;
		while(a>0) {
			int r =a%10;
			rev = (rev*10)+r;
			a=a/10;
		}
		System.out.println("Reverse :"+rev);
		if(i==rev) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
			
		
	}

}
