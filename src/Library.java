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
   public void addBook(Book newBook){
    //בשביל לאוסיף איבר למערך
    //ניצור מערך בגודל של הישן + 1
    Book [] tempBooks = new Book[this.books.length + 1];
    //להעתיק את הערכים מהמערך הישן למערך החדש
       for (int i = 0; i < this.books.length; i++) {
           tempBooks[i] = this.books[i];
       }
       //לאוסיף את האיבר החדש - הספר שקיבלנו למערך החדש
       //לשים אותו במקום האחרון במערך החדש
       //המקום האחרון זה אורך -1
       tempBooks[tempBooks.length-1] = newBook;
       this.books = tempBooks;
    }
    //כתבו מתודה שמקבלת אינדקס (מיקום של ספר) ומסירה אותו מהספרייה
    //[book1 , book2, book3...]
    public void removeBook(int index){
        //לבדוק שקיבלנו אינדקס תקין
        //0 - len - 1
        if (index >= 0 && index<=this.books.length-1){
            //ניצור מערך בגודל len-1
            Book [] tempBooks = new Book[this.books.length-1];

            //להעביר את כל האיברים מהערך הישן למערך החדש
            //חוץ מהיאבר במיקום האינדקס
            int tempIndex = 0;
            for (int i = 0; i < this.books.length; i++) {
                if (i!=index){
                    tempBooks[tempIndex] = this.books[i];
                    tempIndex++;
                }
            }
            //לשים את המערך החדש בתוך הישן
            this.books = tempBooks;

        }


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

    //מתודה שמקבלת שם של סופר ומחזירה את רשימת הספרים של הספרים שכתב הסופר
   public Book [] booksByAuthor(String author){
        int count = 0;
       for (int i = 0; i < this.books.length; i++) {
           if (this.books[i]!=null){
               if (this.books[i].getAuthor().equals(author)){
                   count++;
               }
           }
       }
       Book [] authorBooks = new Book[count];
       int index = 0;
       for (int i = 0; i < this.books.length; i++) {
           if (this.books[i]!=null){
               if (this.books[i].getAuthor().equals(author)){
                  authorBooks[index] = this.books[i];
                  index++;
               }
           }
       }
       return authorBooks;
   }


   public String toString(){
        return "name: " + name + " ,amount of books: " + this.books.length;
   }
}
