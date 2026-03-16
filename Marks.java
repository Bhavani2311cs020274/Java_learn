import java.util.Scanner;
public class Marks {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter marks: ");
        double num=sc.nextDouble();
        if (100<=num && num>=90){
            System.out.println("Enter correct Marks");

        }
        
        else if (num>100)
            System.out.println("Grad: O");

        
        else if(num>=80){
            System.out.println("Grad: A");
        }
        else if(num>=70){
            System.out.println("Grad: B");
        }
        else if(num>=60){
            System.out.println("Grad: C");
        }
        else if(num>=50){
            System.out.println("Grad: D");
        }
        else if(num>=35)
            System.out.println("Grad: E");
        
        else{
            System.out.println("Grad: F");
            System.out.println("Do hard work");
        }
    }
}