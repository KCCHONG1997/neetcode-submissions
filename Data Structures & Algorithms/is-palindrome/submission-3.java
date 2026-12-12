class Solution {
    public boolean isPalindrome(String s) {
        char c[] = s.toCharArray();

        int l = c.length;
        int i = 0;
        int j = l-1;
        System.out.printf("l: %d%n", l);
        for (int count = 0; count < l; count++){
            System.out.printf("index i: %d, char: %c%n", i, c[i]);
            System.out.printf("index j: %d, char: %c%n", j, c[j]);

            boolean isiLetter = (c[i] >= 'a' && c[i] <= 'z') || (c[i] >= 'A' && c[i] <= 'Z') || (c[i] >= '0' && c[i] <= '9');
            boolean isjLetter = (c[j] >= 'a' && c[j] <= 'z') || (c[j] >= 'A' && c[j] <= 'Z') || (c[j] >= '0' && c[j] <= '9');

            if (i>j){
                break;
            }
            if (!isiLetter){
                i=i+1;
                continue;
            }
            if (!isjLetter){
                j=j-1;
                continue;
            }
            if (Character.toLowerCase(c[i]) != Character.toLowerCase(c[j])){
                return false;
            }
            if (i==j){
                return true;
            }
            i = i + 1;
            j = j - 1;
        }

        return true;
    }
}
