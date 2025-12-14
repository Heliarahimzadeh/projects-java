import java.util.Scanner;

public class S6 {
    public static void main(String[] args) {
        int n=0;
        int x=1;
        while(n<50){
            int c=0;
            for(int i=1;i<=x;i++){
                if (x%i==0)
                    c++;
            }
            if (c==2)
                n++;
            x++;
        }
        System.out.println(x-1);
    }
}
