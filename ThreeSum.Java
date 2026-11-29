class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int len = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        Set<List<Integer>> results = new HashSet<>();
        for(int i=0; i<len; i++) {
            map.put(nums[i], i);
        }

        for(int i=0; i<len; i++) {
            for(int j=i+1; j<len; j++) {
                int desired = -nums[i] - nums[j];
                //System.out.println(nums[i] + " " + nums[j] + ", desired: " + desired);
                if(map.containsKey(desired) && map.get(desired) != i && map.get(desired) != j) {
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]); triplet.add(nums[j]); triplet.add(desired);
                    Collections.sort(triplet);
                    results.add(triplet);
                }
            }
        }
        return new ArrayList<>(results);
    }
}
