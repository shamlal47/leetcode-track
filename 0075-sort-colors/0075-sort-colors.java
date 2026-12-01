class Solution {
    public void sortColors(int[] nums) {
        int one = 0;
        int two = 0;
        int zero = 0;
        for(int n : nums){
            if(n == 0)
            zero++; // count to find the index of zero
            else if(n == 1)
            one++; // count to find the index of one
            else
            two++; // count the index of two
        }
        one  = zero + one ;
        two = one + two ;
        for(int i = 0; i < nums.length;i++){
            if(i < zero){
                nums[i] = 0;
            }
            else if(i >= zero && i < one){
                nums[i] = 1;
            }else{
                nums[i] = 2;
            }
        }
    }
}