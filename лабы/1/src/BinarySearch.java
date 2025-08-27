import java.util.Arrays;
import java.util.Scanner;
public class BinarySearch {
    private static void input(int[] arr,int size,Scanner in){
        for (int i = 0; i< size; i++){
            System.out.print("arr["+i+"]=");
            arr[i]=in.nextInt();
        }
        Arrays.sort(arr);
    }
    private static void output(int[] arr,int size,int tag){
        for (int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        if (tag==-1){

            System.out.println("\n -1");
        }
        else {
            System.out.println("\nelem:"+arr[tag]+" index:"+tag);
        }
    }
    private static int  binar(int[] arr,int size,int n){
        int imax=size-1;
        int imin=0;
        while (imax>=imin){
            int imid = imin+(imax-imin)/2;
            if (arr[imid]==n){
                return imid;
            }
            else if (arr[imid]<n) {
                imin=imid+1;
            } else if (arr[imid]>n) {
                imax=imid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("size arr:");
        int size =in.nextInt();
        int[] arr = new int[size];
        input(arr,size,in);
//        Arrays.sort(arr);
        System.out.print("searched element:");
        int fnd =in.nextInt();
        int tag = binar(arr,size,fnd);
        output(arr,size,tag);
        in.close();
    }
}

