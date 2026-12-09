import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        // code here
                HashMap<Integer, Integer> map = new HashMap<>();
                ArrayList<Integer> result = new ArrayList<>();

                for (int num : arr) {
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }

                HashSet<Integer> added = new HashSet<>();

                for (int num : arr) {
                    if (map.get(num) % 2 == 0 && !added.contains(num)) {
                        result.add(num);
                        added.add(num);
                    }
                }

                if (result.isEmpty()) {
                    result.add(-1);
                }

                return result;
            }
        }