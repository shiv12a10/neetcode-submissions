class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalZero=0;
        int totalProduct = 1;
        for(int num:nums){
            if(num==0) {
                totalZero++;
                continue;
            }

            totalProduct*= num;
        }

        if(totalZero>=2){
            for(int i =0; i<nums.length; i++){
                nums[i] = 0;
            }
            return nums;
        }else if(totalZero == 1){
            for(int i=0; i<nums.length; i++){
                if(nums[i] == 0) {
                    nums[i]=totalProduct;
                }else{
                    nums[i]=0;
                }
            }
            return nums;
        }

        for(int i = 0; i<nums.length; i++){
            nums[i] = totalProduct/nums[i];
        }
        return nums;
    }
}