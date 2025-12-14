import java.util.Scanner;

public class S8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        int p=1;
        while(n>0){
            p=(n%10)*p;
            n=n/10;
        }
        System.out.println(p);
    }
}
