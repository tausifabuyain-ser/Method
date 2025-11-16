

public class ArraySum {

    public static void main(String[] args) {
        int[] Num = {3,5,7,4,12,43,65};

        int Value = SumArray(Num);

        System.out.println("The sum will be "+ Value);
        
    }

    public static int SumArray(int[] arr){

        int sum =0;

        for(int i =0; i < arr.length;i++){

            sum= sum+arr[i];

        }


        return sum;

    }
    
}
