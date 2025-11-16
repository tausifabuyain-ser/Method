public class Fact {
    public static void main(String[] args) {
        int number =7;
       int sum = Factorial(number);
       System.out.println(sum);
        
    }

    public static int Factorial(int n){
        int fact =1;
        for(int i =1; i<=n;i++){
            fact = fact * i;
        }
        return fact;
    }
}
