package microsoft.stack;

import java.util.Stack;

public class ValidParenthisString {

    public boolean checkValidString(String s) {
        char arr[] = s.toCharArray();
        int i = 0;
        Stack<Character> stackOne = new Stack();
        Stack<Character> stackTwo = new Stack();
        boolean isValid = true;

        while (i < arr.length) {
            if (arr[i] == ')') {
                if (stackOne.isEmpty() && stackTwo.isEmpty()) {
                    isValid = false;
                    break;
                } else if (!stackOne.isEmpty()) {
                    stackOne.pop();
                } else if (!stackTwo.isEmpty()) {
                    stackTwo.pop();
                }
            } else if (arr[i] == '(') {
                stackOne.push(arr[i]);
            } else {
                stackTwo.push(arr[i]);
            }
            i++;
        }

        if (isValid) {
            if ((stackOne.isEmpty() && stackTwo.isEmpty()) || (stackOne.isEmpty() && !stackTwo.isEmpty())) {
                return isValid;
            } else if (!stackOne.isEmpty() && stackTwo.isEmpty()) {
                return !isValid;
            } else if (!stackOne.isEmpty() && !stackTwo.isEmpty()) {
                if (stackOne.size() > stackTwo.size()) {
                    return !isValid;
                }
            }
        }
        return isValid;
    }
}
