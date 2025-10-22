package looping1;

public class WhileLoop {
    //method yg dipakai untuk menghitung jumlah bilangan genap sampai n dengan looping while
    public int getEvenNumbersAndSum(int n) {
        int i = 2;
        int sum = 0;

        //Menggunakan while
        while (i <= n) {
            sum += i;
            i += 2;
        }
        return sum;
    }
}
