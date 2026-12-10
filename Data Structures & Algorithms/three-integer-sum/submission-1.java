
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : sorted) {
            frequency.merge(num, 1, Integer::sum);
        }

        List<List<Integer>> result = new ArrayList<>();
        Map<Integer, Integer> removed = new HashMap<>();

        for (int p1 = 0; p1 < sorted.length - 2; p1++) {
            int first = sorted[p1];
            if (first > 0) {
                break;
            }
            if (p1 > 0 && first == sorted[p1 - 1]) {
                continue;
            }

            for (int p2 = p1 + 1; p2 < sorted.length - 1; p2++) {
                int second = sorted[p2];
                int third = -first - second;

                // Keep each triplet in ascending order.
                if (third < second) {
                    break;
                }

                // Reserve the occurrences already used by the two pointers.
                int needed = 1;
                if (third == first) {
                    needed++;
                }
                if (third == second) {
                    needed++;
                }

                if (frequency.getOrDefault(third, 0) >= needed) {
                    result.add(Arrays.asList(first, second, third));
                    removed.put(third, frequency.remove(third));
                }
            }

            frequency.putAll(removed);
            removed.clear();
        }

        return result;
    }
}