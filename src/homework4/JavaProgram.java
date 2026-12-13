package homework4;

public class JavaProgram {
    public static void main(String[] args) {
        String text = "   Java Programming is AWESOME    ";

//        Remove spaces from the beginning and end.
//                Print the length of the String.
//                Convert the String to uppercase.
//        Convert the String to lowercase.
//                Replace "Java" with "Python".
//                Check whether the String contains "Programming".
//                Check whether the String starts with "Java".
//                Check whether the String ends with "!".
//                Extract "Programming" using substring().
//                Find the position of "is" using indexOf().




        System.out.println(text.trim());
        System.out.println(text.length());
        System.out.println(text.toUpperCase());
        System.out.println(text.toLowerCase());
        System.out.println(text.replace("Java" , "Python"));
        System.out.println(text.contains("Programming"));
        System.out.println(text.startsWith("Java"));
        System.out.println("It returns false because the string starts with spaces ");
        System.out.println(text.endsWith("!"));
        System.out.println(text.substring(8 , 19));
        System.out.println(text.indexOf("is"));

    }
}
