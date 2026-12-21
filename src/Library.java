public class Library {
    private String name;
    //private String [] booksName;
    private Book [] books;

//שם הספרייה
    public Library(String name){
        this.name = name;
        this.books = new Book[0];
    }
   public Library(String name,Book [] books ) {
        this.name = name;
        this.books = books;
   }


    //מתודה שמחזירה את כמות הספרים בספרייה
    public int amountOfBooks(){
      return this.books.length;
    }

    //להדפיס את כל הספרים בספרייה
    public void printBooks(){
        for (int i = 0; i < this.books.length; i++) {
            System.out.println(this.books[i]);
        }
    }

   public String toString(){
        return "name: " + name + " ,amount of books: " + this.books.length;
   }
}
