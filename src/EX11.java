public class EX11 {
    public static void main(String[] args) {

    }

//    סעיף ו':
//    כתבו מחלקה ראשית והוסיפו בה מתודה בעלת החתימה הבאה:
//    String mostProfitable(Hotel[] hotels)
//    המתודה מחזירה שמו שם המלון הרווחי ביותר (זה שההכנסות הנוכחיות שלו הן הגבוהות ביותר).
public static String mostProfitable(Hotel[] hotels){
        int max = 0;
        String maxHotelName = null;
    for (int i = 0; i < hotels.length; i++) {
        if (hotels[i].income()>max){
            max = hotels[i].income();
            maxHotelName = hotels[i].getName();
        }
    }
    return maxHotelName;
}
}
