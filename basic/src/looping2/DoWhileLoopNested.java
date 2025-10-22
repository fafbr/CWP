package looping2;

public class DoWhileLoopNested {
    //method yg dipakai
    public String getNumberTriangle(int n) {
        if (n <= 0) return "";
        //agar string lebih efisien
        StringBuilder result =new StringBuilder();
        int i = 1;

        do {
            int j = 1;
            do {
                result.append(j);
                j++; //menambahkan / menaikkan nilai j
            } while (j <= n);
            
            //menambahkan baris baru jka belum di baris terakhir
            if (i <= n) {
                result.append("\n");
            }

            i++; //menambahkan / menaikkan nilai i
        } while (i <= n);
        //mengubah hasil akhir jadi String biasa untuk dikembalikan
        return result.toString();
    }
}
