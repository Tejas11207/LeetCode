class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length ;

        int i = 0; // tow pointer usee kriya 

        int j = i+1; // i  = 0; 
                        // j =1 ;
                        // indexxes 


        while (j<n){

            // j = i elements hai  toh bss  
            // j ko aage kro 
            if(nums[j] == nums[i]){

                j++;

            }else{
                // nhi toh 
                // i ko aage kro 
                i++;

                // i elements ko j kro 
                nums[i]= nums[j];

                // then j ko aage kro 
                j++;

            }


        }   
        // reutrn kro i +1 elemntss 
        // not j kyunki 
        // i and j else case me equal hain and then there is no scope  and remove the duplicate element and then its i +1 accteess the case 
        return i+1;

    }
}