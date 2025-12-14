import java.util.Scanner;

public class S10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int c=0;
        for(int i=1;i<=100;i++){
            int s=0;
            int n=input.nextInt();
            int m=n;
            while(n>0){
                s=s*10+n%10;
                n=n/10;
            }
            if(m==s){
                c++;
            }
        }
        System.out.println(c);
    }
}
