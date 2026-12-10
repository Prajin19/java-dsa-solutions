/*
 * 2043. Simple Bank System
 * Difficulty: Medium
 * Topics: Array, Hash Table, Design, Simulation
 * Problem: https://leetcode.com/problems/simple-bank-system/
 * Accepted: 2026-02-04 | Runtime: 95 ms | Memory: 123.9 MB
 */

class Bank {

    private long[] balance;

    public Bank(long[] balance) {
        this.balance=balance;
    }
    
    public boolean transfer(int account1, int account2, long money) {
        if(isValid(account1)&&isValid(account2)){
            if(money<=balance[account1-1]){
                balance[account1-1]-=money;
                balance[account2-1]+=money;
                return true;
            }
        }
        return false;
    }
    
    public boolean deposit(int account, long money) {
        if(isValid(account)){
            balance[account-1]+=money;
            return true;
        }
        return false;
    }
    
    public boolean withdraw(int account, long money) {
        if(isValid(account)){
            if(money<=balance[account-1]){
                balance[account-1]-=money;
                return true;
            }
        }
        return false;
    }

    private boolean isValid(int account){
        return account>0 && account<=balance.length;
    }
}

/**
 * Your Bank object will be instantiated and called as such:
 * Bank obj = new Bank(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */
