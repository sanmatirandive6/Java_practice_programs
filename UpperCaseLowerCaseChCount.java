import java.util.*;

public class Main {
    public static void main(String[] args) {
     //count uppercse and lowercase ketter
     String str="TesTMyLogicewY";
     int upc=0;
     int loc=0;
     for(int i=0;i<str.length();i++){
      // if(str.charAt(i)>='A' && str.charAt(i)<='Z'){
      //   upc++;
      // }else if(str.charAt(i)>='a' && str.charAt(i)<='z'){
      //   loc++;
      // }

      //another method u can use isUpperCase and isLowerCase method
        if(Character.isUpperCase(str.charAt(i))){
          upc++;
        }else if(Character.isLowerCase(str.charAt(i))){
          loc++;
        }

         }

         System.out.println("Upper case characters are: "+upc);
         System.out.println("Lower case charaters are: "+loc);
    }
}
