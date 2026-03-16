import java.util.Scanner;
class Even_odd {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Number :");
        double num = sc.nextInt();
        
        if (num%2==0){
            System.out.print("Number is even");

        }
        
        else {
            System.out.print("Number is odd");

        }
        
    }
}