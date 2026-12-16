class Solution {
    public void reverseWords(char[] s) {
        reverseString(s, 0, s.length - 1);

        System.out.println(Arrays.toString(s));

        int i = 0;
        for (int j = 0; j < s.length; j++) {
            if (j == s.length - 1 || (j + 1 <= s.length - 1 && s[j + 1] == ' ')) {
                reverseString(s, i, j);
                i = j + 2;
            }
        }

    }

    void reverseString(char[] str, int s, int e) {
        int l = s;
        int r = e;

        while (l <= r) {
            char lc = str[l];
            char rc = str[r];
            str[l] = rc;
            str[r] = lc;
            l++;
            r--;
        }
    }
}
