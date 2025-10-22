package looping2;

public class WhileLoopNested {
     //method yg dipakai utnuk membuat lambang bintang
    public String getTriangle(int n) { 
       
        //agar string lebih efisien
        StringBuilder result = new StringBuilder();
        int i = 1;

        while (i <= n) {
            int j = 1;
            while (j <= i) {
                result.append("*");
                j++; //menambahkan / menaikkan nilai j
            }
            //menambahkan baris baru jka belum di baris terakhir
            if (i < n) {
                result.append("\n");
            }
            //menambahkan / menaikkan nilai i
            i++;
        }
        //mengubah hasil akhir jadi String biasa untuk dikembalikan
        return result.toString();
    }
}
