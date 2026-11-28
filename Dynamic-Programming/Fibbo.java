import java.util.Arrays;

public class Fibbo {

    static int fibo(int num,int[] arr){
        if(num==0 || num==1) return num;
        if(arr[num]!=-1) return arr[num];
        return arr[num]= fibo(num-1,arr) + fibo(num-2,arr);
    }

    public static void main(String[] args) {

        int num = 10;
        int[] arr = new int[num+1];

        Arrays.fill(arr, -1);
        arr[0]=0;
        arr[1]=1;
        System.out.println(fibo(num,arr));

        
    }
}
