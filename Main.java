import java.util.*;
class Main {
    static int fact(int n) {
        if(n==0) return 1;
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), t=n, s=0, r=0, c=0, a=0;

        while(t>0) {
            int d=t%10;
            s+=d;
            r=r*10+d;
            a+=d*d*d;
            c++;
            t/=10;
        }
        System.out.println("Sum: "+s);
        System.out.println("Reverse: "+r);
        System.out.println("Count: "+c);
        System.out.println("Palindrome: "+(n==r?"Yes":"No"));
        System.out.println("Armstrong: "+(n==a?"Yes":"No"));

        int p=1;
        for(int i=2;i<n;i++)
            if(n%i==0) p=0;

        System.out.println("Prime: "+(n>1&&p==1?"Yes":"No"));
        System.out.println("Factorial: "+fact(s));
    }
}
