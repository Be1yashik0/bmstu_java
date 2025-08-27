import java.util.Scanner;
public class CamelCase {
    private static String camCaseWithSpace(String str){
        String res="";
        for (int i=0;i<str.length();i++){
            char symb =str.charAt(i);
            if ((int) symb >65 && (int) symb <90 && i!=0){
                res+=" "+symb;
            }
            else {
                res+= symb;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("input string:");
        String camCase = in.nextLine();
        String res=camCaseWithSpace(camCase);
        System.out.println(res);
        in.close();
    }
}
