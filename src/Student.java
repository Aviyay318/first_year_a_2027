public class Student {
    private String id;
    private int [] grades;
    private String name;
    private int age;

    public Student(String id, String name,int age){
     this.id = id;
     this.name = name;
     this.age = age;
    }

    //להדפיס
    public void printStudent(){
        System.out.println("id: " + this.id + " , name: "
                + this.name + " ,age: " + this.age);
    }


    public String toString(){
       return  "id: " + this.id + " , name: "
               + this.name + " ,age: " + this.age;
    }


}
