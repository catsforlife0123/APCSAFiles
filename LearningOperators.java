public class LearningOperators{
    public static void main(String[] args){
        
        //exercise 1
        int a, b, c;
        a = 49;
        b = 31;
        c = 10;
        
        double add, sub, mul, div1, div2;
        add = a+c;
        sub = b-c;
        mul = a*c;
        div1 = a/c;
        div2 = b/c;
        
        double math;
        math = c*(b-a);
        System.out.println(math);
        
        //exercise 2
        String color = "purple";
        String food = "cookie";
        String newFood = color+ " " + food;
        String animal = new String ("cat");
        System.out.println("The " + animal + " eats the " + newFood);
        
        //exercise 3
        String r = "Rainbow";
        Double num = 6.0;
        String rNum = r + num;
        System.out.println(rNum);
    }
}