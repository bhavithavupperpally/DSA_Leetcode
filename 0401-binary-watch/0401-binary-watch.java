class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result=new ArrayList<>();
        for(int i=0;i<12;i++)
        {
            for(int j=0;j<60;j++)
            {
                int count=Integer.bitCount(i)+Integer.bitCount(j);
                if(count==turnedOn)
                {
                    String time=i+":";
                    if(j<10)
                    time+="0";
                    time+=j;
                    result.add(time);
                }

            }
        }
        return result;
    }
}