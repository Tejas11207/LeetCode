class Solution {
    public int missingNumber(int[] nums) {
        
        int  n = nums.length; // length of array pta krii 

        int xor = 0 ;  //  xor varible ko fix krloo 

        for(int x : nums){
                // for each loops se  sarre element ka xor krliya hain then  ussko store kr liya 
            xor = xor ^ x;

        }
        for(int i = 0 ; i<=n ;i++) // loop run kiya hain then sare element ko xor ke liya so element 
        // missing hain voh apne aap miljayega  then usko return krva liya 
        {

            xor = xor ^ i ;

        }

        return xor ;

    }
}

