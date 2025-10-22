package array2;

public class Array2D {
    
    // Method untuk menampilkan isi matriks beserta total & rata-rata
    public String getMatrixInfo(int[][] matrix) {
        StringBuilder result = new StringBuilder();
        int total = 0;
        int count = 0;
        
        // menggunakan loop untuk setiap baris
        for (int i = 0; i < matrix.length; i++) {
            result.append("Row ").append(i + 1).append(": ");
            
            // menggunakan Loop untuk setiap kolom
            for(int j = 0; j < matrix[i].length; j++) {
                int val = matrix[i][j];
                total += val;
                count++;
                
                // menambahkan E untuk genap, O untuk ganjil
                if (val % 2 == 0) 
                    result.append(val).append("E ");
                else 
                    result.append(val).append("O "); 
            }
            
            // menambahkan baris baru
            result.append("\n");
        }

        double avg = (count == 0) ? 0 : (double) total / count;
        
        // menambahkan total dan rata-rata
        result.append("Total: ").append(total).append("\n");
        result.append("Average: ").append(avg);

        return result.toString();   
    }
}
