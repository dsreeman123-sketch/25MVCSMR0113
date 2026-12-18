package week1.programs;

public class LCM {
    public static void main(String[] args) {
        int a =  9, b = 10;
        int gcd = GCD(a, b);

        int lcm = (a * b) / gcd;
        System.out.println(lcm);
    }

    static  int GCD(int a, int b) {
        while (b !=0){
            int temp = b;
            b = a % b;
            a = temp;

        }
        return  a;

    }


}
