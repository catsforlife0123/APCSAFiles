/*
The purpose of this file is to go over/practice the String methods
The following is a partial list of methods defined in the String class:
Methods of the String class
1) public int length()
2) public int indexOf(String anotherString)
3) public char charAt (int index)
4) public String substring(int beginIndex)
5) public String substring(int beginIndex, int endIndex)
There are 2 more methods that you need to know but we will go over them
in the future.
*/
public class LearningStrings
{
    public static void main(String[] args)
    {
        //we will test the String methods on the given String variables below...
        String movie = "K-pop Demon Hunters";
        String str1 = new String("Hello");  //instantiated 
        String str2 = "Please help!!!";     //regular way
        //-----------------------------------------
        /*
        1) public int length()
        returnType: int, whole numer
        methodName: length
        parameters: empty
        Explanation: has empty parentheses
        */
        //Write code that calls the length() method
        int len1 = movie.length(); //len starts at 1
        System.out.println("The length of " + movie + " is " + len1);
        int str1Len = str1.length();
        int str2Len = str2.length();
        System.out.println("The length of " + movie + " is "  + str1Len + "\nThe length of " + movie + " is "  + str2Len);
        //-----------------------------------------
        /*
        2) public int indexOf(String anotherString)
        returnType: int
        methodName: indexOf
        parameters: String anotherString
        Explanation: What is the index of - or where is - 
        */
        //Write code that calls the indexOf() method
        int index1 = movie.indexOf("K");
        System.out.println("The position/index of K in" + movie + " is " + index1);
        int index2 = movie.indexOf("!");
        System.out.println("The position of ! in " + movie + " is " + index2);

        //-----------------------------------------
        /*
        3) public char charAt (int index)
        returnType: char
        methodName: charAt
        parameters: index or a position
        Explanation: returns a character at a given position
        what character is at a certain position
        STARTS COUNTING AT ZERO 
        */
        //Write code that calls the charAt() method
        char c1 = movie.charAt(1);
        System.out.println("The character at position 1 in " + movie + " is " + c1);
        char c2 = movie.charAt(10);
        System.out.println("The character at position 10 in " + movie + " is " + c2);
//      char c3 = movie.charAt(100);
//      System.out.println("The character at position 100 in " + movie + " is " + c3);
        //runtine error, out of range/bounds/index
        //lossy is compile/syntax error
        //-----------------------------------------
        /*
        4) public String substring(int beginIndex)
        returnType: String
        methodName: substring
        parameters: int beginIndex
        Explanation: creating a String from a certain portion of a String
        */
        String s1 = movie.substring(19);
        System.out.println("The substring starting at index 19 in " + movie + " is " + s1);
        //Write code that calls the substring(int) method

        //-----------------------------------------
        /*
        5) public String substring(int beginIndex, int endIndex)
        returnType:String
        methodName:substring
        parameters:int beginIndex, int endIndex
        Explanation: returns a newly cut string. starting at a begin index and up to
        NOT INCLUDING THE END INDEX
        */
        //Write code that calls the substring(int,int) method
        String s2 = movie.substring(6,12);
        System.out.println("The subtring from index 6 to a character before 12 in " + movie + " is " + s2);
        
        String s3 = movie.substring(12,19);
        System.out.println("The substring from index 12 and ending at 19 in " + movie + " is " + s3);
    
        int index3 = str2.indexOf("h");
        int index4 = str2.indexOf("!");
        String s4 = str2.substring(index3, index4+1);
        System.out.println(s4);
        
        String s5 = str2.substring(str2.indexOf("h"), str2.indexOf("!")+1);
        System.out.println(s5);
    }
}