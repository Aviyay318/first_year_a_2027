public class E10 {


    public static void main(String[] args) {
        //תלמיד
        int x = 5;
        Student student1 = new Student("1111","abc",20);
        Student student2 = new Student("2222","dfg",30);


//       student1.printStudent();
//       student2.printStudent();

        System.out.println(student1);



        Book book1 = new Book();
        Book book3 = new Book("book3" , "abc");

        Book book2 = new Book();
        book1.setPages(100);
        int pages = book1.getPages();
        book1.setPages(-1000);

        book2.setPages(250);
        System.out.println(book2.isMorePages(200));

        Book book = book1;
        System.out.println(book.getName());
        book.setPages(300);

        book1.setAuthor("aaa");
        book2.setAuthor("abc");
        book3.setAuthor("aaa");

        Library library1 = new Library("library1");
        System.out.println(library1);
        Book [] books = new Book[5];
        books[0] = book1;
        books[1] = book2;
        books[2] = book3;
        Library library2 = new Library("library2" , books);
        System.out.println(library2);
        library2.printBooks();

        Book book4 = new Book("1234","book4" ,"aaa",400);
        library2.addBook(book4);
        System.out.println("library2 : ");
        System.out.println(library2);
        library2.printBooks();


//        System.out.println("-------------");
//        library2.removeBook(1);
//        System.out.println(library2);
//        library2.printBooks();

        System.out.println("----------------");
        Book[] authorBooks = library2.booksByAuthor("aaa");
        for (int i=0; i<authorBooks.length;i++){
            System.out.println(authorBooks[i]);
        }
    }

}
