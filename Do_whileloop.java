import java.util.Scanner;
class Do_whileloop{
    public static void main (String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the week number: ");
        int week= sc.nextInt();
        do { 
            System.out.println("week is : "+week);
            week++;
        }while(week<=4);
     sc.close();
        //do while loop executes at least once even if the while condition is false becouse of the do block. 
    }
}