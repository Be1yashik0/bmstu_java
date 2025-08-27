import java.util.Scanner;
public class ReshetoEratosfena {
    private static void createArr(int[] arr,int size){
        for (int i = 0; i< size-1; i++){

            arr[i]=i+2;
        }
    }
    public static void resheto(int[] arr,int size){
        double imax=Math.sqrt(size);
        for (int i=0;i<=imax;i++){
            if (arr[i]==0) continue;
            for (int j=i+1;j<size;j++){
                if (arr[j]==0) continue;
                else if ((arr[j])%arr[i]==0){
                    arr[j]=0;
                }
            }
        }
    }
    public static void output(int[] arr,int size,int n){
        int count=0;
        int i=0;
        while (count<n && i<size){
            if (arr[i]!=0) {
                System.out.print(arr[i] + " ");
                count++;
            }
            i++;
        }
    }
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("N=");
        int n =in.nextInt();
        int size=1000;
        int[] arr=new int[size];
        createArr(arr,size);

        resheto(arr,size);
        output(arr,size,n);
//        System.out.println("\n___________________________\n");
//
//        int blyaCount=0;
//        for (int i=2;i<=size;i++){
//            int count=0;
//            double mur=Math.sqrt(i);
//            for (int j=1;j<=mur;j++){
//                if (i%j==0) {
//                    count++;
//                }
//            }
//            if (count==1){
//                if(blyaCount>=n)break;
//                System.out.print(i+" ");
//                blyaCount++;
//            }
//
//        }

    }
}

