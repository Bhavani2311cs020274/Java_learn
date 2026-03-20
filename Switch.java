
import java.util.Scanner;
public class Switch {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the day : ");
        String day= sc.nextLine();
        
        switch (day.toLowerCase()){//toLowerCase() is used to convert the input to lowercase so that it can match with the case statements
            case "monday" :
                System.out.println("wake up at 5am");
                break;
            case "tuseday"://case statement for tuesday
                System.out.println("wake up at 6am");
                break;
            case "wednesday":
                System.out.println("wake up at 6:30am");
                break;
            case "thursday" :
            case "friday" :
                System.out.println("wake up at 6am");
                break;
            case "satarday":
                System.out.println("wake up at 5am");
                break;
            case "Sunday":
                System.out.println("wake up at 10am");
                break;
            default ://default case is executed when none of the above cases match the input
                System.out.println("Enter a correct day name");

        }
        sc.close();
    }
}
