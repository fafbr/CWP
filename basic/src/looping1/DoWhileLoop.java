package looping1;

public class DoWhileLoop {
    //Method untuk menghitung jumlah bilangan ganjil sampai n dengan do while
    public int getOddNumbersAndSum(int n) {
        int i = 1;
        int sum = 0;

        //Jika n <= 0 maka langsung menghasilkan 0
        if (n <= 0) return 0;
        
        //Menggunakan do while 
        do {
            sum += i;
            i += 2;
        } while(i <= n);

        return sum;
    }
}
