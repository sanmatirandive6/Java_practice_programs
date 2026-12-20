import java.util.*;

public class Main {
    public static void main(String[] args) {
      String str="this is testing";
      String newstr="";
      
      for(int i=0;i<str.length();i++){
        if(str.charAt(i)!=' '){
          newstr=newstr+str.charAt(i);
        }
      }
      System.out.println("new str with removed spaces are: "+newstr);
      
      
    }
}
