import java.util.ArrayList;

public class validParanthesis {

    // Function to generate valid parentheses
    static void valid(int n, ArrayList<String> list, int open, int close, String result) {

        // ✅ Base case:
        // If we used all open and close brackets → valid string formed
        if (open == n && close == n) {
            list.add(result);   // store result
            return;
        }

        // ✅ Choice 1: Add '('
        // Only if we still have remaining '(' to use
        if (open < n) {
            valid(n, list, open + 1, close, result + "(");
        }

        // ✅ Choice 2: Add ')'
        // Only if it won't break validity
        // i.e., closing brackets should never exceed opening
        if (close < open) {
            valid(n, list, open, close + 1, result + ")");
        }
    }

    public static void main(String[] args) {

        int n = 3;

        // List to store all valid combinations
        ArrayList<String> list = new ArrayList<>();

        // Start recursion with 0 open and 0 close
        valid(n, list, 0, 0, "");

        // Print all valid parentheses
        System.out.println(list);
    }
}

