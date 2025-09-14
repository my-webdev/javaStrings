package mystr;

public class MyStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("Hello World");
        
        String name = new String("John Doe");
        
        System.out.println("Name: "+name);
        
        //character arrays
        char[] charArray = {'J', 'a', 'v', 'a'};
        String language = new String(charArray);
        System.out.println("Language: "+language);
        
        
        
//Concatenation is the process of joining two or more strings together.
        String s1 = "Hello";
        String s2 = " World";
        String s3 = s1 + s2; // s3 is "Hello World"
        
        System.out.println("s3: "+s3);
        
        //concatenation
        String x1 = "Hello";
        String x2 = x1.concat(" World"); // x2 is "Hello World"
        System.out.println("x2: "+x2);
        
        //string length
        String s = "Java";
        int len = s.length();
        System.out.println("The length of s is: "+len);
        
        //substring
        String w = "programming";
        String sub = w.substring(3);
        System.out.println("substring is: "+sub);
        
        //search in string
        String y = "Hello World";
        int index = y.indexOf("World");
        System.out.println("Show the index: "+index);
        
	}

}
