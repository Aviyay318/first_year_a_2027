public class EX9 {
    public static void main(String[] args) {
     String str = "i love java";
     String [] strArr = str.split(" ");
     //[i, love, java]
     String str2 ="abcabcabjhdjabjkjabjkkab";

     //dab cab cab jhdjab jkjab jkkab (ab)

     //[d,c,c,jhdj,jkj,jkk]

     String [] arr = str2.split("ab");
        //[d,c,c,jhdj,jkj,jkk]


      //סיבוכיות
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        } //O(1)
    }

    //קבוע O(1)
    public static void f1(){
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
    //קבוע O(1)
    public static void f2(int number){
        for (int i = 0; i < 10; i++) {
            System.out.println(number);
        }
    }

    //O(n)
    public static void f3(int number){
        for (int i = 0; i < number; i++) {
            System.out.println(number);
        }
    }

    public static void f4(int number){
        for (int i = 0; i < number; i++) { //number
            for (int j = 0; j < 10; j++) { //number*10
                System.out.println(i); //number*10
            }
        }
    } //O(n*10) => O(n)

    public static void f5(int number){
        for (int i = 0; i < number; i++) { //number
            for (int j = 0; j < number; j++) { //number*number = > number^2
                System.out.println(i); //number*number = > number^2
            }
        }
    } //O(n^2)



    //[0,0,1,5,5]


//    כתבו פונקציה שמקבלת מחרוזת כפרמטר, ומחזירה את המילה הארוכה ביותר בה.
//    במידה ויש יותר ממילה אחת באותו האורך, הפונקציה תחזיר את הראשונה מביניהן.

    //"abc abvfh abbcbcbbc abba babah hahahhaj"
    
    public static String theLongestWord(String str){
        int max = 0;
        String theLongestWord="";
        int count= 0;
        String tempWord="";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i)!=' '){
                count++;
                tempWord+=str.charAt(i);
            }else {
               if (count>max){
                   max = count;
                   theLongestWord = tempWord;
               }
               count = 0;
               tempWord="";
            }
        }
        return theLongestWord;
    }


    public static String theLongestWordWithSplit(String str){
        //"abc abvfh abbcbcbbc abba babah hahahhaj"

        /// arr[0] =abc
        //arr[1] = abvfh
        int max = 0;
        String theLongestWord="";
        String [] array = str.split(" ");
        //[abc, abvfh, abbcbcbbc, abba, babah, hahahhaj]
        for (int i = 0; i < array.length; i++) {
            if (array[i].length() > max){
                max = array[i].length();
                theLongestWord = array[i];
            }
        }
        return theLongestWord;
    }

    //        כתבו פונקציה המקבלת מחרוזת ומערך של תווים,
//        ומחזירה את התו מהמערך שמופיע הכי הרבה פעמים במחרוזת.
//        אם יש שני תווים שמופיעים אותו מספר פעמים,
//        יש להחזיר את הראשון מביניהם שמופיע במערך.
//        יש להתייחס לאותיות גדולות וקטנות באנגלית באותו האופן, כלומר a ו-A ייספרו יחדיו.
//        ניקח כדוגמה את הקלט הבא:
//        המחרוזת: I want it, I got it
//        ומערך התווים שמועבר הוא
//        הערך שיחזור הוא I, שמופיע 4 פעמים במחרוזת, ונמצא לפני T במערך.
    public static char theMostCommonChar(String str ,char [] chArray){
     //I want it, I got it
     //{'I','A','T','C','N'}
     int max = 0;
     char maxChar=chArray[0];
     str= str.toUpperCase();
     //I WANT IT I GOT IT
        for (int i = 0; i < chArray.length; i++) {
            char current = Character.toUpperCase(chArray[i]); //I
            int count = 0;
            for (int j = 0; j <str.length() ; j++) {
                if (current==str.charAt(j)){
                    count++;
                }
            } //4
            if (count > max){ //>=
                max = count;
                maxChar = chArray[i];
            }
        }
      return maxChar;
    }
}
