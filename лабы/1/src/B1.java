import java.util.Scanner;
public class B1 {
    private static void inputArray(int arr[],int size,Scanner in){
        for (int i = 0; i< size; i++){
            System.out.print("element"+i+"=");
            arr[i]= in.nextInt();
        }
    }
    private static void result(int numsArr[], int size){
        for (int i = size-1; i>=0; i--){
            if (numsArr[i]%2!=0){
                int j=i;
                while (j<size-1 && numsArr[j+1]%2==0){
                    int temp=numsArr[j];
                    numsArr[j]=numsArr[j+1];
                    numsArr[j+1]=temp;
                    j++;
                }
            }

        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("input size array: ");
        int size = in.nextInt();
        int numsArr[]=new int[size];
        inputArray(numsArr,size,in);
        result(numsArr,size);
        for (int i = 0; i< size; i++){
            System.out.print(numsArr[i]+" ");
        }
        in.close();

    }
}
