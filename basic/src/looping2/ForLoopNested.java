package looping2;

public class ForLoopNested {
    //method yg dipakai untuk menampilkan baris dan kolom
    public String getGrid(int n) {
        //agar string lebih efisien
        StringBuilder result = new StringBuilder();

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                //Menambahkan teks ke StringBuilder
                result.append("Row " + i + " Col " + j);
               
                // menambahkan newline kecuali di baris terakhir
                if (!(i == n && j == n)) {
                    result.append("\n");
                }
            }
        }
        //mengubah hasil akhir jadi String biasa untuk dikembalikan
        return result.toString();
    }
}
