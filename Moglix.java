import java.util.Scanner;
import java.util.Stack;

class Moglix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter String containing '(' or ')'");

        String str = sc.nextLine();

        int n = str.length();

        sc.close();

        //If use enters invalid characters, warn them
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) != '(' && str.charAt(i) != ')') {
                System.out.println("Please Enter Valid Characters in the string");
                return;
            }
        }

        int len =maxValid(str);

        System.out.println("The length of Longest valid Substring is: "+ len);
        
    }

    private static int maxValid(String str) {
        int n = str.length();

        if(n==0){
            return 0;
        }

        Stack<Integer> st = new Stack<>();
        int maxLen = 0;
        st.push(-1);

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - st.peek());
                }
            }
        }
        return maxLen;
    }
}