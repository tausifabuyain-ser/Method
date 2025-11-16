public class method {

    public static void main(String[] args) {
        findSpace(10,"circle");
        findSpace(12,"Sphere");

    }

    public static void findSpace(int diameter,String shape){
        double radius = diameter/2;
        double result;

        if(shape.equalsIgnoreCase("circle")){
            result = Math.PI * radius*radius;
            System.out.println("The result is "+ result  );
        }else if(shape.equalsIgnoreCase("Sphere")){

            result = 4/3*Math.PI*radius*radius*radius;
             System.out.println("The result is "+ result  );

        }

    }
    
}
