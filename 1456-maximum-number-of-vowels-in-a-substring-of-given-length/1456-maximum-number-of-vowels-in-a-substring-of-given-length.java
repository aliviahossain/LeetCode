class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int maxCount=0;
        for(int i=0;i<k;i++)
        {
            if("aeiou".indexOf(s.charAt(i))!=-1)
            {
                count++;
            }}
            maxCount=count;
            for(int j=k;j<s.length();j++)
            {
             if("aeiou".indexOf(s.charAt(j))!=-1)
            {
                count++;
            }
            if("aeiou".indexOf(s.charAt(j-k))!=-1)
            {
                count--;
            } 
            maxCount=Math.max(maxCount,count);  
            }
            return maxCount;
        }
    }