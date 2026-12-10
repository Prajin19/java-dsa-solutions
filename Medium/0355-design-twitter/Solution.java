/*
 * 355. Design Twitter
 * Difficulty: Medium
 * Topics: Hash Table, Linked List, Design, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/design-twitter/
 * Accepted: 2026-02-05 | Runtime: 38 ms | Memory: 57.5 MB
 */

class Twitter {

    private static int time=0;
    private static class Tweet{
        int tweetId,time,index,userId;
        Tweet(int tweetId,int time,int index,int userId){
            this.tweetId=tweetId;
            this.time=time;
            this.index=index;
            this.userId=userId;
        }
    }

    private Map<Integer,List<Integer>> userTweets;
    private Map<Integer,Set<Integer>> userFollowing;
    private Map<Integer,Integer> tweetTime;

    public Twitter() {
        userTweets=new HashMap<>();
        userFollowing=new HashMap<>();
        tweetTime=new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        userTweets.computeIfAbsent(userId,k->new ArrayList<>()).add(tweetId);
        tweetTime.put(tweetId,++time);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq=new PriorityQueue<>((a,b)->b.time-a.time);
        Set<Integer> users=new HashSet<>(userFollowing.getOrDefault(userId,new HashSet<>()));
        users.add(userId);
        for(int u : users){
            List<Integer> list=userTweets.get(u);
            if(list!=null && !list.isEmpty()){
                int idx=list.size()-1;
                int tid=list.get(idx);
                pq.offer(new Tweet(tid,tweetTime.get(tid),idx,u));
            }
        }
        List<Integer> res=new ArrayList<>();
        while(!pq.isEmpty()&&res.size()<10){
            Tweet cur=pq.poll();
            res.add(cur.tweetId);
            if(cur.index>0){
                int nextIdx=cur.index-1;
                int nextTweetId=userTweets.get(cur.userId).get(nextIdx);
                pq.offer(new Tweet(nextTweetId,tweetTime.get(nextTweetId),nextIdx,cur.userId));
            }
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId==followeeId)
            return;
        userFollowing.computeIfAbsent(followerId,k->new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        userFollowing.computeIfAbsent(followerId,k->new HashSet<>()).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */
