class Solution {
    public int maxVowels(String s, int k) {
       int left=0,right=0,count=0,maxCount=0;
       for(right=0;right<s.length();right++)
       {
        char receivedChar=s.charAt(right);
        if(receivedChar=='a' || receivedChar=='e'|| receivedChar=='i'|| receivedChar=='o' || receivedChar=='u')
            count++;
        if(right-left+1 >= k)
        {
            maxCount=Math.max(count,maxCount);
            char leftChar=s.charAt(left);
            if(leftChar == 'a' || leftChar == 'e' || leftChar == 'i'|| leftChar == 'o'|| leftChar == 'u')
                count--;
            
            left++;
        }
       } 
       return maxCount;
    }
}