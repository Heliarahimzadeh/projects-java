import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class S1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int c_32=0;
        int c_16=0;
        int c_8=0;
        int c_1=0;
        int n = input.nextInt();
        if (n >= 32) {
            c_32 = n / 32;
            n = n % 32;
        } else if (n >= 16) {
            c_16 = n / 16;
            n = n % 16;
        } else if (n >= 8) {
            c_8 = n / 8;
            n = n % 8;
        }
        else if (n >= 1) {
            c_1 = n / 1;
            n = n % 1;
        }
        System.out.println("c_32= "+c_32);
        System.out.println("c_16= "+c_16);
        System.out.println("c_8= "+c_8);
        System.out.println("c_1= "+c_1);
    }
}

