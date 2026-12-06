public class countAllDigits {

    public static void main(String[] args) {
        int num = 0;
        int n = Math.abs(num);
        int res = 0;
        if (n == 0) res = 1;
        while (n > 0) {
            n = n/10;
            res++;
        }
        System.out.println(res);
    }
}
