import java.util.Random;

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
//        int x =5;
//        func(x);
//
//        int [] arr={4,5,8,9};
//
//       int y = function5(arr);
//        System.out.println(y);
//       function4(arr,7);
//       function1(arr);
       int max = function9(7);
        System.out.println();
        System.out.println(max);
    }

    private static void func(int x) {
        x= 99;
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

//    תרגיל 5:
//    כתבו פונקציה שמקבלת שני פרמטרים, שניהם מספרים שלמים.
//    הפונקציה מחזירה מערך של מספרים, בגודל הפרמטר הראשון,
//    כאשר תאי המערך הם מספרים עוקבים, המתחילים בערך של הפרמטר השני.
//    לדוגמה, אם הפרמטרים המועברים הם 6 ו-4,
//    אזי המערך שנוצר ייראה כך: {4,5,6,7,8,9}.

    public static int [] function4(int num1 ,int num2){
        int [] arr = new int[num1];
        for (int i=0;i<arr.length;i++){
            arr[i] = num2; // arr[i] = num2+i
            num2++;
        }
        return arr;
     }

//    כתבו פונקציה שמקבלת מערך של מספרים שלמים כפרמטר
//    ומחזירה את סכום הערכים שבכל התאים במערך.

public static int function6(int [] arr){
        int sum = 0;
        for (int i=0;i< arr.length;i++){
            sum+=arr[i];
        }
        return sum;
}

//    תרגיל 7:
//    כתבו פונקציה שמקבלת כפרמטר מערך של מספרים שלמים
//    ומדפיסה על המסך את המספר הגבוה ביותר במערך.
//
//            [2,4,5,8,7,6] => יודפס 8

    public static void function7(int [] arr){
      int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("The biggest number in the array = " + max);
    }

    public static int function8(int [] arr){
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
     return max;
    }
//    תרגיל 4:
//    כתבו פונקציה המקבלת מערך של מספרים שלמים ומספר שלם נוסף number,
//    וממלאת את המערך במספרים שלמים אקראיים עד number.

    //number = 7;
    //[1,5,6,4,3,7]
    public static void function4(int [] arr ,int number){
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(number+1);
        }
    }
//    תרגיל 9:
//    כתבו פונקציה שמקבלת מספר שלם size, ואז מבצעת את הפעולות הבאות:
//            -יוצרת מערך של מספרים בגודל size
//-ממלאת את המערך במספרים אקראיים עד 100
//            -מדפיסה את תוכן המערך
//-מחזירה את המספר הגבוה ביותר באותו מערך

    public static int function9(int size){
        //            -יוצרת מערך של מספרים בגודל size
       //-ממלאת את המערך במספרים אקראיים עד 100
        int [] array = new int[size];
        function4(array , 100);
        //-מדפיסה את תוכן המערך
        function1(array);
        //-מחזירה את המספר הגבוה ביותר באותו מערך
        int max = function8(array);  //return function8(array)
        return max;
    }
//
//    תרגיל 10:
//    כתבו פונקציה שמקבלת שני פרמטרים: הראשון הוא מערך של מספרים, והשני הוא מספר שלם נוסף,
//    ומחזירה כמה פעמים מופיע המספר הנוסף במערך.
//    לדוגמה, אם המערך הוא {1,5,9,5}, והמספר הנוסף הוא 5,
//    הערך המוחזר יהיה 2, כיוון שהמספר 5 מופיע פעמיים במערך.

    public static int function10(int [] arr ,int num){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==num){
                count++;
            }
        }
        return count;
    }

//    תרגיל 11:
//    כתבו פונקציה שמקבלת שני פרמטרים: הראשון הוא מערך של מספרים, והשני הוא מספר שלם נוסף,
//    ומחזירה מערך חדש, שבו המספר הנוסף אינו מופיע.
//    לדוגמה, אם המערך הוא {1,5,9,5},
//    והמספר הנוסף הוא 5, המערך החדש ייראה כך: {1,9}.


    public static int [] function11(int [] array ,int number){
        int count = function10(array ,number);
        int size = array.length - count;
        int [] newArray = new int[size]; //[0,0]
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i]!=number){
                newArray[index] = array[i];
                index++;
            }
        }
        return newArray;
    }
    public static void function11Two(int [] array ,int number){
        int count = function10(array ,number);
        int size = array.length - count;
        int [] newArray = new int[size]; //[0,0]
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i]!=number){
                newArray[index] = array[i];
                index++;
            }
        }
    array = newArray;
    }

