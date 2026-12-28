public class Store {
    private Order [] orders;
    private CityDelivery [] cityDeliveries;

//    סעיף ה':
//    הוסיפו אל המחלקה Store את המתודה
//    String mostExpensiveCityDelivery()
//    המתודה מחזירה את שמה של העיר שעלות המשלוח אליה היא היקרה ביותר.

    //(כל קילומטר מרחק – 4.5 שקלים
public  String mostExpensiveCityDelivery(){
int max = 0;
String mostExpensiveCityDelivery=null;

    for (int i = 0; i < this.cityDeliveries.length; i++) {
        if (this.cityDeliveries[i].getCityDistance()> max){
            max  = this.cityDeliveries[i].getCityDistance();
            mostExpensiveCityDelivery = this.cityDeliveries[i].getCityName();
        }
    }
    return mostExpensiveCityDelivery;
}

public String[] namesClientsWithExpensiveDelivery(int price){
return null;
    }
    //פונקציה שמקבלת שם של עיר ומחזירה כמה משלוחים יש לאותה עיר
    public int getAmountOfCityDelivery(String cityName){
    int count = 0;
        for (int i = 0; i < this.orders.length; i++) {
            String currentCityName = this.orders[i].getCityName();
            if (currentCityName.equals(cityName)){
                count++;
            }
        }
        return count;
    }


    //פונקציה שמחשבת עלות משלוח
    //פונקציה שמחשבת עלות משלוח
}
