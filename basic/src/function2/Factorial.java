package function2;

public class Factorial {
    // method rekursif untuk mencari nilai faktorial
    public int factorial(int n) {
        //jika n = 0, maka hasilnya 1
        if (n == 0) {
            return 1;
        }

        //pemanggilan rekursif --> n * (n - 1)!
        return n * factorial(n - 1);
    }
}
