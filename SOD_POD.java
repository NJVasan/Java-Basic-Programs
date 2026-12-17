import java.util.*;
public class SOD_POD {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int a = sc.nextInt();
		int count = 0;
		int pro = 1;
		while(a>0) {
			int b = a%10;
			count = count+b;
			pro = pro*b;
			a  = a/10;
			
		}
		System.out.println("Sum :"+count);
		System.out.println("Product :"+pro);
		

	}

}
