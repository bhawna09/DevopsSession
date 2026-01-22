package basicprograms;

public class ReverseString {

    public static void main(String[] args) {

        String input = "Bhawna";
        String output = " ";

        for (int i = 5; i >= 0; i--) {           //reversing a string
            char c1 = input.charAt(i);
            output = output + c1;
        }
        System.out.println(output);
    }
}
