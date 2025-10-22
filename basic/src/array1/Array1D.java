package array1;

public class Array1D {
    // Method untuk menampilkan nilai array dan total jumlahnya
    public String getArrayInfo(int[] array) {
        int sum = 0;
        StringBuilder result = new StringBuilder();

        //iterasi semua nilai array
        for (int i = 0; i < array.length; i++) {
            result.append(array[i]);
            if (i < array.length - 1) result.append(" ");
            sum += array[i];
        }

        //menambahkan baris jumlah
        result.append("\nSum: ").append(sum);

        return result.toString();
    }
}
