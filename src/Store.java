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

//    המתודה מקבלת מספר שלם price ומחזירה מערך עם ראשי התיבות שמותיהם של כל הלקוחות שהזמינו משלוח,
//    שעלותו גבוהה מהערך של price.
    public String[] namesClientsWithExpensiveDelivery(int price){
    int count  = 0;
        for (int i = 0; i < this.orders.length; i++) {
            if (getDeliveryPrice(this.orders[i])>price){
                count++;
            }
        }
        String [] names = new String[count];
        int index = 0;
        for (int i = 0; i < this.orders.length; i++) {
            if (getDeliveryPrice(this.orders[i])>price){
                names[index] = this.orders[i].getInitials();
                index++;
            }
        }
        return names;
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


    //פונקציה שמקבלת שם של עיר ומחזירה את המרחק שלה
    public int cityDistanceByName(String cityName){
    int cityDistance = 0;
        for (int i = 0; i < this.cityDeliveries.length; i++) {
            String currentCityName = this.cityDeliveries[i].getCityName();
            if (currentCityName.equals(cityName)){
                cityDistance = this.cityDeliveries[i].getCityDistance();
            }
        }
        return cityDistance;
    }

    // פונקציה שמחשבת עלות משלוח הזמנה
    public double getDeliveryPrice(Order order){

            int cityDistance = cityDistanceByName(order.getCityName());
            double price = cityDistance * 4.5;
            price= price/getAmountOfCityDelivery(order.getCityName());
            //משלוח דחוף
            if (order.getDeliveryTime()<=12){
                if ((price+50) > (price*1.1)){
                    price+=50;
                }else{
                    price*=1.1;
                }
            }
return price;
    }
}
