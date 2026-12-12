class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> dict = new HashMap<>(
            Map.of('(', ')', '{', '}', '[', ']')
        );
        char[] chars = s.toCharArray();

        for (char c : chars){
            // System.out.println(stack);

            if (c != '(' && c != '{' && c != '['){
                if (!stack.isEmpty()){
                    char top = stack.peek();

                    // System.out.printf("top: %c%n", top);
                    // System.out.printf("c %c%n", c);
                    if(dict.get(top) != c && (c == ')' || c == ']' || c == '}')){
                        return false;
                    } else{
                        stack.pop();
                    }
                }else{
                    if (c == ')' || c == ']' || c == '}'){
                        return false;
                    }
                    continue;
                }
                
            } else{
                stack.push(c);
                
            }
        }
        
        if (stack.isEmpty()){
            return true;
        }else{
            return false;
        }
    }
}
