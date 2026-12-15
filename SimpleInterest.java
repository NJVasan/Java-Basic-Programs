import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Principle Amount :");
        float p = sc.nextFloat();
        
        System.out.print("Enter Rate of Intrest :");
        float r = sc.nextFloat();
        
        System.out.print("Enter Time :");
        float n = sc.nextFloat();
        
        float si = (p * n * r) /100;
        
        System.out.println("Simple Interst = "+ si);
    }
}
