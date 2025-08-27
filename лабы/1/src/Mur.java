import java.util.Scanner;

public class Mur {
    //    public static void strWithTire(int num){
//        String res="";
//        String strNum=Integer.toString(num);
//        for (int i=0; i<strNum.length(); i++){
//            char figure=strNum.charAt(i);
//            int cfigure = (int) figure;
//            if (cfigure %2!=0){
//                if (i==0 || i==strNum.length()-1){
//                    res+=figure+"-";
//                }else {
//                    res+="-"+figure+"-";
//                }
//            }else {
//                res += figure;
//            }
//        }
//        System.out.println(res);
//    }
    public static String strWithTire(int num) {
        String res = "";
        if (num % 10 % 2 != 0) {
            res = "-" + (num % 10) + res;
        } else {
            res = (num % 10) + res;
        }
        num /= 10;
        while (num != 0) {
            int cifra = num % 10;
            if (cifra % 2 != 0) {
                if (num / 10 == 0) {
                    res = (cifra) + "-" + res;
                } else {
                    res = "-" + (cifra) + "-" + res;
                }
            } else {
                res = Integer.toString(cifra) + res;
            }
            num /= 10;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("input number: ");
        int num = in.nextInt();
        String res = strWithTire(num);
        System.out.println(res);
        in.close();
    }
}
