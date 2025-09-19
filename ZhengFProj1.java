
import javax.swing.JOptionPane;

public class ZhengFProj1{
    public static void main(String[] args){
        
        //part 1
        int a, b, sum;
        a = 15;
        b = 2;
        sum = a + b;
        
        int c = 51;
        double d = 21.32;
        double diff = c - d;
        
        double e, f, quo;
        e = 5;
        f = 3.9;
        quo = e/f;
        
        int g, h;
        g = 2;
        h = 3;
        double i = 4;
        double pro = g*h*i;
        
        String F = "Forest";
        String H = "hills";
        String FH = F + H;
        System.out.println(FH);
        
        System.out.println("\"\\/\\/hat\" \n\"up?\"");
        
        int j,k,l;
        j = 2;
        k = 3;
        l = 4;
        System.out.println("" + j + "(" + k + "+" + l + ")");
        
        //part 2
        String input = JOptionPane.showInputDialog("Enter an operation then list of numbers seperated by commas");
        System.out.println(input);
        if(input.length() > 1){
            int len = input.length();
            for (int z = 2; z < len; z++){
                z++;
                int r = Integer.parseInt(input);
                System.out.println(r);
            }
        }
    }
}