class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> resultList = new ArrayList<>();
        Arrays.sort(nums); // Step 1: sort to handle duplicates easily

        backtrack(resultList, new ArrayList<>(), nums, new boolean[nums.length]);
        return resultList;
    }

    public void backtrack(List<List<Integer>> resultList, ArrayList<Integer> tempList, int[] nums, boolean[] used) {
        // ✅ Base case: if permutation size == nums length → add to result
        if (tempList.size() == nums.length) {
            resultList.add(new ArrayList<>(tempList));
            return;
        }

        // 🔁 Try every element
        for (int i = 0; i < nums.length; i++) {
            // 1️⃣ Skip if already used
            if (used[i]) continue;

            // 2️⃣ Skip duplicates: if current == previous and previous wasn't used → skip
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;

            // 3️⃣ Choose this number
            used[i] = true;
            tempList.add(nums[i]);

            // 4️⃣ Recurse
            backtrack(resultList, tempList, nums, used);

            // 5️⃣ Backtrack: remove & unmark
            used[i] = false;
            tempList.remove(tempList.size() - 1);
        }
    }
}
