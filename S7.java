public class S7 {
    public static void main(String[] args) {
        long a=0;
        long b=1;
        int d=2;
        long c=0;
        while(d<=50){
            c=a+b;
            a=b;
            b=c;
            d++;
            System.out.println(c);
        }
    }
}
