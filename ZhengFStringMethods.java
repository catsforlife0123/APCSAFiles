public class ZhengFStringMethods{
    public static void main(String[] args){
        
        String word = "String";
        char first = word.charAt(0);
        int len = word.length();
        char last = word.charAt(len-1);
        String rest5 = word.substring(len/2-1, len/2+1);
        
        //BeginToEnd
        String rest = word.substring(1, len);
        System.out.println(rest + first);
        
        //EndToBegin
        String rest2 = word.substring(0, len-1);
        System.out.println(last + rest2);
        
        //SwitchBeginEnd
        String rest3 = word.substring(1, len-1);
        System.out.println(last + rest3 + first);
        
        //ExtraEnds
        String rest4 = word.substring(len-2, len);
              
        //MiddleTwo
        if(len%2 == 0)
            System.out.println(rest5);
        char c1 = word.charAt(len/2-1);
        char c2 = word.charAt(len/2);
        System.out.println("" + c1 + c2 );
        
        //right2
        String last2 = word.substring(len-2, len);
        String rest6 = word.substring(0, len-2);
        System.out.println(last2 + rest6);
    }
}