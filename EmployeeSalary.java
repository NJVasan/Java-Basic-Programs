import java.util.Scanner;

class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Basic Salary :");
        double basic = sc.nextDouble();
        
        double hra = basic * 20/100;
        double da = basic * 10/100;
        double gs = basic+hra+da;
        
        System.out.println("Basic Salary : " + basic);
        System.out.println("HRA : "+hra);
        System.out.println("DA : "+da);
        System.out.println("Gross Salary : "+gs);
    }
}