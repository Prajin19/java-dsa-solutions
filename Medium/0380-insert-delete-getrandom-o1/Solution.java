/*
 * 380. Insert Delete GetRandom O(1)
 * Difficulty: Medium
 * Topics: Array, Hash Table, Math, Design, Randomized
 * Problem: https://leetcode.com/problems/insert-delete-getrandom-o1/
 * Accepted: 2026-11-28 | Runtime: 27 ms | Memory: 100.2 MB
 */

class RandomizedSet {
    List<Integer> li;
    HashMap<Integer,Integer> map;
    Random rand = new Random();

    public RandomizedSet() {
        li = new ArrayList<>();
        map = new HashMap<>();
    }

    public boolean insert(int val) {
        if(map.containsKey(val)) return false;

        map.put(val, li.size());
        li.add(val);
        return true;
    }

    public boolean remove(int val) {
        if(!map.containsKey(val)) return false;

        int idx = map.get(val);
        int last = li.get(li.size()-1);

        li.set(idx, last);
        map.put(last, idx);

        li.remove(li.size()-1);
        map.remove(val);

        return true;
    }

    public int getRandom() {
        return li.get(rand.nextInt(li.size()));
    }
}
