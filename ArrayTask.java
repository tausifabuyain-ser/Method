public class ArrayTask{


    public static void FindEvenPos(int [] array ){

       
        System.out.print("The even and possitive num are ");

        for(int i = 0; i<array.length;i++){
            if(array[i] > 0 && array[i]%2 == 0){
                
                
                System.out.print( array[i]+",");
            }
        }

    }
    public static void main(String[] args) {
        
        int []  arrTask ={9,-32,25,4,21,-8,-2,10,42};
        FindEvenPos(arrTask);


    }
}