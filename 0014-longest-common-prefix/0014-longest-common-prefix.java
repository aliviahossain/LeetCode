class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0)
            return "";

        String o = "";

        for (int j = 0; j < strs[0].length(); j++) {

            char a = strs[0].charAt(j);
            boolean match = true;

            for (int i = 1; i < strs.length; i++) {

                if (j >= strs[i].length() || strs[i].charAt(j) != a) {
                    match = false;
                    break;
                }
            }

            if (!match)
                break;

            o += a;
        }

        return o;
    }
}