package operator;

public class Number {
    // Method yg dipakai untuk mengembalikan hasil operasi
    public String getOperatorResults(int a, int b) {
        //menghitung hasil operasi
        int sum =  a + b;
        int Product =  (a * b);
        boolean isEqual = (a == b);
        boolean logicalAND = (a > 0 && b > 00);
        boolean logicalOR = (a < 0 || b > 0);

        //Membuat output sesuai format
        String results = "Sum: " + sum + "\n"
                        + "Product: " + Product + "\n"
                        + "Is Equal: " + isEqual + "\n"
                        + "Logical AND: " + logicalAND + "\n"
                        + "Logical OR: " + logicalOR;
        
        return results;
    }
}
