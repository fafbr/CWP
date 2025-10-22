package condition2;

public class NestedSwitch {
    //Method untuk menentukan menu yg dipilih
    public String getSelection(int category, int choice) {
        String results;

        //Menentukan apakah yg dipilih menu makanan, atau minuman
        switch (category) {
            case 1:

                //Menentukan minuman yg dipilih
                switch (choice) {
                    case 1:
                        results = category + ", You selected: Tea";
                        break;
                    case 2:
                        results = category + ", You selected: Coffee";
                        break;
                    default:
                        results = category + ", Invalid drink choice";
                        break;
                }
                break;
                
            case 2:
                //Menetukan makanan yg dipilih
                switch (choice) {
                    case 1:
                        results = category + ", You selected: Pizza";
                        break;
                    case 2:
                        results = category + ", You selected: Naspad";
                        break;
                    default:
                        results = category + ", Invalid food choice";
                        break;
                }
                break;

            //Jika bukan memilih kategori makanan maupun minuman    
            default:
                results = category + ", Invalid category"; 
                break;
        }

        return results;
    }
}
    