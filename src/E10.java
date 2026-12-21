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
    }

}
