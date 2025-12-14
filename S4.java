import java.util.Scanner;

public class S4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int c=0;
        for(int x = 1; x <=n; x++) {
            if (n % x == 0)
                c++;
            }
        if(c==2)
            System.out.println("YES");
        else
            System.out.println("NO");
        }
    }

