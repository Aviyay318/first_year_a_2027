public class Order {
  private  double productsPrice;
  private String addressDelivery;
  private String clientName;
  private int orderDate;
  private int deliveryDate;


public String getCityName(){
    //כתובת ההזמנה מגיעה כמחרוזת, במבנה הבא: {שם רחוב} {מספר בית}, {שם עיר}.
    int index = this.addressDelivery.indexOf(",");
    return this.addressDelivery.substring(index+1);
}


//    public String getCityName(){
//       String [] addressArr = this.addressDelivery.split(",");
//       return addressArr[1];
//    }
}
