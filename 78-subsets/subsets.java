class Solution {
    public static void findSubsets(int[] arr, int i, List<Integer> temp, List<List<Integer>> ans){
        if(i==arr.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(arr[i]);
        findSubsets(arr, i+1 , temp , ans);
        temp.remove(temp.size() - 1);
        findSubsets(arr, i+1 , temp , ans);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        findSubsets(nums , 0 , temp , ans);
        return ans;
    }
}