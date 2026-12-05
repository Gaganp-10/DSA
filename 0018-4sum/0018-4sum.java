class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n =nums.length;
        Set<List<Integer>> answer  = new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                Set<Long> set= new HashSet<>();
                for(int k=j+1;k<n;k++){
                    long required = (long)target-nums[i]-nums[j]-nums[k];
                        if(set.contains(required)){
                            List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k],(int)required);
                            Collections.sort(temp);
                            answer.add(temp);
                        }
                        set.add((long) nums[k]);
                }
            }
        }
        return new ArrayList<>(answer);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna