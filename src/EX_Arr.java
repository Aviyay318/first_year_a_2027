public class EX_Arr {


    public static void main(String[] args) {
//        int grade1 = 80;
//        int grade2 = 90;
//        int grade3 = 100;
//        int grade4 = 85;
//         int [] grades = {10,29,80,100};
//         int [] grades2 = new int[50];
//         grades2[0]= 1;
//         grades2[1]= 2;
//        for (int i = 0; i < grades2.length; i++) {
//            grades2[i] = i+1;
//        }
//
//         double [] arr1 = new double[10];
//         arr1[0] =2.5;
//        System.out.println(grades.length);
        int [] arr={4,5,8,9};

       // function1(arr);

       int [] arr2 =  function2(8);
       function1(arr2);
    }

//    תרגיל 1:
//    כתבו פונקציה המקבלת מערך של מספרים שלמים ומדפיסה את תוכנו.
//    המספרים יודפסו בשורה אחת, כאשר הסימן פסיק מפריד בין כל צמד מספרים.

    // [4,5,8,9] => 4,5,8,9
    //תוכן -<arr[i]
    //מיקום-<i
    public static void function1(int [] arr){
     for (int i=0;i<arr.length;i++){
         if (i==arr.length-1){
             System.out.print(arr[i]);
         }else {
             System.out.print(arr[i] + ",");
         }

     }
    }
//    תרגיל 2:
//    כתבו פונקציה המקבלת מספר שלם size,
//    ומחזירה מערך של מספרים שלמים בגודל size.
    //size = 3 = > [3,3,3]
    public static int [] function2(int size){
      int [] arr = new int[size];
      for (int i=0;i<arr.length;i++){
          arr[i] = size;
      }
      return arr;
    }

//    תרגיל 3:
//    כתבו פונקציה המקבלת מספר שלם size ומספר עשרוני value.
//    הפונקציה תחזיר מערך בגודל size, שכל תאיו מכילים את הערך value.
//    לדוגמה, אם הפרמטרים המועברים הם 5 ו-3.2, אזי המערך שנוצר ייראה כך:
//    {3.2,  3.2,  3.2,  3.2,  3.2}


    public static double [] function3(int size , double value){
        double [] arr = new double[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
        }
        return arr;
    }
}
