import java.util.Scanner;

public class S9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int p=2;
        while(n>1){
            int x=0;
            while(n%p==0){
                n=n/p;
                x++;
            }
            if(x>0){
                System.out.println(p+"^"+x+"*");
                p++;
            }
        }
    }
}
