import java.util.Scanner;
public class BiArr{
    public static int[] input(String instr, int size, Scanner in){
        int biArr[]=new int[size];
        char[] charStr=instr.toCharArray();
        for (int i = 0; i< size; i++){

            biArr[i]=Character.getNumericValue(charStr[i]);

        }
        return biArr;
    }
    public static void result(int[] biArr,int[] desArr, boolean[] res, int size,int n){
        for (int i = 0; i< size; i++){
            desArr[i]=0;
            for (int j = 0; j <=i; j++) {
                desArr[i]+= (int) Math.pow(2,(i-j))*biArr[j];
                res[i] = (desArr[i] % n == 0);
            }
        }
    }
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("input number: ");

        String str=in.nextLine();
        int size =str.length();
        int[] biArr= input(str, size,in);
        int[] desArr=new int[size];
        boolean[] res=new boolean[size];

        System.out.print("N=");
        int n=in.nextInt();
        result(biArr,desArr,res,size,n);
        for (int i = 0; i< size; i++){
            System.out.print(desArr[i]+" ");

        }
        System.out.print("\n result:");
        for (int i = 0; i< size; i++){
            System.out.print(res[i]+" ");
        }
        in.close();
    }
}
