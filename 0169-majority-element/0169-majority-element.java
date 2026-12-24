class Solution {

    // bayermore algo
    public int majorityElement(int[] nums) {

        int count =0 ;

        int n = nums.length; 


        int cand = 0 ;

        

        for(int i = 0 ; i<n ; i++){

            if(count == 0 ){

                cand = nums[i];

            }

            if(nums[i]== cand){
                count ++;

            }
            else {

                count --;

            }
        }
         return cand ;

        
    }
}


