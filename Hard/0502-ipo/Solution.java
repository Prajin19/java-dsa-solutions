/*
 * 502. IPO
 * Difficulty: Hard
 * Topics: Array, Greedy, Sorting, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/ipo/
 * Accepted: 2026-11-03 | Runtime: 109 ms | Memory: 135.2 MB
 */

class Solution {
    private class Invest{
        int profit,capital;
        Invest(int profit,int capital){
            this.profit=profit;
            this.capital=capital;
        }
    }
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        List<Invest> ipo=new ArrayList<>();
        for(int i=0;i<profits.length;i++)
            ipo.add(new Invest(profits[i],capital[i]));
        Collections.sort(ipo,(a,b)->a.capital-b.capital);
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        int i=0;
        for(int j=0;j<k;j++){
            while(i<profits.length&&ipo.get(i).capital<=w){
                pq.add(ipo.get(i).profit);
                i++;
            }
            if(pq.isEmpty())
                break;
            w+=pq.poll();
        }
        return w;
    }
}
