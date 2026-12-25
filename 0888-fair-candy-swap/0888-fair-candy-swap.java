class Solution {
    public int[] fairCandySwap(int[] a, int[] b) {
       int ans[] =new int[2];
       int sumA=0;
       int sumB=0;
       for(int ele:a)
       {
        sumA+=ele;
       }
       HashSet<Integer> s=new HashSet<>();
       for(int ele:b)
       {
        sumB+=ele;
        s.add(ele);
       }
       int diff=(sumB-sumA)/2;
       for(int i=0;i<a.length;i++)
       {
        if(s.contains(a[i]+diff))
        {
            ans[0]=a[i];
            ans[1]=a[i]+diff;
        }
       }
       return ans;
    }
}