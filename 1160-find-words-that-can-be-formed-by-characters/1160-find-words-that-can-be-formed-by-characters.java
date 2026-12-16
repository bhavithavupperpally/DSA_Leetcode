class Solution {
    public int countCharacters(String[] words, String chars) {
       int sum=0;
        for(String word:words)
        {
                int[] count=new int[26];
                for(char ch:chars.toCharArray())
                {
                    count[ch-'a']++;
                }
                boolean canForm=true;
                for(char ch:word.toCharArray())
                {
                    if(--count[ch-'a']<0)
                    {
                    canForm=false;
                    break;
                    }

                }
                    if(canForm)
                    sum+=word.length();
        }
        return sum;
      
    }
}