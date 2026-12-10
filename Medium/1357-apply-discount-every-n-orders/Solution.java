/*
 * 1357. Apply Discount Every n Orders
 * Difficulty: Medium
 * Topics: Array, Hash Table, Design
 * Problem: https://leetcode.com/problems/apply-discount-every-n-orders/
 * Accepted: 2026-11-30 | Runtime: 109 ms | Memory: 85.4 MB
 */

class Cashier {
    int n,d;
    Map<Integer,Integer> pri=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        d=discount;
        for(int i=0;i<products.length;i++){
            pri.put(products[i],prices[i]);
        }
    }
    int count=0;
    public double getBill(int[] product, int[] amount) {
        count++;
        double res=0;
        for(int i=0;i<product.length;i++){
            res+=amount[i]*pri.get(product[i]);
        }
        if(count==n){
            count=0;
            res=(res*(100-d))/100;
        }
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
