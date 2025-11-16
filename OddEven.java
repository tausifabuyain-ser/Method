public class OddEven {


    public static void main(String[] args) {

        Sequence(-27);
        
    }

    public static void Sequence(int n){
        if(n>0){
            for(int i =0;i<=n;i++){
                if(i%2==0){
                    System.out.print(i+",");

                }
                
            }
        }else{
            for(int i =0 ;n<=i;i--){
                if(i%2!=0){
                    System.out.print(i+",");

                }
                
            }
        }
    }
}
