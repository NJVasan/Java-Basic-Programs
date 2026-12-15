import java.util.Scanner;

class CurrencyDenomination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amount: ");
        int amount = sc.nextInt();

        int n;
        n = amount/500;
        System.out.println("500 notes : "+n);
        amount = amount % 500;
        
        n = amount/200;
        System.out.println("200 notes : "+n);
        amount = amount % 200;
        
        n = amount/100;
        System.out.println("100 notes : "+n);
        amount = amount % 100;
        
        n = amount/50;
        System.out.println("50 notes : "+n);
        amount = amount % 50;
        
        n = amount/20;
        System.out.println("20 notes : "+n);
        amount = amount % 20;
        
        n = amount/10;
        System.out.println("10 notes : "+n);
        amount = amount % 10;
        
    }
}