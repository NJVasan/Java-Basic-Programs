import java.util.*;
public class Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number :");
		int i = sc.nextInt();
		int num = 2;
		int count = 0;
		while(count<i) {
			int c=0;
			for(int j=1;j<=num;j++) {
				
				if(num%j==0) {
					c++;
				}}
			if(c==2) {
				System.out.print(num+" ");
				count++;
			}
			
			num++;
			
		
		}

	}

}
