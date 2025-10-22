package looping1;

public class ForLoop {
    //method yg dipakai untuk menghitung jumlah bilangan 1 sampai dengan looping for
    public int getNumbersAndSum(int n) {
        int sum = 0;

        //menggunakan for loop
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
