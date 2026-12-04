import java.util.Scanner;

public class PracticeJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      /*  int n = 87654;
        while(n!=0){
            int rem=n%10;
            //task
            System.out.println(rem);
            n=n/10;
        }*/

       /*  int n=123;
        int sum=0;
        while(n!=0){
            int lastDigit=n%10;
            System.out.print(lastDigit);
            sum=sum+lastDigit;
            n=n/10;
            if(n!=0){
                System.out.print("+");
            }
        }
        System.out.println(" = "  +sum);*/

       /* int n = 123;
        int rev = 0;
        while (n != 0) {
            int lastDigit = n % 10;
            rev = rev * 10 + lastDigit;
            n = n / 10;
        }
        System.out.println(rev);

        int n=123;
        int dup=n;
        int rev = 0;
        while (n != 0) {
            int lastDigit = n % 10;
            rev = rev * 10 + lastDigit;
            n = n / 10;
        }
        n=dup;
        System.out.println(rev ==n? "pal" : "not pal");*/

       /* int n = 145;
        int dup = n;
        int sum = 0;
        while (n != 0) {
            int lastD = n % 10;
            int fact = 1;
            for (int i = 1; i <= lastD; i++) {
                fact = fact * i;
            }
            sum = sum + fact;
            n = n / 10;

        }
        System.out.println(dup == sum ? "strong" : "not strong");*/

        int n=5;
        int dup=n;
        int c= 0;
        while(n!=0){
            c++;
            n=n/10;
        }
        n=dup;
        long square = (long) n*n;
        long div =(long)Math.pow(10,c);
        System.out.println(square % div==dup? "auto" : "not auto");


    }
}