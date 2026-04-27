public class StringPractice {
    public static void main(String[] args) {
        // Convert a String in LowerCase
        String paragraph = "The Quick Brown Fox Jumps Over The Lazy Dog.";
//        String convertLowercase = paragraph.toLowerCase();
//        System.out.println("The lowercase is: " + convertLowercase);

        // Replace spaces with Underscore
//        String replace = paragraph.replace(" ", "_");
//        System.out.println("The space to underscore: " + replace);

        // Replace A special type name
//        String letter = "Dear <|name|>, Thanks a lot!";
//        letter = letter.replace("<|name|>", "Jihad");
//        System.out.println(letter);

        // Detect double or triple space in the string
//        String myString = "This string contains  double and   triple spaces";
//        System.out.println(myString.indexOf("  "));
//        System.out.println(myString.indexOf("   "));

        // format string by using escape sequence
        String text = "Dear Jihad,\n\tThis Java Course is Nice.\nThanks!";
        System.out.println(text);



    }
}
