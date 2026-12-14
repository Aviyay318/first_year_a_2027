import java.util.Scanner;

public class EX8 {

    public static void main(String[] args) {
        function37(new int[]{3,1,8,6,5},12);
    }

    //כתבו פונקציה המקבלת מערך של מספרים שלמים וקולטת לתוכו ערכים.
    public static void function33a(int [] array){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
    }

    //כתבו פונקציה המקבלת מערך של מספרים שלמים ומדפיסה את הערכים הזוגיים הקיימים בו.
    public static void function33b(int [] array){
        //% שארית
        for (int i = 0; i < array.length; i++) {
            if (array[i]%2==0){
                System.out.println(array[i]);
            }
        }
    }
    //כתבו פונקציה ראשית היוצרת מערך בגודל 10,
    // ואז ממלאת אותו בערכים ומדפיסה את הערכים הזוגיים בו.
    // בפונקציה זו חובה לזמן את הפונקציות שהגדרתם קודם לכן.

    public static void function33c(){
        int [] array = new int[10];
        function33a(array);
        function33b(array);
    }

    //כתבו פונקציה המקבלת מערך של מספרים שלמים ומספר שלם נוסף.
    // הפונקציה תמלא את המערך בכפולות של המספר הנוסף. לדוגמה,
    // אם המספר הנוסף הוא 7, המערך יתמלא בערכים 7, 14, 21, 28, 35, 42, 49, 56....

    public static void function34a(int [] array , int number){
        for (int i = 0; i < array.length; i++) {
            array[i] = number*(i+1);
        }
    }
    //כתבו פונקציה המקבלת מערך של מספרים שלמים ומדפיסה את תוכנו.
    public static void function34b(int [] array){
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    //כתבו פונקציה ראשית היוצרת מערך בגודל שייקבע על ידי המשתמש.
    // לאחר מכן,
    // היא מבקשת מהמשתמש להכניס מספר נוסף. אז היא מזמנת את הפונקציה שממלאת את המערך שהגדרתם קודם,
    // ולבסוף מדפיסה את תוכן המערך באמצעות הפונקציה שהגדרתם קודם.
    public static void function34c(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter size of array: ");
        int size = scanner.nextInt();
        int [] array = new int[size];

        System.out.println("please enter number: ");
        int number = scanner.nextInt();

        function34a(array ,number);
        function34b(array);
    }
//כתבו פונקציה המקבלת מערך של מספרים שלמים,
// ואז מכפילה ב-3 את כל הערכים הנמצאים במיקומים הזוגיים.

  //[2,3,4,5,6] = >  [6,3,12,5,18]
public static void function35(int [] array){
    for (int i = 0; i < array.length; i+=2) {
        array[i] = array[i] * 3;
    }
}

//הגדרה: מערך עולה הוא מערך של מספרים שלמים שבו כל איבר גדול מקודמו.
//כתבו פונקציה המקבלת מערך ומחזירה תשובה האם מדובר במערך עולה.
//[2,5,6,8,4,3,6,9]
//5,6,8,9,10

    public static boolean function36(int [] array){
        for (int i = 0; i < array.length -1; i++) {
            if (array[i]>array[i+1]){
                return false;
            }
        }
        return true;
    }

    //תרגיל 37:
    //כתבו פונקציה המקבלת מערך של מספרים שלמים array ומספר שלם נוסף number.
    //הפונקציה תחזיר את האינדקס של האיבר שסכום המספרים מתחילת המערך ועד אליו (כולל) גדול מ-number. אם אין כזה – הפונקציה תחזיר 1-.
    //לדוגמה: עבור המערך
    //{3,6,1,8,0,1,5,1,2,2,25} והמספר 12, הערך שיוחזר הוא 3, כיוון ש-3+6+1+8 גדול מ-12.

    public static int function37(int [] array , int  number){
        int index = -1;
        int sum =0;
        for (int i = 0; i < array.length; i++) {
            sum+=array[i];
            if (sum>=number){
                index = i;
                break;
            }
        }
        return index;
    }

    //כתבו פונקציה שמקבלת מערך של מחרוזות ותו נוסף
    // הפונקציה תחזיר את המילה שמכילה הכי הרבה פעמים את התו הנוסף
    //דוגמא : [abc, abbc, accb,aaa,accc,adsc] char = c output=> accc
    public static String mostOfChar(String [] strArray, char c){
        int max = 0;
        String maxWord="";
        for (int i = 0; i < strArray.length; i++) {
           //abc array[0]
            int count = 0;
            for (int j = 0; j < strArray[i].length(); j++) {
                if (strArray[i].charAt(j)==c){
                    count++;
                }
            }
            if (count>max){
                max = count;
                maxWord = strArray[i];
            }
        }
       return maxWord;
    }


    //כתבו פונקציה שמקבלת מערך של מחרווזת ותו נוסף ומחזירה מערך ללא המילים שמכילות את התו הנוסף
    //לדוגמא אם המערך הוא : [abc,bfvg,bg,hgv,bff]  = 5
    //ןהתו הנוסף הוא :v => [abc,bg,bff] =3
    public static String [] removeChar (String [] strArray , char c){
        int count = 0;
        for (int i = 0; i < strArray.length; i++) {
            if (!strArray[i].contains(c+"")){
                count++;
            }
        }
       //2
        String [] resultArray = new String[count];
        int index = 0;

        for (int i = 0; i < strArray.length; i++) {
            if (!strArray[i].contains(c+"")){
                resultArray[index] = strArray[i];
                index++;
            }
        }
        return resultArray;
    }




    //כתבו פונקציה שמקבלת 2 מערכים של מחרוזות
    //ומחזירה את המחרוזת הראשונה ללא כל מחרוזת שהייתה קיימת בראשונה
    //כלומר אם המערך הראשון : [abc, ab,bc,fg,hd]
    //ובעמרך השני : [adf,cvf,ab,ggg,hd]
    //הפונקציה תחזיר את המערך הראשון ללא מחרוזת שקיימת המערך השני כלומר : [abc,bc,fg]
}

