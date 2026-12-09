class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int num :nums){
            set.add(num);

        }

        int max  = 0 ;

        int cnt = 0 ;

        for(int it : set){

            if(!set.contains(it-1)){

                int num = it ;
                cnt =1 ;
                while(set.contains(num+1)){
                    cnt ++;
                    num++;

                }
                max = Math.max(max,cnt);
                          
           }
        }

        return max ;
        


        
    }
}