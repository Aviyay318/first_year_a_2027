public class Book {
  private String name;
  private String barcode;
  private String author;
  private int pages;



//
    public Book(){}

    public Book(String barcode,String name,String author,int pages){
    this.barcode = barcode;
    this.name = name;
    this.author = author;
    this.pages = pages;
    }
    public Book(String barcode,String name,String author){
     this.barcode = barcode;
     this.name = name;
     this.author = author;
    }
    public Book(String name,String author){
     this.name = name;
     this.author = author;
    }

    //getters
    //מקבלת את הערך
public String getName(){
        return this.name;
}
public String getBarcode(){
        return this.barcode;
}
public String getAuthor(){
        return this.author;
}

    public int getPages(){
      return this.pages;
  }

    //setters
//השמה . הכנסה של ערך מחוץ למחלקה
  public void setPages(int pages){
     if (pages>=0){
         this.pages = pages;
     }
  }
    public void setName(String name){
        this.name = name;
    }

    public void setBarcode(String barcode){
        this.barcode = barcode;
    }

    public void setAuthor(String author){
        this.author = author;
    }




    //מתודה שמקבלת כמות עמודים ומחזירה תשובה חיובית אם לספר הנוכחי יש יותר עמודים
    public boolean isMorePages(int pages){
        if (this.pages > pages){
            return true;
        }
        return false;
    }

    //פונקציה שמקבלת תו ומחזירה תשובה חיובית אם שם הספר מתחיל בתו הזה
    public boolean isStartWith(char c){
        if (this.name.charAt(0) == c){
            return true;
        }
        return false;
    }

    public String toString(){
        return "barcode: " + this.barcode + " , name: "
                + this.name + " , pages: "+ this.pages + " , author: " + this.author;
    }
}
