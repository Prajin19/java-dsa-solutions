/*
 * 1172. Dinner Plate Stacks
 * Difficulty: Hard
 * Topics: Hash Table, Stack, Design, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/dinner-plate-stacks/
 * Accepted: 2026-03-11 | Runtime: 65 ms | Memory: 171.7 MB
 */

class DinnerPlates {
    List<Stack<Integer>> stacks; 
    int capacity;
    TreeSet<Integer> availableStack; 

public DinnerPlates(int capacity) {
    this.stacks = new ArrayList<Stack<Integer>>();
    this.capacity = capacity;
    this.availableStack = new TreeSet<Integer>();
}

public void push(int val) {
    if (availableStack.isEmpty()) {
        stacks.add(new Stack<Integer>()); 
        availableStack.add(stacks.size() - 1);
    }
    Stack<Integer> firstStackWithSpace = stacks.get(availableStack.first());
    firstStackWithSpace.push(val);

    if (firstStackWithSpace.size() == capacity) {
        availableStack.pollFirst(); 
    }
}

public int pop() {
    if (stacks.isEmpty()) { 
        return -1; 
    }
    int val = stacks.get(stacks.size() - 1).pop(); 
    availableStack.add(stacks.size() - 1);

    while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
        stacks.remove(stacks.size() - 1); 
        availableStack.pollLast();
    }

    return val;
}

public int popAtStack(int index) {
    if (index >= stacks.size()) {
        return -1; 
    }
    if (index == stacks.size() - 1) { 
        return pop();
    }
    Stack<Integer> requiredStack = stacks.get(index);
    int val = requiredStack.isEmpty() ? -1 : requiredStack.pop();
    availableStack.add(index); 
    return val;
}
}
