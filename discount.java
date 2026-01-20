import java.util.*;
public class discount {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount:");
        int amount=sc.nextInt();
        int finalamount=0;
        if(amount<1000){
            finalamount=amount;
        }
        else if(amount>=1000 &&amount<5000){
            int discount=amount*10/100;
            finalamount=amount-discount;
        }
        else if(amount>=5000&&amount<10000){
            int discount=amount*20/100;
            finalamount=amount-discount;
        }
        else if(amount>=10000){
            int discount=amount*30/100;
            finalamount=amount-discount;
        }
        System.out.println("final amount is:"+finalamount);
    }
    
}
