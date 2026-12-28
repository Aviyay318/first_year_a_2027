import javax.swing.*;

public class User {
private String firstName;
private String lastName;
private int age;
private int imagesCount;
private int videosCount;
private User[] following;
private User[] followers;


public boolean isValidName(){
    boolean isValidName = false;
//    אסור שיהיו מספרים בשם הפרטי
//    של המשתמש ובשם המשפחה של המשתמש (כל תו אחר – מותר).
    if (!hasDigit(this.firstName)&&!hasDigit(this.lastName)){
        isValidName = true;
    }
return isValidName;
}
private boolean hasDigit(String str){
        boolean hasDigit = false;
        for (int i = 0; i < str.length(); i++) {
            if ("0123456789".contains(str.charAt(i)+"")){
                hasDigit = true;
                break;
            }
        }
        return hasDigit;
    }
    private boolean hasDigit2(String str){
        boolean hasDigit = false;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))){
                hasDigit = true;
                break;
            }
        }
        return hasDigit;
    }


//    על מנת שמשתמש יוגדר משתמש VIP, עליו לעמוד בתנאים הבאים:
//            -שם המשתמש שלו תקין
//-העלה לפחות 10 תמונות
//-העלה לפחות 10 סרטונים
//-יש לו לפחות 10 עוקבים עם שם משתמש תקין
//    הוסיפו את המתודה boolean isVip() המחזירה תשובה – האם המשתמש מוגדר VIP.


    public boolean isVip(){
        boolean isVip = false;
        if (isValidName()){ //==true
            if (this.imagesCount>=10 && this.videosCount>=10){
                if (amountOfFollowersWithValidName() >= 10) {
                    isVip = true;
                }
            }
        }
        return isVip;
    }

    private int amountOfFollowersWithValidName(){
    int count = 0;
        for (int i = 0; i < this.followers.length; i++) {
            if (followers[i].isValidName()){
                count++;
            }
        }
        return count;
    }

    public  int countMutualConnections(){
    int count = 0;
        for (int i = 0; i < this.following.length; i++) {
            String currentFollowingFullName = this.following[i].firstName + this.following[i].lastName;
            for (int j = 0; j < this.followers.length; j++) {
                 String currentFollowersFullName = this.followers[j].firstName + this.followers[j].lastName;
                 if (currentFollowingFullName.equals(currentFollowersFullName)){
                     count++;
                     break;
                 }
            }
        }
        return count;
    }

//    סעיף ה': 
//    משתמש מסוים מוגדר מזויף אם לפחות שלושה מבין התנאים שלהלן מתקיימים:
//            -שם המשתמש שלו אינו תקין
//-לא העלה אף תמונה
//-לא העלה אף סרטון
//-אין לו אף קשר הדדי
//    הוסיפו את המתודה void removeFakeUsers()
//    המתודה מסירה את כל המשתמשים המזויפים מתוך מערך ה-following ומתוך מערך ה-followers.

    public void removeFakeUsers(){
        for (int i = 0; i < this.following.length; i++) {
            removeFollowingFakeUser(this.following[i]);
        }
        for (int i = 0; i < this.followers.length; i++) {
            removeFollowingFakeUser(this.followers[i]);
        }
    }
    
    private void removeFollowingFakeUser(User userToRemove){
    boolean isExist = false;
        for (int i = 0; i < this.following.length; i++) {
            if (this.following[i].isEquals(userToRemove)){
                isExist = true;
                break;
            }
        }
        if (isExist){
            User [] tempArr = new User[this.following.length-1];
            int index = 0;
            for (int i = 0; i < this.following.length; i++) {
                if (!this.following[i].isEquals(userToRemove)){
                   tempArr[index] = this.following[i];
                   index++; 
                }
            }
            this.following = tempArr;
        }
    }
    private void removeFollowersFakeUser(User userToRemove){
        boolean isExist = false;
        for (int i = 0; i < this.followers.length; i++) {
            if (this.followers[i].isEquals(userToRemove)){
                isExist = true;
                break;
            }
        }
        if (isExist){
            User [] tempArr = new User[this.followers.length-1];
            int index = 0;
            for (int i = 0; i < this.followers.length; i++) {
                if (!this.followers[i].isEquals(userToRemove)){
                    tempArr[index] = this.followers[i];
                    index++;
                }
            }
            this.followers = tempArr;
        }
    }
    
    private boolean isFakeUser(User user){
    boolean isFakeUser = false;
    if (!user.isValidName()){
        if (user.imagesCount==0 && user.videosCount==0){
            if (user.countMutualConnections()==0){
                isFakeUser = true;
            }
        }
    }
    return isFakeUser;
    }
    
    
    private boolean isEquals(User user){
        boolean isEquals = false;
    if ((this.firstName+this.lastName).equals(user.firstName+user.lastName)){
        isEquals =  true;
    }
    return isEquals;
    }
}


