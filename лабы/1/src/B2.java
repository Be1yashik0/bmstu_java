import java.util.Scanner;
public class B2 {
    private static void inputArray(int arr[],int size,Scanner in){
        for (int i = 0; i< size; i++){
            System.out.print("element"+i+"=");
            arr[i]= in.nextInt();
        }
    }
    private static int maxElement(int numsArr[], int size){
        int maxEl=numsArr[0];
        for (int i=1;i<size;i++){
            if (numsArr[i]>maxEl){
                maxEl=numsArr[i];
            }
        }
        return maxEl;
    }
    private static int minElement(int numsArr[], int size){
        int minEl =numsArr[0];
        for (int i=1;i<size;i++){
            if (numsArr[i]< minEl){
                minEl =numsArr[i];
            }
        }
        return minEl;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("input size array: ");
        int size = in.nextInt();
        int numsArr[]=new int[size];
        inputArray(numsArr,size,in);
        int mxEl=maxElement(numsArr,size);
        int mnEl=minElement(numsArr,size);
        System.out.println(mxEl-mnEl);

        in.close();
    }
}