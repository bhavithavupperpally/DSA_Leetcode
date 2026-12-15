class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
       long max=piles[0];
        for(int ele:piles)
        {
            max=Math.max(max,ele);
        
        }
        long low=1,high=max;
        while(low<=high)
        {
            long mid=low+(high-low)/2;
           long totalhours=0;
            
            for(int i=0;i<piles.length;i++)
            {
                long hours=piles[i]/mid;
                if(piles[i]%mid!=0)
                hours++;
                totalhours+=hours;
            }
            if(totalhours>h)
            low=mid+1;
            else
            high=mid-1;;
            
            
        }
        return (int)low;

    }
}