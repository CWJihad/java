public class StringMethods {
    public static void main(String[] args) {
//        // A String is immutable = never changed
//        String name = "Jihad is a SoftWare Engineer";
//        System.out.println(name);
//
//        //System.out.println(name.length());
//        int value = name.length();
//        System.out.println(value);
//
//        // All uppercase character will convert by lowercase
//        System.out.println(name.toLowerCase());
//        String lCase = name.toLowerCase();
//        System.out.println(lCase);
//
//        // All lowercase character will convert by uppercase
//        System.out.println(name.toUpperCase());
//        String uCase = name.toUpperCase();
//        System.out.println(uCase);
//
//        // All extra spaces will remove from the string line
//        String nonTrim = "        Jihad       ";
//        System.out.println("Before trim"+nonTrim);
//        System.out.println("After trim "+nonTrim.trim());
//        String withTrim = nonTrim.trim();
//        System.out.println("By using trim " + withTrim);
//
//        // StringName.substring(index) which number index you will enter that index number is the starting point of that string
//        String nonSub = "Jihad"; // 0J 1i 2h 3a 4d
////        System.out.println(nonSub.substring(1));
//        System.out.println(nonSub.substring(1,5)); // n,n-1 index will be access
//
////         StringName.replace(1character,2character) 1character means which value you want to change and 2character means which value by changed
//        String addName = nonSub.replace('i', 'A');
//        System.out.println("My brother name is: "+addName.substring(1));
        String couch = "Harry";
//        String mind = couch.replace('r','p'); // single quotation for character
//        System.out.println(mind);
//        System.out.println(couch.replace("r","amy")); // Double quotation for multiple character
//        System.out.println(couch.replace("rr","amy")); // Double quotation for multiple character

//        // Started or ended with given value or not. OutPut will be true or false
//        System.out.println(couch.startsWith("Ha"));
//        System.out.println(couch.startsWith("Ji"));
//        System.out.println(couch.endsWith("rry"));
//        System.out.println(couch.endsWith("arr"));

//        System.out.println(couch.charAt(0)); //charAr(indexNumber --> will be the string range) = which value in that index it will return
//        String modifiedName = "Haarryrry";
//        System.out.println(modifiedName.indexOf("rry")); //indexOf(character or multiCharacter --> will available in the string) = at first which number index = given value those index will return
//        System.out.println(modifiedName.indexOf("rry",3)); //indexOf(character,anyNumber or multiCharacter,anyNumber means started that point index --> will available in the string) = at first which number index = given value those index will return
//        System.out.println(modifiedName.lastIndexOf("rry")); //indexOf(character or multiCharacter --> will available in the string) = at last which number index = given value those index will return
//        System.out.println(modifiedName.lastIndexOf("rry",3));

//        System.out.println(couch.equals("Harry"));
//        System.out.println(couch.equals("harry"));

//        System.out.println(couch.equalsIgnoreCase("hArrY"));
//        System.out.println(couch.equalsIgnoreCase("GArrY"));

        //Escape Sequence Character example = "\n" = newLine , "\t" = oneTab , \' or \" = Quote , \\ = \ , \b = backspace , \r = before all remove
        System.out.println("I am escape sequence \" double quote");
        System.out.println("I am escape sequence \\ backslash");
        System.out.println("I am Jihad\b for backspace 'd' was delete");
        System.out.println("I am Jihad\rfor backspace 'd' was delete");


    }
}
