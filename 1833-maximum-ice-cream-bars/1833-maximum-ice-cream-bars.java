class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int icecreamsCount=0;
        Arrays.sort(costs);
        for(int i: costs)
        {
            if(i <= coins)
            {
                icecreamsCount++;
                coins -= i;
            }
        }
        return icecreamsCount;
    }
}