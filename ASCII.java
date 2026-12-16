import java.util.*;
public class ASCII {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	char x;
	System.out.print("Enter Value :");
	x = sc.nextLine().charAt(0);
	if(((x>=96)&&(x<=122))||((x>=65)&&(x<=90))) {
		System.out.println("Alphabet");
		
	}
	else if (x==32) {
		System.out.println("Blank space");
	}
	else if ((x>=48)&&(x<=57)) {
		System.out.println("Integer");
	}
	else {
		System.out.println("Special character");
	}
	

	}

}
