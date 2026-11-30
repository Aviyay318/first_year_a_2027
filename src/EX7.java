public class EX7 {

    public static void main(String[] args) {
//        String str = "abc ho deg jdnvjn";
//        System.out.println(str.length());
//        //גישה לת ספציפי לפי מיקום
//        System.out.println(str.charAt(0));
//
//        //מעבר על המחרוזת
//        for (int i=0; i<str.length();i++){
//            System.out.print(str.charAt(i) + ",");
//        }
//        int index = str.indexOf("de");
//        String str2 = str.substring(4,7);
//        System.out.println(str.substring(4));
//        //replace
//        String str3 = "i go to work i go to work";
//        str3 = str3.replace("work" , "home");
//        System.out.println(str3);
//        str3 = str3.replaceFirst("i","we");
//        System.out.println(str3);
//        if (str3.equals(str2)){
//
//        }
//        System.out.println(str3.contains(str2));

      //  System.out.println(function8("9712504730464"));
        System.out.println(function15("kkk"));
        String result = function15("b fvhb  fvnjfnv");
        System.out.println(result);
    }
//
//    תרגיל 8:
//    ניתן לכתוב מספר טלפון סלולרי ישראלי
//    באופן תקין במספר צורות: עם הסימן מקף (-)
//    אחרי הקידומת ובלעדיו, עם קידומת בינלאומית ובלעדיה.
//    לדוגמה, כל הפורמטים הבאים הם צורות של אותו מספר:
//            1.	0504730464
//            2.	050-4730464
//            3.	972504730464
//    כתבו פונקציה המקבלת מחרוזת כלשהי כפרמטר קלט,
//    ובודקת האם המספר הוא מאחד הפורמטים שצוינו מעלה.
//    אם לא, הפונקציה מחזירה מחרוזת ריקה.
//    אם כן, הפונקציה מנרמלת את המספר לפורמט מספר 2.
//    קלט לדוגמה יכול להיות 0501234567,-> פלט : 050-1234567
//            972501234567, - > 050-1234567
//    או 050-1234567. בכל אחד מהמקרים הנ"ל, הערך המוחזר צריך להיות 050-1234567.
//            8880502548796 -> פלט ""

    public static String function8(String phoneNumber){
//            1.	0504730464 -> 10
//            2.	050-4730464 -> 11
//            3.	972504730464 -> 12
        if (phoneNumber.length()>=10 && phoneNumber.length()<=12){
            //0504730464 -> 10:
            //כל התווים הם ספרות
            //המחרוזת מתחילה ב05
            String tempPhone = phoneNumber;
            if (phoneNumber.length()==11){
                phoneNumber = phoneNumber.replaceFirst("-","");
            }
            if (isAllDigit(phoneNumber)){

            }

            if (phoneNumber.length()==10){
                if (isAllDigit(phoneNumber)){
                    if (phoneNumber.startsWith("05")){
                      //0504730464
                        //050
                        //-
                        //4730464
                        String start = phoneNumber.substring(0,3); //050
                        String end = phoneNumber.substring(3);//4730464
                        phoneNumber = start + "-" +end;
                        //050-4730464
                        return phoneNumber;
                    }
                }
            } else if (phoneNumber.length()==11) {

                //050-4730464 -> 11
                //כל התווים הם ספרות למעט התו הרביעי
                //המחרוזת מתחילה ב05
                //התו הרביעי הוא -
                String start = phoneNumber.substring(0,3);
                //0504730464
//                String tempPhone = phoneNumber.replaceFirst("-","");
//                if (isAllDigit(tempPhone))

                if (isAllDigit(start)){
                    String end = phoneNumber.substring(4);
                    if (isAllDigit(end)){
                        if (phoneNumber.startsWith("05")){
                            if (phoneNumber.charAt(3)=='-'){
                                return phoneNumber;
                            }
                        }
                    }
                }
            }else {


                //972504730464 -> 12
                //כל התווים הם ספרות
                //המחרוזת מתחילה ב9725
//                if (phoneNumber.substring(0,4).equals("9725"))

                if (isAllDigit(phoneNumber)){
                    if (phoneNumber.startsWith("9725")){
                        //972504739724
                        //504730464
                        //0
                        //50
                        //-
                        //4730464
                     // String tempPhone = phoneNumber.substring(3);   //504730464
                        phoneNumber = phoneNumber.replaceFirst("972","");
                        //504730464
                        String start = phoneNumber.charAt(0)+phoneNumber.charAt(1)+"";
                        start = phoneNumber.substring(0,2);
                        String end = phoneNumber.substring(2);
                        phoneNumber = "0" + start + "-" + end ;
                        return phoneNumber;
                    }
                }

            }
        }else {
            return "";
        }
        return "";
    }


    //כתבו פונקציה שמקבלת מחרוזת , ומחזירה תשובה האם כל התווים במחרוזת הם ספרות
    public static boolean isAllDigit(String phone){

        // +""-> המרה מתו למחרוזת
        for (int i=0;i<phone.length();i++){
            if (!"0123456789".contains(phone.charAt(i)+"")){ //'0' = "0"
                return false;
            }
        }
        return true;
    }

   //תרגיל:
   //יש לכתוב פונקציה שמקבלת 2 מחרוזת ובודקת האם ההתחלה של המחרוזת הראשונה שווה לסוף המחרוזת השנייה
    //תחילה המחרוזת הראשונה זה  4 התווים הראשונים
    //סוף המחרוזת השנייה זה 4 התווים האחרונים
//לדוגמא
    //str1 = "abcdhjhjhjjj" , str2 = "jdnvjnfvjabcd" = > output -> true
//str1 = "abcdhjhjhjjj" , str2 = "jdnvjnfvjabctt" = > output -> false


    //String str2 = str.substring(4,7);
//        System.out.println(str.substring(4));
public static boolean function1(String str1 ,String str2){
        if (str1.length()>=4 && str2.length()>=4){
            String startStr1 = str1.substring(0,4);
            String endStr2 = str2.substring(str2.length()-4);
            if (startStr1.equals(endStr2)){
                return true;
            }
        }
        return false;
}


//
//    תרגיל 14:
//    פלינדרום הוא טקסט שקריאתו מימין לשמאל ומשמאל לימין היא זהה.
//    דוגמה לפלינדרום בעברית:
//    רבע הלילה עבר. דוגמה לפלינדרום באנגלית: Race Car.
//    בפלינדרום אנו מתעלמים מרווחים, מתווי פיסוק ומהבדל בין אותיות קטנות לאותיות גדולות באנגלית.
//    כתבו פונקציה המקבלת כפרמטר מחרוזת ומחזירה תשובה בוליאנית באשר לשאלה היא המחרוזת היא פלינדרום.

    //ABCDA                            ABBA


public static boolean function14(String str){
        String reveres="";
        //תמיד המיקום של התו האחרון - הוא אורך המחרוזת פחות 1
        for (int i=str.length()-1; i>=0 ;i--){
            reveres+=str.charAt(i); //revers = revers + str.charAt(i)
        }
        if (reveres.equals(str)){
            return true;
        }
        return false;
}
//
//    תרגיל 15:
//    כתבו פונקציה המקבלת מחרוזת,
//    ומחזירה מחרוזת חדשה המכילה את האות הראשונה בכל מילה במחרוזת המקורית. כמו כן,
//    במחרוזת המוחזרת כל אות יכולה להופיע לכל היותר פעם אחת.
//            לדוגמה:
//    עבור המחרוזת Hello from Java תוחזר המחרוזת HfJ
//    עבור המחרוזת I want it, I got it תוחזר המחרוזת Iwg

    public static String function15(String str){
     //Hello from Java
        //רווח מפריד בין מילה למילה
     //מתי לוקחים תו , מתי משרשרים אותו
        //1) אם זה האות הראשונה במילה (לפניה צריך להיות רווח או שזה המילה הראשונה)
        //* המילה הראשונה זה i=0
        //* עבור שאר המילים לפני התו היה רווח
        //2)רק אם לא לקחתי את התו הזה כבר אני אקח אותו ()
        //*אם התו מוכל במה שלקחנו - הוא כבר קיים
        //3)אותיות גדולות וקטנות
      String firstCharInWords ="";
      if (!str.isEmpty()){ //str.length()>0
          firstCharInWords+=str.charAt(0);
      }
      //I want it, I got it
      for (int i=1;i<str.length();i++){
          String current = str.charAt(i)+"";
          current =current.toUpperCase();

          if (str.charAt(i)!=' ' &&str.charAt(i-1)==' '){
              if (!firstCharInWords.contains(current)){
                  firstCharInWords+=current;
              }
          }
      }
      return firstCharInWords;
    }

//יש לכתוב פונקציה שמקבלת 2 מחרוזת ותו נוסף 
// והיא צריכה להחזיר את אורך המחרוזת שהתו מופיע בה הכי הרבה פעמים
//במידה ומופיע כמות זהה יש להחזיר -1
    //לדוגמא 
    //str1: "abvfbbbsbbbbbb" str2:"mjnjcnbbbjkbb" char ='b' 
    //הפונקציה תחזיר 14
    //abvfbbbsbbbbbb כי במחרוזת 

    public static int function2(String str1,String str2,char myChar){
      int countStr1 = countOfCharInStr(str1,myChar);
      int countStr2 = countOfCharInStr(str2,myChar);
      if (countStr1 > countStr2){
          return str1.length();
      } else if (countStr1 < countStr2) {
          return str2.length();
      }else {
          return -1;
      }
    }


    public static int countOfCharInStr(String str, char myChar){
        int count =0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i)==myChar){
                count++;
            }
        }
        return count;
    }
}
