import java.util.Scanner;
public class day {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter day in num=");
        int days=sc.nextInt();

        switch(days)
        {
            case 1:
            System.out.print("monday");
            break;
            case 2:
            System.out.print("tuesday");
            break;
            case 3:
            System.out.print("wednesday");
            break;
            case 4:
            System.out.print("thursday");
            break;
            case 5:
            System.out.print("friday");
            break;
            case 6:
            System.out.print("saturday");
            break;
            case 7:
            System.out.print("sunday");
            break;
            default:
                System.out.println("invalid day");
        }
    
    }
    
}
