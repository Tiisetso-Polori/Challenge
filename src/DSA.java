import java.util.HashMap;
import java.util.Map;

public class DSA {

    public static final Map<String, Integer> numMap = new HashMap<>();
    public static final Map<String, Integer> opMap = new HashMap<>();
    public static final Map<Character, Integer> alphNums = new HashMap<>();
    public static final Map<Character, Character> vowels = new HashMap<>();

    static {
        numMap.put("zero", 0);
        numMap.put("one", 1);
        numMap.put("two", 2);
        numMap.put("three", 3);
        numMap.put("four", 4);
        numMap.put("five", 5);
        numMap.put("six", 6);
        numMap.put("seven", 7);
        numMap.put("eight", 8);
        numMap.put("nine", 9);

        opMap.put("minus", -1);
        opMap.put("plus", 1);

        alphNums.put('A', 1);
        alphNums.put('B', 2);
        alphNums.put('C', 3);
        alphNums.put('D', 4);
        alphNums.put('E', 5);
        alphNums.put('F', 6);
        alphNums.put('G', 7);
        alphNums.put('H', 8);
        alphNums.put('I', 9);
        alphNums.put('J', 10);
        alphNums.put('K', 11);
        alphNums.put('L', 12);
        alphNums.put('M', 13);
        alphNums.put('N', 14);
        alphNums.put('O', 15);
        alphNums.put('P', 16);
        alphNums.put('Q', 17);
        alphNums.put('R', 18);
        alphNums.put('S', 19);
        alphNums.put('T', 20);
        alphNums.put('U', 21);
        alphNums.put('V', 22);
        alphNums.put('W', 23);
        alphNums.put('X', 24);
        alphNums.put('Y', 25);
        alphNums.put('Z', 26);

        vowels.put('a', 'A');
        vowels.put('e', 'E');
        vowels.put('o', 'O');
        vowels.put('i', 'I');
        vowels.put('u', 'U');
    }

    // converts the partition of the input string
    public static String checkBrokenString(String str) {
        StringBuilder x = new StringBuilder();
        StringBuilder curr = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            curr.append(str.charAt(i));
            if (numMap.containsKey(curr.toString())) {
                x.append(numMap.get(curr.toString()));
                curr.setLength(0);
            }
        }
        return x.toString();
    }

    public static String eval(String input) {
        int sum = 0;
        int op = 1;
        StringBuilder currVal = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            currVal.append(input.charAt(i));

            if (currVal.toString().endsWith("plus")) {
                String numberStr = currVal.substring(0, currVal.length() - 4);
                if (!numberStr.isEmpty()) sum += op * Integer.parseInt(checkBrokenString(numberStr));
                currVal.setLength(0);
                op = 1;
            } else if (currVal.toString().endsWith("minus")) {
                String numberStr = currVal.substring(0, currVal.length() - 5);
                if (!numberStr.isEmpty()) sum += op * Integer.parseInt(checkBrokenString(numberStr));
                currVal.setLength(0);
                op = -1;
            }
        }

        if (!currVal.isEmpty()) {
            sum += op * Integer.parseInt(checkBrokenString(currVal.toString()));
        }

        return convertToWords(sum);
    }

    public static String convertToWords(int num) {
        if (num < 0) {
            return "negative" + convertToWords(-num);
        }

        String numStr = String.valueOf(num);
        StringBuilder result = new StringBuilder();
        for (char digit : numStr.toCharArray()) {
            for (Map.Entry<String, Integer> entry : numMap.entrySet()) {
                if (entry.getValue() == Character.getNumericValue(digit)) {
                    result.append(entry.getKey());
                }
            }
        }
        return result.toString();

    }

    public static String StringChallenge(String str) {
        // code goes here
        str = eval(str);

        return str;
    }

    public static void reverseString(char[] s) {
        char swap;
        int n = s.length;
        for (int i = 0; i < n / 2; i++) {
            swap = s[i];
            s[i] = s[n - i - 1];
            s[n - i - 1] = swap;
        }
    }

    public static String reverseStrTwo(String s, int k) {
        int n = s.length() - 1;
        if (n < k) {
            for (int i = 0; i < n; i++) {
                s = s.replace(s.charAt(i), s.charAt(n - i - 1));
            }
        } else if (n < 2 * k) {
            s = reverseStrTwo(s.substring(0, k - 1), k) + s.substring(k, n - k - 1);
        } else if (n >= 2 * k) {
            s = reverseStrTwo(s.substring(0, k - 1), k) + reverseStrTwo(s.substring(k, n - k - 1), k);
        }

        return s;
    }

    public static String toCamelCase(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '_' || s.charAt(i) == '-') {
                out.append(Character.toUpperCase(s.charAt(i + 1)));
                i++;
            } else out.append(s.charAt(i));
        }

        return out.toString();
    }

    // leetCode duplicateCounter - Easy..
    public static int duplicateCounter(String s) {
        Map<Character, Integer> charCounts = new HashMap<>();
        int duplicates = 0;
        char low;
        for (char c : s.toCharArray()) {
            low = Character.toLowerCase(c);
            if (!charCounts.containsKey(low)) {
                charCounts.put(low, 1);
            } else {
                charCounts.replace(low, charCounts.get(low) + 1);
            }
        }

        for (Integer value : charCounts.values()) {
            if (value > 1) duplicates++;
        }

        return duplicates;
    }

    // CodeWars persistence calculator...
    public static int persistence(long n) {
        int counter = 0;
        String number = String.valueOf(n);
        if (number.length() != 1) {
            counter++;
            long prod = 1;
            for (char c : number.toCharArray()) {
                prod *= Character.getNumericValue(c);
            }
            counter += persistence(prod);
        }

        return counter; // your code
    }

    // Code wars String order...
    public static String order(String words) {
        String[] w = words.split(" ");
        StringBuilder output = new StringBuilder();
        String curr;
        for( int i = 0; i < w.length; i++){
            for(char c : w[i].toCharArray()){
                int val = Character.getNumericValue(c)-1;
                if(numMap.containsValue(val) && val < w.length && val != i) {
                    curr = w[val];
                    w[val] = w[i];
                    w[i] = curr;
                }
                else continue;
            }
        }


        for (String s: w) {
            output.append(s);
            output.append(" ");
        }

        return output.toString();
    }

    // leetCode Excel Column Title converter - Easy...
    public static int titleToNumber(String columnTitle) {
        int number = 0;

        for (int i = 0; i < columnTitle.length(); i++) {
            number += (int) (Math.pow(26, columnTitle.length() - i - 1) * alphNums.get(columnTitle.charAt(i)));
        }

        return number;
    }

    // leetCode Vowel reversal - Easy...
    public static String reverseVowels(String s) {
        StringBuilder o = new StringBuilder();
        Map<Integer, Character> places = new HashMap<>();
        // loop through the initial string to find the vowels...
        for(int i=0; i < s.length(); i++){
            if(vowels.containsKey(s.charAt(i)) || vowels.containsValue(s.charAt(i))) {
                places.put(i,s.charAt(i));
            }
        }
        // loop through AGAIN to find where to place the vowels...
        for(int i=0;i < s.length(); i++){
            if(vowels.containsKey(s.charAt(i)) || vowels.containsValue(s.charAt(i))) {
                o.append(places.get(s.length()-i-1));
            }
            else o.append(s.charAt(i));
        }



        return o.toString();
    }

}
