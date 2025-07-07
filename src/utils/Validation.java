
package utils;


public class Validation {

    private Validation() {
    }
    public static boolean isValidString(String input){
        return input!=null && !input.trim().isEmpty();
    }
    public static boolean isValidInt(int input, int min, int max){
        return input>=min && input <= max;
    }
    public static boolean isValidAvailability(int input, int min){
        return input>=min ;
    }
}
