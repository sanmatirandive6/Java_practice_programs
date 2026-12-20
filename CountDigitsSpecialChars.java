import java.util.*;

public class Main {
    public static void main(String[] args) {
      String str="tes34y@tr&tr";
      int digc=0;
      int spc=0;
      for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        if(ch>='0' && ch<='9')
          {
            digc++;
          }
          else if(!(ch>='A' && ch<='Z') && !(ch>='a' && ch<='z')){
            spc++;
          }
      }
      System.out.println("Digits are: "+digc);
      
      System.out.println("Special characters are: "+spc);
    }
}
