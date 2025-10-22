package condition1;

public class DayOfWeek {
    //Method yg dipakai untuk menentukan nama hari
    public String getDayName(int day) {
        String dayName;
        //Menentukan nama hari dengan Switch-Case
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Unknown";
                break;
        }

        return "Day: " + dayName;
    }
}
