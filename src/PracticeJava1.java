import java.util.Scanner;

public class PracticeJava1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      /*  int n=sc.nextInt();
        int count=0;
        int dup=n;
        while(n>0){
            count++;
            n=n/10;
        }
        if(count==10){
            int sum=0;
            while(dup >0){
                int rem=dup%10;
                sum=sum+(rem*count);
                count--;
                dup=dup/10;
            }
            if(sum%11==0) System.out.println("legal ISBN");
            else System.out.println("iilegal ISBN");
        }else{
            System.out.println("IIlegal ISBN");
        }*/

        int a=sc.nextInt();
        int b=sc.nextInt();
        for(int i=Math.min(a,b);i>1;i--){
            if(a%i==0 && b%i==0){
                System.out.println(i);
                break;
        }   }

        //approach 2......................

     /*  int a=sc.nextInt();
        int b=sc.nextInt();
        while(a!=b){
            if(a>b) a=a-b;
            else b=b-a;
        }
        System.out.println(a);*/


      /*  int n=sc.nextInt();
        int sum=0;
        int dup=n;
        while(n!=0){
            int lastDigit=n%10;
            System.out.print(lastDigit);
            sum=sum+lastDigit;
            n=n/10;
            if(n!=0){
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + sum);
        n=dup;
        if(n%sum==0) System.out.print("harshad no.");*/

      /*  int n=sc.nextInt();
        for(int i=1;i<=n;i++)
            if(i*i==n) System.out.println("perfect square");
            else System.out.println("not perfect");*/

       /* int n=sc.nextInt();
        int x= (int) Math.sqrt(n);
        if(x*x==n) System.out.println("perfect");
        else System.out.println("not perfect");*/

     /*   int n = sc.nextInt();
        int sum=0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                System.out.println(i);
                sum=sum+i;
            }

        }*/
      /*  int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<n/2;i++){
            if(n%i==0);
        }
        if(sum>n) System.out.println("abundant");
        else System.out.println(" not abundant");*/





    }
}
