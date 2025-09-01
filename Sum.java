public class Sum {
    

    public static void main(String[] args) {
        
        int[] nums = {2,7,11,15};
        int target = 9;

        twoSum(nums, target);

    }

    public static void twoSum(int[] nums, int target) {

        for(int i = 0; i < nums.length-1; i++) {
            for(int j = i+1; j < nums.length; j++){
                int sum = nums[i] + nums[j];
                System.out.println("kk" + sum);
                if(sum == target){
                    int[] rightNumbers = {nums[i],nums[j]};
                    System.out.println(rightNumbers);
                    
                }
            }
        }
    }
}

