
import java.util.Scanner;
public class NewSwitch {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the day : ");
        String day= sc.nextLine();
        
        String result ="";
        
        result=switch(day.toLowerCase()){
          case "sunday"->"10 am";
          case "monday"->"5 am";
          case "tuesday", "wednesday","thusday", "friday","satarday" ->"6 am";
          default ->"Enter a correct Day Name";
        };
        
        System.out.println(result);
        sc.close();

    }
}
