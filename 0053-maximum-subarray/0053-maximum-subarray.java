class Solution {
    public int maxSubArray(int[] nums) {

        int n = nums.length;

        int sum  =0 ;

        int maxi =   Integer.MIN_VALUE;


        for (int i = 0; i<n ; i++){

            sum = sum + nums[i];


            if(sum > maxi){

                maxi = sum ;

            }
            // or 
          //  maxi = Math.max(sum,maxi);

          // main chize yeh hie hain ki sum ko wapas zero krna hain if the value is the neg or less then zero 
            if( sum< 0 ){

                sum = 0 ;

            }

        }
        return maxi;
        
    }
}

