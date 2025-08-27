import java.util.Scanner;

public class Last {
    private static void input(int[] arr,int size, Scanner in){
        for (int i=0;i<size;i++){
            System.out.print("arr["+i+"]=");
            arr[i]= in.nextInt();
        }
    }
    private static void res(int[] arr,int size,int n){
        int count=0;
        for(int i=0;i<size-1;i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == n) {
                    System.out.println(i + " " + j+"\n"+arr[i]+" "+arr[j]);
                    count++;
                    break;
                }
            }
            if (count>=1) break;
        }
        if (count==0){
            System.out.println("no items found");
        }
    }
    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        System.out.print("size arr:");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.print("n=");
        int n= in.nextInt();
        input(arr,size,in);
        res(arr,size,n);
        in.close();
    }
}