//    תרגיל 12:
//    כתבו פונקציה שמקבלת מספר שלם size ואז מבצעת את הפעולות הבאות:
//            -יוצרת מערך של מספרים בגודל size
//-ממלאת את המערך במספרים אקראיים עד size * 10
//            -מדפיסה את תוכן המערך
//-יוצרת מערך חדש שבו המספר הנפוץ ביותר אינו נמצא
//-מדפיסה את המערך החדש

    public static void function12(int size){
    //    -יוצרת מערך של מספרים בגודל size
        int [] array = new int [size];
        //-ממלאת את המערך במספרים אקראיים עד size * 10
     function4(array , size*10);
        //            -מדפיסה את תוכן המערך
        function1(array);
        //-יוצרת מערך חדש שבו המספר הנפוץ ביותר אינו נמצא
      int maxNumber = theMostCommonNumberInArray(array);
      array = function11(array ,maxNumber);
        //-מדפיסה את המערך החדש
        function1(array);
    }

    //[1,2,5,4,1,2,5,47,8,9,1,1,4,5,6,8,91,11,4,7,5,3,8,1,1,1,1,1,1]

    //פונקציה שמקבלת מערך ומחזירה את המספר הנפוץ ביותר
    public static int theMostCommonNumberInArray(int [] arr){
        int max = 0;
        int maxNumber = -1;
        for (int i = 0; i < arr.length; i++) {
            int amount = function10(arr ,arr[i]);
            if (amount > max){
                max = amount;
                maxNumber = arr[i];
            }
        }
        return maxNumber;
    }
//    תרגיל 13:
//    כתבו פונקציה שמקבלת שני מערכים של מספרים שלמים כפרמטרים. הפונקציה תחזיר
//    1 אם סכום איברי המערך הראשון גדול יותר מסכום איברי המערך השני,
//    2 אם סכום איברי המערך השני גדול יותר, ו-0 אם הסכום שווה.

    public static int function13(int [] arr1 ,int [] arr2){
        int sumArr1 = function6(arr1);
        int sumArr2 = function6(arr2);
        if (sumArr1 == sumArr2){
            return 0;
        } else if (sumArr1 > sumArr2) {
            return 1;
        }else {
            return 2;
        }
    }
//    תרגיל 14:
//    כתבו פונקציה המקבלת כפרמטר מספר שלם number ומחזירה מערך של מספרים שלמים,
//    כך שבכל תא במערך תהיה ספרה אחת של number. לדוגמה,
//    אם הערך של number הוא 537, המערך שצריך לחזור ייראה כך: {5,3,7}

public static int [] function14(int number){
        int size = amountOfDigitsInNumber(number);
        int [] array = new int [size];
        for (int i=array.length-1;i>=0;i--){
            array[i] = number%10;
            number/=10;
        }
        return array:
}


    //פונקציה שמקבלת מספר ומחזירה את כמות הספרות במספר
    //58742 = > 5

    public static int amountOfDigitsInNumber(int number){
     int count = 0;
        while (number >0){
            number/=10;  // number = number /10
            count++;
        }
        return count;
    }

//    תרגיל 15:
//    כתבו פונקציה המקבלת כפרמטר מערך של מספרים שלמים, ובודקת האם מדובר במערך פלינדרומי,
//    כלומר מערך שניתן לקרוא אותו מימין לשמאל ומשמאל לימין באותו האופן.
//    לדוגמה, המערך {12,56,71,54,12} הוא מערך פלינדרומי. הפונקציה תחזיר תשובה בוליאנית.

    public static boolean function15(int [] arr){

        for (int i=0 ,j=arr.length-1 ;i<arr.length/2;i++,j--){
                if (arr[i] != arr[j]){
                    return false;
                }
        }
        return true;
    }
}
