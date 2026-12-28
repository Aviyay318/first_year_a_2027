public class Hotel {
    private String name;
    private Room[] rooms;


    public String getName(){
        return this.name;
    }

    public Room [] getBudgetRooms(int type, int budget){
//        הם פנויים
//        -הם מסוג type
//        -העלות שלהם לא עולה על price.
int count = 0;
        for (int i = 0; i < this.rooms.length; i++) {
            if (this.rooms[i].isAvailable()){
                if (this.rooms[i].getType()==type){
                    if (this.rooms[i].calculatePrice()<=budget){
                        count++;
                    }
                }
            }
        }

        Room [] budgetRoom = new Room[count];
        int index  = 0;
        for (int i = 0; i < this.rooms.length; i++) {
            if (this.rooms[i].isAvailable()){
                if (this.rooms[i].getType()==type){
                    if (this.rooms[i].calculatePrice()<=budget){
                        budgetRoom[index] = this.rooms[i];
                        index++;
                    }
                }
            }
        }
        return budgetRoom;
    }

    public int income(){
        int income = 0;
        for (int i = 0; i < this.rooms.length; i++) {
            if (!this.rooms[i].isAvailable()){
                income+=this.rooms[i].calculatePrice();
            }
        }
        return income;
    }
}
