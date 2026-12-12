import java.util.Scanner;
public class discount {
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter amount=");
        int amount=sc.nextInt();
        System.out.print("press (1) for premimum membership or press (2) for regualar membership=");
        int mem=sc.nextInt();
        int dis1;
        int dis2;
        int finalAmount;

        if(amount>=5000){
            if(mem==1){
                dis1=amount*20/100;
                finalAmount=amount-dis1;
              System.out.println("you have to pay="+finalAmount);}
            else{
                dis2=amount*10/100;
                finalAmount=amount-dis2;
            System.out.println("you have to pay="+finalAmount);
            }

        }
        else if(50000>amount)
    }
    
}
