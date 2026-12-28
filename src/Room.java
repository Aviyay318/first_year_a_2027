public class Room {
    private int number;
    private int type;
    private boolean available;



    public int floor(){
        //1223 = > 12
        //801 =>8
        //1500 => 15
        return this.number/100;
    }
    public int closeToElevator(){
        return this.number%100;
    }

    public boolean isAvailable(){
        return this.available;
    }

    public int getType(){
        return this.type;
    }




    public int calculatePrice(){
        int price = 2000;
        if (floor()>10){
            price+=(floor()-10)*100;
        }
        if (closeToElevator()>=0&&closeToElevator()<=4){
            price+=200;
        }
        if (this.type==2){
            price*=1.5;
        } else if (this.type==3) {
            price*=2.5;
        }
        return price;
    }


}


