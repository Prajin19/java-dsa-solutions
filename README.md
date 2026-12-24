<!-- lgs-readme:1 -->
<div align="center">

<img src="assets/java-header.svg" width="100%" alt="Java DSA Solutions: 329 accepted LeetCode solutions"/>

<a href="https://github.com/Prajin19/java-dsa-solutions">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=20&duration=2800&pause=900&color=F89820&center=true&vCenter=true&width=720&lines=List%3CSolution%3E+solved+%3D+leetcode.accepted()%3B;solved.size()+%3D%3D+329+%2F%2F+Easy%2C+Medium+and+Hard;Arrays%2C+DP%2C+Graphs%2C+Trees%2C+Binary+Search;return+clean+%26%26+optimised+%26%26+interviewReady%3B" alt="Java typing line"/>
</a>

<br/>

<img src="https://img.shields.io/badge/Language-Java-f89820?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
<img src="https://img.shields.io/badge/Solved-329-2ea44f?style=for-the-badge&logo=leetcode&logoColor=white" alt="Solved"/>
<img src="https://img.shields.io/badge/Easy-125-00b8a3?style=for-the-badge" alt="Easy"/>
<img src="https://img.shields.io/badge/Medium-172-ffc01e?style=for-the-badge" alt="Medium"/>
<img src="https://img.shields.io/badge/Hard-32-ff375f?style=for-the-badge" alt="Hard"/>

<a href="https://leetcode.com/u/Prajin19/"><img src="https://img.shields.io/badge/LeetCode-Prajin19-FFA116?style=flat-square&logo=leetcode&logoColor=black" alt="LeetCode profile"/></a>
<img src="https://img.shields.io/github/last-commit/Prajin19/java-dsa-solutions?style=flat-square&color=5382a1" alt="Last commit"/>
<img src="https://img.shields.io/github/repo-size/Prajin19/java-dsa-solutions?style=flat-square&color=5382a1" alt="Repo size"/>
<img src="https://img.shields.io/github/stars/Prajin19/java-dsa-solutions?style=flat-square&color=f89820" alt="Stars"/>

</div>

```java
package leetcode;

/**
 * 329 accepted LeetCode solutions in Java.
 *
 * @author  Prajin19
 * @version December 2026
 * @see     <a href="https://leetcode.com/u/Prajin19/">LeetCode profile</a>
 */
public final class Solutions {
```

## 📌 `/** About */`

My **accepted Java solutions** to LeetCode problems, written while preparing for technical interviews and strengthening my problem-solving fundamentals. Every solution was submitted and accepted on LeetCode, and each file records the problem link, topics, and the runtime and memory of the accepted submission.

> **`@implNote`** Write code that is correct, efficient and readable: choose the right data structure first, then optimise time and space.

## 📊 `enum Difficulty`

```java
enum Difficulty {
    EASY(125),     // 38%
    MEDIUM(172),   // 52%
    HARD(32);      // 10%

    final int solved;

    Difficulty(int solved) { this.solved = solved; }
}
```

```text
jshell> Arrays.stream(Difficulty.values()).mapToInt(d -> d.solved).sum()
$1 ==> 329
```

<div align="center">
<a href="https://leetcode.com/u/Prajin19/">
  <img src="https://leetcard.jacoblin.cool/Prajin19?theme=dark&font=Fira%20Code&ext=heatmap&border=0&radius=12" alt="LeetCode stats for Prajin19" width="520"/>
</a>
</div>

## 🧠 `Map<Topic, Long> topics`

```text
jshell> solutions.stream()
   ...>     .flatMap(s -> s.topics().stream())
   ...>     .collect(groupingBy(identity(), counting()))
   ...>     .entrySet().stream()
   ...>     .sorted(comparingByValue(reverseOrder())).limit(15)
   ...>     .forEach(Printer::bar)

Array                 ████████████████████████  174
String                █████████░░░░░░░░░░░░░░░   66
Hash Table            █████████░░░░░░░░░░░░░░░   63
Dynamic Programming   ████████░░░░░░░░░░░░░░░░   58
Two Pointers          ████████░░░░░░░░░░░░░░░░   55
Depth-First Search    ██████░░░░░░░░░░░░░░░░░░   45
Sorting               ██████░░░░░░░░░░░░░░░░░░   45
Math                  ██████░░░░░░░░░░░░░░░░░░   41
Binary Tree           █████░░░░░░░░░░░░░░░░░░░   37
Tree                  █████░░░░░░░░░░░░░░░░░░░   37
Breadth-First Search  █████░░░░░░░░░░░░░░░░░░░   36
Binary Search         ████░░░░░░░░░░░░░░░░░░░░   32
Matrix                ███░░░░░░░░░░░░░░░░░░░░░   24
Linked List           ███░░░░░░░░░░░░░░░░░░░░░   22
Stack                 ███░░░░░░░░░░░░░░░░░░░░░   21
```

## 🛠️ `import java.util.*;`

```java
import java.util.*;            // HashMap, HashSet, ArrayList, LinkedList, PriorityQueue, ArrayDeque, Stack, Comparator
import java.util.function.*;   // lambdas

interface Toolkit {
    String[] TECHNIQUES = { "two pointers", "sliding window", "prefix sums", "binary search on answer",
                            "monotonic stack", "backtracking" };
    String[] GRAPHS     = { "DFS", "BFS", "topological sort", "Tarjan's bridges", "tree serialisation" };
    String[] DP         = { "memoisation", "bottom-up tabulation", "space-optimised 1D/2D", "interval", "knapsack" };
    String[] LANGUAGE   = { "StringBuilder", "long for overflow safety", "custom classes for design problems" };
}
```

## 📦 `record Solution(...)`

Each difficulty is a package and each problem is one `Solution.java`.

```text
java-dsa-solutions
├── Easy/      0001-two-sum/Solution.java
├── Medium/    0003-longest-substring-without-repeating-characters/Solution.java
├── Hard/      0004-median-of-two-sorted-arrays/Solution.java
├── assets/    README banners
└── data/      index.json, the metadata behind this README
```

```java
record Solution(int id, String title, Difficulty difficulty, List<String> topics,
                String runtime, String memory, LocalDate accepted) { }
```

Those fields are the header of every file:

```java
/*
 * 1. Two Sum
 * Difficulty: Easy
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/two-sum/
 * Accepted: <date> | Runtime: <ms> | Memory: <MB>
 */
```

## 📚 `switch (difficulty)`

<details>
<summary><b>🟢 <code>case EASY -></code></b> 125 solutions</summary>

| id | Problem | Topics | Runtime | Solution |
|---:|:--------|:-------|:-------:|:--------:|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | `Array` `Hash Table` | 2 ms | [`.java`](Easy/0001-two-sum/Solution.java) |
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | `Math` | 5 ms | [`.java`](Easy/0009-palindrome-number/Solution.java) |
| 13 | [Roman to Integer](https://leetcode.com/problems/roman-to-integer/) | `Hash Table` `Math` `String` | 6 ms | [`.java`](Easy/0013-roman-to-integer/Solution.java) |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | `Array` `String` `Trie` | 1 ms | [`.java`](Easy/0014-longest-common-prefix/Solution.java) |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | `String` `Stack` `Bracket Sequences` | 3 ms | [`.java`](Easy/0020-valid-parentheses/Solution.java) |
| 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | `Linked List` `Recursion` | 0 ms | [`.java`](Easy/0021-merge-two-sorted-lists/Solution.java) |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | `Array` `Two Pointers` | 1 ms | [`.java`](Easy/0026-remove-duplicates-from-sorted-array/Solution.java) |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | `Array` `Two Pointers` | 0 ms | [`.java`](Easy/0027-remove-element/Solution.java) |
| 28 | [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | `Two Pointers` `String` `String Matching` | 1 ms | [`.java`](Easy/0028-find-the-index-of-the-first-occurrence-in-a-string/Solution.java) |
| 35 | [Search Insert Position](https://leetcode.com/problems/search-insert-position/) | `Array` `Binary Search` | 0 ms | [`.java`](Easy/0035-search-insert-position/Solution.java) |
| 58 | [Length of Last Word](https://leetcode.com/problems/length-of-last-word/) | `String` | 0 ms | [`.java`](Easy/0058-length-of-last-word/Solution.java) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | `Array` `Math` | 0 ms | [`.java`](Easy/0066-plus-one/Solution.java) |
| 69 | [Sqrt(x)](https://leetcode.com/problems/sqrtx/) | `Math` `Binary Search` `Newton's Method` | 2 ms | [`.java`](Easy/0069-sqrtx/Solution.java) |
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | `Math` `Dynamic Programming` `Memoization` | 0 ms | [`.java`](Easy/0070-climbing-stairs/Solution.java) |
| 83 | [Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) | `Linked List` | 0 ms | [`.java`](Easy/0083-remove-duplicates-from-sorted-list/Solution.java) |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | `Array` `Two Pointers` `Sorting` | 0 ms | [`.java`](Easy/0088-merge-sorted-array/Solution.java) |
| 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | `Stack` `Tree` `Depth-First Search` | 0 ms | [`.java`](Easy/0094-binary-tree-inorder-traversal/Solution.java) |
| 100 | [Same Tree](https://leetcode.com/problems/same-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0100-same-tree/Solution.java) |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0101-symmetric-tree/Solution.java) |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0104-maximum-depth-of-binary-tree/Solution.java) |
| 108 | [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | `Array` `Divide and Conquer` `Tree` | 0 ms | [`.java`](Easy/0108-convert-sorted-array-to-binary-search-tree/Solution.java) |
| 110 | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | `Tree` `Depth-First Search` `Binary Tree` | 1 ms | [`.java`](Easy/0110-balanced-binary-tree/Solution.java) |
| 111 | [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 5 ms | [`.java`](Easy/0111-minimum-depth-of-binary-tree/Solution.java) |
| 112 | [Path Sum](https://leetcode.com/problems/path-sum/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0112-path-sum/Solution.java) |
| 118 | [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | `Array` `Dynamic Programming` | 1 ms | [`.java`](Easy/0118-pascals-triangle/Solution.java) |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | `Array` `Dynamic Programming` | 1 ms | [`.java`](Easy/0121-best-time-to-buy-and-sell-stock/Solution.java) |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | `Two Pointers` `String` | 2 ms | [`.java`](Easy/0125-valid-palindrome/Solution.java) |
| 136 | [Single Number](https://leetcode.com/problems/single-number/) | `Array` `Bit Manipulation` | 14 ms | [`.java`](Easy/0136-single-number/Solution.java) |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | `Hash Table` `Linked List` `Two Pointers` | 0 ms | [`.java`](Easy/0141-linked-list-cycle/Solution.java) |
| 160 | [Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | `Hash Table` `Linked List` `Two Pointers` | 1 ms | [`.java`](Easy/0160-intersection-of-two-linked-lists/Solution.java) |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | `Array` `Hash Table` `Divide and Conquer` | 2 ms | [`.java`](Easy/0169-majority-element/Solution.java) |
| 171 | [Excel Sheet Column Number](https://leetcode.com/problems/excel-sheet-column-number/) | `Math` `String` | 1 ms | [`.java`](Easy/0171-excel-sheet-column-number/Solution.java) |
| 190 | [Reverse Bits](https://leetcode.com/problems/reverse-bits/) | `Divide and Conquer` `Bit Manipulation` | 1 ms | [`.java`](Easy/0190-reverse-bits/Solution.java) |
| 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | `Divide and Conquer` `Bit Manipulation` | 1 ms | [`.java`](Easy/0191-number-of-1-bits/Solution.java) |
| 202 | [Happy Number](https://leetcode.com/problems/happy-number/) | `Hash Table` `Math` `Two Pointers` | 1 ms | [`.java`](Easy/0202-happy-number/Solution.java) |
| 203 | [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) | `Linked List` `Recursion` | 1 ms | [`.java`](Easy/0203-remove-linked-list-elements/Solution.java) |
| 205 | [Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) | `Hash Table` `String` | 6 ms | [`.java`](Easy/0205-isomorphic-strings/Solution.java) |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | `Linked List` `Recursion` | 0 ms | [`.java`](Easy/0206-reverse-linked-list/Solution.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | `Array` `Hash Table` `Sorting` | 18 ms | [`.java`](Easy/0217-contains-duplicate/Solution.java) |
| 219 | [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | `Array` `Hash Table` `Sliding Window` | 31 ms | [`.java`](Easy/0219-contains-duplicate-ii/Solution.java) |
| 225 | [Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | `Stack` `Design` `Queue` | 1 ms | [`.java`](Easy/0225-implement-stack-using-queues/Solution.java) |
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0226-invert-binary-tree/Solution.java) |
| 228 | [Summary Ranges](https://leetcode.com/problems/summary-ranges/) | `Array` | 3 ms | [`.java`](Easy/0228-summary-ranges/Solution.java) |
| 231 | [Power of Two](https://leetcode.com/problems/power-of-two/) | `Math` `Bit Manipulation` `Recursion` | 1 ms | [`.java`](Easy/0231-power-of-two/Solution.java) |
| 232 | [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | `Stack` `Design` `Queue` | 0 ms | [`.java`](Easy/0232-implement-queue-using-stacks/Solution.java) |
| 234 | [Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) | `Linked List` `Two Pointers` `Stack` | 3 ms | [`.java`](Easy/0234-palindrome-linked-list/Solution.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | `Hash Table` `String` `Sorting` | 2 ms | [`.java`](Easy/0242-valid-anagram/Solution.java) |
| 258 | [Add Digits](https://leetcode.com/problems/add-digits/) | `Math` `Simulation` `Number Theory` | 1 ms | [`.java`](Easy/0258-add-digits/Solution.java) |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | `Array` `Hash Table` `Math` | 0 ms | [`.java`](Easy/0268-missing-number/Solution.java) |
| 278 | [First Bad Version](https://leetcode.com/problems/first-bad-version/) | `Binary Search` `Interactive` | 13 ms | [`.java`](Easy/0278-first-bad-version/Solution.java) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | `Array` `Two Pointers` | 2 ms | [`.java`](Easy/0283-move-zeroes/Solution.java) |
| 326 | [Power of Three](https://leetcode.com/problems/power-of-three/) | `Math` `Recursion` | 25 ms | [`.java`](Easy/0326-power-of-three/Solution.java) |
| 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | `Dynamic Programming` `Bit Manipulation` | 2 ms | [`.java`](Easy/0338-counting-bits/Solution.java) |
| 344 | [Reverse String](https://leetcode.com/problems/reverse-string/) | `Two Pointers` `String` | 0 ms | [`.java`](Easy/0344-reverse-string/Solution.java) |
| 345 | [Reverse Vowels of a String](https://leetcode.com/problems/reverse-vowels-of-a-string/) | `Two Pointers` `String` | 2 ms | [`.java`](Easy/0345-reverse-vowels-of-a-string/Solution.java) |
| 350 | [Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) | `Array` `Hash Table` `Two Pointers` | 3 ms | [`.java`](Easy/0350-intersection-of-two-arrays-ii/Solution.java) |
| 367 | [Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) | `Math` `Binary Search` | 0 ms | [`.java`](Easy/0367-valid-perfect-square/Solution.java) |
| 374 | [Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/) | `Binary Search` `Interactive` | 0 ms | [`.java`](Easy/0374-guess-number-higher-or-lower/Solution.java) |
| 383 | [Ransom Note](https://leetcode.com/problems/ransom-note/) | `Hash Table` `String` `Counting` | 1 ms | [`.java`](Easy/0383-ransom-note/Solution.java) |
| 387 | [First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) | `Hash Table` `String` `Queue` | 6 ms | [`.java`](Easy/0387-first-unique-character-in-a-string/Solution.java) |
| 389 | [Find the Difference](https://leetcode.com/problems/find-the-difference/) | `Hash Table` `String` `Bit Manipulation` | 3 ms | [`.java`](Easy/0389-find-the-difference/Solution.java) |
| 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | `Two Pointers` `String` `Dynamic Programming` | 1 ms | [`.java`](Easy/0392-is-subsequence/Solution.java) |
| 414 | [Third Maximum Number](https://leetcode.com/problems/third-maximum-number/) | `Array` `Sorting` | 1 ms | [`.java`](Easy/0414-third-maximum-number/Solution.java) |
| 448 | [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) | `Array` `Hash Table` | 4 ms | [`.java`](Easy/0448-find-all-numbers-disappeared-in-an-array/Solution.java) |
| 455 | [Assign Cookies](https://leetcode.com/problems/assign-cookies/) | `Array` `Two Pointers` `Greedy` | 16 ms | [`.java`](Easy/0455-assign-cookies/Solution.java) |
| 463 | [Island Perimeter](https://leetcode.com/problems/island-perimeter/) | `Array` `Depth-First Search` `Breadth-First Search` | 4 ms | [`.java`](Easy/0463-island-perimeter/Solution.java) |
| 496 | [Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) | `Array` `Hash Table` `Stack` | 4 ms | [`.java`](Easy/0496-next-greater-element-i/Solution.java) |
| 509 | [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) | `Math` `Dynamic Programming` `Recursion` | 0 ms | [`.java`](Easy/0509-fibonacci-number/Solution.java) |
| 541 | [Reverse String II](https://leetcode.com/problems/reverse-string-ii/) | `Two Pointers` `String` | 1 ms | [`.java`](Easy/0541-reverse-string-ii/Solution.java) |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | `Tree` `Depth-First Search` `Binary Tree` | 1 ms | [`.java`](Easy/0543-diameter-of-binary-tree/Solution.java) |
| 557 | [Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii/) | `Two Pointers` `String` | 6 ms | [`.java`](Easy/0557-reverse-words-in-a-string-iii/Solution.java) |
| 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | `Tree` `Depth-First Search` `String Matching` | 2 ms | [`.java`](Easy/0572-subtree-of-another-tree/Solution.java) |
| 605 | [Can Place Flowers](https://leetcode.com/problems/can-place-flowers/) | `Array` `Greedy` | 1 ms | [`.java`](Easy/0605-can-place-flowers/Solution.java) |
| 617 | [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) | `Tree` `Depth-First Search` `Breadth-First Search` | 0 ms | [`.java`](Easy/0617-merge-two-binary-trees/Solution.java) |
| 643 | [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | `Array` `Sliding Window` | 3 ms | [`.java`](Easy/0643-maximum-average-subarray-i/Solution.java) |
| 653 | [Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) | `Hash Table` `Two Pointers` `Tree` | 3 ms | [`.java`](Easy/0653-two-sum-iv-input-is-a-bst/Solution.java) |
| 674 | [Longest Continuous Increasing Subsequence](https://leetcode.com/problems/longest-continuous-increasing-subsequence/) | `Array` | 1 ms | [`.java`](Easy/0674-longest-continuous-increasing-subsequence/Solution.java) |
| 680 | [Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/) | `Two Pointers` `String` `Greedy` | 4 ms | [`.java`](Easy/0680-valid-palindrome-ii/Solution.java) |
| 700 | [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) | `Tree` `Binary Search Tree` `Binary Tree` | 0 ms | [`.java`](Easy/0700-search-in-a-binary-search-tree/Solution.java) |
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | `Array` `Binary Search` | 0 ms | [`.java`](Easy/0704-binary-search/Solution.java) |
| 724 | [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | `Array` `Prefix Sum` | 1 ms | [`.java`](Easy/0724-find-pivot-index/Solution.java) |
| 733 | [Flood Fill](https://leetcode.com/problems/flood-fill/) | `Array` `Depth-First Search` `Breadth-First Search` | 1 ms | [`.java`](Easy/0733-flood-fill/Solution.java) |
| 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | `Array` `Dynamic Programming` | 1 ms | [`.java`](Easy/0746-min-cost-climbing-stairs/Solution.java) |
| 796 | [Rotate String](https://leetcode.com/problems/rotate-string/) | `String` `String Matching` | 2 ms | [`.java`](Easy/0796-rotate-string/Solution.java) |
| 844 | [Backspace String Compare](https://leetcode.com/problems/backspace-string-compare/) | `Two Pointers` `String` `Stack` | 1 ms | [`.java`](Easy/0844-backspace-string-compare/Solution.java) |
| 867 | [Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) | `Array` `Matrix` `Simulation` | 0 ms | [`.java`](Easy/0867-transpose-matrix/Solution.java) |
| 876 | [Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) | `Linked List` `Two Pointers` | 0 ms | [`.java`](Easy/0876-middle-of-the-linked-list/Solution.java) |
| 888 | [Fair Candy Swap](https://leetcode.com/problems/fair-candy-swap/) | `Array` `Hash Table` `Binary Search` | 9 ms | [`.java`](Easy/0888-fair-candy-swap/Solution.java) |
| 896 | [Monotonic Array](https://leetcode.com/problems/monotonic-array/) | `Array` | 1 ms | [`.java`](Easy/0896-monotonic-array/Solution.java) |
| 905 | [Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) | `Array` `Two Pointers` `Sorting` | 1 ms | [`.java`](Easy/0905-sort-array-by-parity/Solution.java) |
| 917 | [Reverse Only Letters](https://leetcode.com/problems/reverse-only-letters/) | `Two Pointers` `String` | 0 ms | [`.java`](Easy/0917-reverse-only-letters/Solution.java) |
| 941 | [Valid Mountain Array](https://leetcode.com/problems/valid-mountain-array/) | `Array` | 2 ms | [`.java`](Easy/0941-valid-mountain-array/Solution.java) |
| 942 | [DI String Match](https://leetcode.com/problems/di-string-match/) | `Array` `Two Pointers` `String` | 2 ms | [`.java`](Easy/0942-di-string-match/Solution.java) |
| 977 | [Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/) | `Array` `Two Pointers` `Sorting` | 1 ms | [`.java`](Easy/0977-squares-of-a-sorted-array/Solution.java) |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | `Array` `Heap (Priority Queue)` | 1 ms | [`.java`](Easy/1046-last-stone-weight/Solution.java) |
| 1051 | [Height Checker](https://leetcode.com/problems/height-checker/) | `Array` `Sorting` `Counting Sort` | 0 ms | [`.java`](Easy/1051-height-checker/Solution.java) |
| 1071 | [Greatest Common Divisor of Strings](https://leetcode.com/problems/greatest-common-divisor-of-strings/) | `Math` `String` `Euclidean Algorithm` | 1 ms | [`.java`](Easy/1071-greatest-common-divisor-of-strings/Solution.java) |
| 1137 | [N-th Tribonacci Number](https://leetcode.com/problems/n-th-tribonacci-number/) | `Math` `Dynamic Programming` `Memoization` | 0 ms | [`.java`](Easy/1137-n-th-tribonacci-number/Solution.java) |
| 1207 | [Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/) | `Array` `Hash Table` | 2 ms | [`.java`](Easy/1207-unique-number-of-occurrences/Solution.java) |
| 1290 | [Convert Binary Number in a Linked List to Integer](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/) | `Linked List` `Math` | 0 ms | [`.java`](Easy/1290-convert-binary-number-in-a-linked-list-to-integer/Solution.java) |
| 1295 | [Find Numbers with Even Number of Digits](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/) | `Array` `Math` | 1 ms | [`.java`](Easy/1295-find-numbers-with-even-number-of-digits/Solution.java) |
| 1431 | [Kids With the Greatest Number of Candies](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/) | `Array` | 1 ms | [`.java`](Easy/1431-kids-with-the-greatest-number-of-candies/Solution.java) |
| 1480 | [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) | `Array` `Prefix Sum` | 0 ms | [`.java`](Easy/1480-running-sum-of-1d-array/Solution.java) |
| 1491 | [Average Salary Excluding the Minimum and Maximum Salary](https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/) | `Array` `Sorting` | 0 ms | [`.java`](Easy/1491-average-salary-excluding-the-minimum-and-maximum-salary/Solution.java) |
| 1518 | [Water Bottles](https://leetcode.com/problems/water-bottles/) | `Math` `Simulation` | 0 ms | [`.java`](Easy/1518-water-bottles/Solution.java) |
| 1528 | [Shuffle String](https://leetcode.com/problems/shuffle-string/) | `Array` `String` | 1 ms | [`.java`](Easy/1528-shuffle-string/Solution.java) |
| 1572 | [Matrix Diagonal Sum](https://leetcode.com/problems/matrix-diagonal-sum/) | `Array` `Matrix` | 0 ms | [`.java`](Easy/1572-matrix-diagonal-sum/Solution.java) |
| 1662 | [Check If Two String Arrays are Equivalent](https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/) | `Array` `String` | 1 ms | [`.java`](Easy/1662-check-if-two-string-arrays-are-equivalent/Solution.java) |
| 1672 | [Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/) | `Array` `Matrix` | 0 ms | [`.java`](Easy/1672-richest-customer-wealth/Solution.java) |
| 1700 | [Number of Students Unable to Eat Lunch](https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/) | `Array` `Stack` `Queue` | 0 ms | [`.java`](Easy/1700-number-of-students-unable-to-eat-lunch/Solution.java) |
| 1732 | [Find the Highest Altitude](https://leetcode.com/problems/find-the-highest-altitude/) | `Array` `Prefix Sum` | 0 ms | [`.java`](Easy/1732-find-the-highest-altitude/Solution.java) |
| 1768 | [Merge Strings Alternately](https://leetcode.com/problems/merge-strings-alternately/) | `Two Pointers` `String` | 1 ms | [`.java`](Easy/1768-merge-strings-alternately/Solution.java) |
| 1961 | [Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/) | `Array` `Two Pointers` `String` | 1 ms | [`.java`](Easy/1961-check-if-string-is-a-prefix-of-array/Solution.java) |
| 1971 | [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) | `Depth-First Search` `Breadth-First Search` `Union-Find` | 67 ms | [`.java`](Easy/1971-find-if-path-exists-in-graph/Solution.java) |
| 1984 | [Minimum Difference Between Highest and Lowest of K Scores](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/) | `Array` `Sliding Window` `Sorting` | 8 ms | [`.java`](Easy/1984-minimum-difference-between-highest-and-lowest-of-k-scores/Solution.java) |
| 1991 | [Find the Middle Index in Array](https://leetcode.com/problems/find-the-middle-index-in-array/) | `Array` `Prefix Sum` | 0 ms | [`.java`](Easy/1991-find-the-middle-index-in-array/Solution.java) |
| 2215 | [Find the Difference of Two Arrays](https://leetcode.com/problems/find-the-difference-of-two-arrays/) | `Array` `Hash Table` | 10 ms | [`.java`](Easy/2215-find-the-difference-of-two-arrays/Solution.java) |
| 2243 | [Calculate Digit Sum of a String](https://leetcode.com/problems/calculate-digit-sum-of-a-string/) | `String` `Simulation` | 4 ms | [`.java`](Easy/2243-calculate-digit-sum-of-a-string/Solution.java) |
| 2413 | [Smallest Even Multiple](https://leetcode.com/problems/smallest-even-multiple/) | `Math` `Number Theory` | 0 ms | [`.java`](Easy/2413-smallest-even-multiple/Solution.java) |
| 2427 | [Number of Common Factors](https://leetcode.com/problems/number-of-common-factors/) | `Math` `Enumeration` `Number Theory` | 1 ms | [`.java`](Easy/2427-number-of-common-factors/Solution.java) |
| 2748 | [Number of Beautiful Pairs](https://leetcode.com/problems/number-of-beautiful-pairs/) | `Array` `Hash Table` `Math` | 13 ms | [`.java`](Easy/2748-number-of-beautiful-pairs/Solution.java) |
| 2810 | [Faulty Keyboard](https://leetcode.com/problems/faulty-keyboard/) | `String` `Simulation` | 5 ms | [`.java`](Easy/2810-faulty-keyboard/Solution.java) |
| 3190 | [Find Minimum Operations to Make All Elements Divisible by Three](https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/) | `Array` `Math` | 1 ms | [`.java`](Easy/3190-find-minimum-operations-to-make-all-elements-divisible-by-three/Solution.java) |
| 3884 | [First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/) | `Two Pointers` `String` | 1 ms | [`.java`](Easy/3884-first-matching-character-from-both-ends/Solution.java) |
| 4139 | [Longest Subsequence With Prime Differences I](https://leetcode.com/problems/longest-subsequence-with-prime-differences-i/) | — | 1 ms | [`.java`](Easy/4139-longest-subsequence-with-prime-differences-i/Solution.java) |

</details>

<details>
<summary><b>🟡 <code>case MEDIUM -></code></b> 172 solutions</summary>

| id | Problem | Topics | Runtime | Solution |
|---:|:--------|:-------|:-------:|:--------:|
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | `Linked List` `Math` `Recursion` | 1 ms | [`.java`](Medium/0002-add-two-numbers/Solution.java) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | `Hash Table` `String` `Sliding Window` | 7 ms | [`.java`](Medium/0003-longest-substring-without-repeating-characters/Solution.java) |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | `Two Pointers` `String` `Dynamic Programming` | 14 ms | [`.java`](Medium/0005-longest-palindromic-substring/Solution.java) |
| 6 | [Zigzag Conversion](https://leetcode.com/problems/zigzag-conversion/) | `String` | 3 ms | [`.java`](Medium/0006-zigzag-conversion/Solution.java) |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | `Array` `Two Pointers` `Greedy` | 4 ms | [`.java`](Medium/0011-container-with-most-water/Solution.java) |
| 12 | [Integer to Roman](https://leetcode.com/problems/integer-to-roman/) | `Hash Table` `Math` `String` | 7 ms | [`.java`](Medium/0012-integer-to-roman/Solution.java) |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | `Array` `Two Pointers` `Sorting` | 30 ms | [`.java`](Medium/0015-3sum/Solution.java) |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | `Hash Table` `String` `Backtracking` | 0 ms | [`.java`](Medium/0017-letter-combinations-of-a-phone-number/Solution.java) |
| 18 | [4Sum](https://leetcode.com/problems/4sum/) | `Array` `Two Pointers` `Sorting` | 19 ms | [`.java`](Medium/0018-4sum/Solution.java) |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | `Linked List` `Two Pointers` | 0 ms | [`.java`](Medium/0019-remove-nth-node-from-end-of-list/Solution.java) |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | `String` `Dynamic Programming` `Backtracking` | 0 ms | [`.java`](Medium/0022-generate-parentheses/Solution.java) |
| 31 | [Next Permutation](https://leetcode.com/problems/next-permutation/) | `Array` `Two Pointers` | 0 ms | [`.java`](Medium/0031-next-permutation/Solution.java) |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | `Array` `Binary Search` | 0 ms | [`.java`](Medium/0033-search-in-rotated-sorted-array/Solution.java) |
| 34 | [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | `Array` `Binary Search` | 0 ms | [`.java`](Medium/0034-find-first-and-last-position-of-element-in-sorted-array/Solution.java) |
| 36 | [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | `Array` `Hash Table` `Matrix` | 1 ms | [`.java`](Medium/0036-valid-sudoku/Solution.java) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | `Array` `Backtracking` | 3 ms | [`.java`](Medium/0039-combination-sum/Solution.java) |
| 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | `Array` `Dynamic Programming` `Greedy` | 2 ms | [`.java`](Medium/0045-jump-game-ii/Solution.java) |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | `Array` `Math` `Matrix` | 0 ms | [`.java`](Medium/0048-rotate-image/Solution.java) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | `Array` `Hash Table` `String` | 7 ms | [`.java`](Medium/0049-group-anagrams/Solution.java) |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n/) | `Math` `Recursion` | 0 ms | [`.java`](Medium/0050-powx-n/Solution.java) |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | `Array` `Divide and Conquer` `Dynamic Programming` | 1 ms | [`.java`](Medium/0053-maximum-subarray/Solution.java) |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | `Array` `Matrix` `Simulation` | 0 ms | [`.java`](Medium/0054-spiral-matrix/Solution.java) |
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | `Array` `Dynamic Programming` `Greedy` | 2 ms | [`.java`](Medium/0055-jump-game/Solution.java) |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | `Array` `Sorting` `Quicksort` | 8 ms | [`.java`](Medium/0056-merge-intervals/Solution.java) |
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | `Array` | 1 ms | [`.java`](Medium/0057-insert-interval/Solution.java) |
| 61 | [Rotate List](https://leetcode.com/problems/rotate-list/) | `Linked List` `Two Pointers` | 0 ms | [`.java`](Medium/0061-rotate-list/Solution.java) |
| 62 | [Unique Paths](https://leetcode.com/problems/unique-paths/) | `Math` `Dynamic Programming` `Combinatorics` | 0 ms | [`.java`](Medium/0062-unique-paths/Solution.java) |
| 63 | [Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) | `Array` `Dynamic Programming` `Matrix` | 0 ms | [`.java`](Medium/0063-unique-paths-ii/Solution.java) |
| 64 | [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | `Array` `Dynamic Programming` `Matrix` | 4 ms | [`.java`](Medium/0064-minimum-path-sum/Solution.java) |
| 72 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | `String` `Dynamic Programming` | 6 ms | [`.java`](Medium/0072-edit-distance/Solution.java) |
| 73 | [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | `Array` `Hash Table` `Matrix` | 1 ms | [`.java`](Medium/0073-set-matrix-zeroes/Solution.java) |
| 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | `Array` `Binary Search` `Matrix` | 0 ms | [`.java`](Medium/0074-search-a-2d-matrix/Solution.java) |
| 75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | `Array` `Two Pointers` `Sorting` | 0 ms | [`.java`](Medium/0075-sort-colors/Solution.java) |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | `Array` `Backtracking` `Bit Manipulation` | 1 ms | [`.java`](Medium/0078-subsets/Solution.java) |
| 80 | [Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) | `Array` `Two Pointers` | 0 ms | [`.java`](Medium/0080-remove-duplicates-from-sorted-array-ii/Solution.java) |
| 81 | [Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) | `Array` `Binary Search` | 1 ms | [`.java`](Medium/0081-search-in-rotated-sorted-array-ii/Solution.java) |
| 86 | [Partition List](https://leetcode.com/problems/partition-list/) | `Linked List` `Two Pointers` | 1 ms | [`.java`](Medium/0086-partition-list/Solution.java) |
| 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | `Array` `Backtracking` `Bit Manipulation` | 3 ms | [`.java`](Medium/0090-subsets-ii/Solution.java) |
| 91 | [Decode Ways](https://leetcode.com/problems/decode-ways/) | `String` `Dynamic Programming` | 1 ms | [`.java`](Medium/0091-decode-ways/Solution.java) |
| 97 | [Interleaving String](https://leetcode.com/problems/interleaving-string/) | `String` `Dynamic Programming` | 1 ms | [`.java`](Medium/0097-interleaving-string/Solution.java) |
| 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | `Tree` `Depth-First Search` `Binary Search Tree` | 0 ms | [`.java`](Medium/0098-validate-binary-search-tree/Solution.java) |
| 99 | [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | `Tree` `Depth-First Search` `Binary Search Tree` | 3 ms | [`.java`](Medium/0099-recover-binary-search-tree/Solution.java) |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | `Tree` `Breadth-First Search` `Binary Tree` | 1 ms | [`.java`](Medium/0102-binary-tree-level-order-traversal/Solution.java) |
| 103 | [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | `Tree` `Breadth-First Search` `Binary Tree` | 1 ms | [`.java`](Medium/0103-binary-tree-zigzag-level-order-traversal/Solution.java) |
| 105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | `Array` `Hash Table` `Divide and Conquer` | 1 ms | [`.java`](Medium/0105-construct-binary-tree-from-preorder-and-inorder-traversal/Solution.java) |
| 113 | [Path Sum II](https://leetcode.com/problems/path-sum-ii/) | `Backtracking` `Tree` `Depth-First Search` | 1 ms | [`.java`](Medium/0113-path-sum-ii/Solution.java) |
| 120 | [Triangle](https://leetcode.com/problems/triangle/) | `Array` `Dynamic Programming` | 3 ms | [`.java`](Medium/0120-triangle/Solution.java) |
| 122 | [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | `Array` `Dynamic Programming` `Greedy` | 0 ms | [`.java`](Medium/0122-best-time-to-buy-and-sell-stock-ii/Solution.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | `Array` `Hash Table` `Union-Find` | 37 ms | [`.java`](Medium/0128-longest-consecutive-sequence/Solution.java) |
| 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | `Hash Table` `Depth-First Search` `Breadth-First Search` | 26 ms | [`.java`](Medium/0133-clone-graph/Solution.java) |
| 138 | [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) | `Hash Table` `Linked List` | 0 ms | [`.java`](Medium/0138-copy-list-with-random-pointer/Solution.java) |
| 139 | [Word Break](https://leetcode.com/problems/word-break/) | `Array` `Hash Table` `String` | 1 ms | [`.java`](Medium/0139-word-break/Solution.java) |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | `Hash Table` `Linked List` `Design` | 16 ms | [`.java`](Medium/0146-lru-cache/Solution.java) |
| 148 | [Sort List](https://leetcode.com/problems/sort-list/) | `Linked List` `Two Pointers` `Divide and Conquer` | 10 ms | [`.java`](Medium/0148-sort-list/Solution.java) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | `Array` `Math` `Stack` | 6 ms | [`.java`](Medium/0150-evaluate-reverse-polish-notation/Solution.java) |
| 151 | [Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) | `Two Pointers` `String` | 8 ms | [`.java`](Medium/0151-reverse-words-in-a-string/Solution.java) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | `Array` `Dynamic Programming` | 2 ms | [`.java`](Medium/0152-maximum-product-subarray/Solution.java) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | `Array` `Binary Search` | 0 ms | [`.java`](Medium/0153-find-minimum-in-rotated-sorted-array/Solution.java) |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | `Stack` `Design` | 31 ms | [`.java`](Medium/0155-min-stack/Solution.java) |
| 162 | [Find Peak Element](https://leetcode.com/problems/find-peak-element/) | `Array` `Binary Search` | 0 ms | [`.java`](Medium/0162-find-peak-element/Solution.java) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | `Array` `Two Pointers` `Binary Search` | 2 ms | [`.java`](Medium/0167-two-sum-ii-input-array-is-sorted/Solution.java) |
| 172 | [Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) | `Math` | 1 ms | [`.java`](Medium/0172-factorial-trailing-zeroes/Solution.java) |
| 173 | [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | `Stack` `Tree` `Design` | 18 ms | [`.java`](Medium/0173-binary-search-tree-iterator/Solution.java) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | `Array` `Math` `Two Pointers` | 0 ms | [`.java`](Medium/0189-rotate-array/Solution.java) |
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | `Array` `Dynamic Programming` | 0 ms | [`.java`](Medium/0198-house-robber/Solution.java) |
| 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | `Tree` `Depth-First Search` `Breadth-First Search` | 1 ms | [`.java`](Medium/0199-binary-tree-right-side-view/Solution.java) |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | `Array` `Depth-First Search` `Breadth-First Search` | 3 ms | [`.java`](Medium/0200-number-of-islands/Solution.java) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | `Depth-First Search` `Breadth-First Search` `Graph Theory` | 6 ms | [`.java`](Medium/0207-course-schedule/Solution.java) |
| 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | `Hash Table` `String` `Design` | 33 ms | [`.java`](Medium/0208-implement-trie-prefix-tree/Solution.java) |
| 209 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | `Array` `Binary Search` `Sliding Window` | 1 ms | [`.java`](Medium/0209-minimum-size-subarray-sum/Solution.java) |
| 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | `Depth-First Search` `Breadth-First Search` `Graph Theory` | 5 ms | [`.java`](Medium/0210-course-schedule-ii/Solution.java) |
| 213 | [House Robber II](https://leetcode.com/problems/house-robber-ii/) | `Array` `Dynamic Programming` | 0 ms | [`.java`](Medium/0213-house-robber-ii/Solution.java) |
| 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | `Array` `Divide and Conquer` `Sorting` | 80 ms | [`.java`](Medium/0215-kth-largest-element-in-an-array/Solution.java) |
| 221 | [Maximal Square](https://leetcode.com/problems/maximal-square/) | `Array` `Dynamic Programming` `Matrix` | 9 ms | [`.java`](Medium/0221-maximal-square/Solution.java) |
| 229 | [Majority Element II](https://leetcode.com/problems/majority-element-ii/) | `Array` `Hash Table` `Sorting` | 2 ms | [`.java`](Medium/0229-majority-element-ii/Solution.java) |
| 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | `Tree` `Depth-First Search` `Binary Search Tree` | 0 ms | [`.java`](Medium/0230-kth-smallest-element-in-a-bst/Solution.java) |
| 235 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | `Tree` `Depth-First Search` `Binary Search Tree` | 6 ms | [`.java`](Medium/0235-lowest-common-ancestor-of-a-binary-search-tree/Solution.java) |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | `Tree` `Depth-First Search` `Binary Tree` | 18 ms | [`.java`](Medium/0236-lowest-common-ancestor-of-a-binary-tree/Solution.java) |
| 237 | [Delete Node in a Linked List](https://leetcode.com/problems/delete-node-in-a-linked-list/) | `Linked List` | 0 ms | [`.java`](Medium/0237-delete-node-in-a-linked-list/Solution.java) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | `Array` `Prefix Sum` | 2 ms | [`.java`](Medium/0238-product-of-array-except-self/Solution.java) |
| 240 | [Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) | `Array` `Binary Search` `Divide and Conquer` | 3 ms | [`.java`](Medium/0240-search-a-2d-matrix-ii/Solution.java) |
| 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | `Array` `Two Pointers` `Binary Search` | 2 ms | [`.java`](Medium/0287-find-the-duplicate-number/Solution.java) |
| 289 | [Game of Life](https://leetcode.com/problems/game-of-life/) | `Array` `Matrix` `Simulation` | 0 ms | [`.java`](Medium/0289-game-of-life/Solution.java) |
| 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | `Array` `Binary Search` `Dynamic Programming` | 7 ms | [`.java`](Medium/0300-longest-increasing-subsequence/Solution.java) |
| 309 | [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) | `Array` `Dynamic Programming` | 1 ms | [`.java`](Medium/0309-best-time-to-buy-and-sell-stock-with-cooldown/Solution.java) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | `Array` `Dynamic Programming` `Breadth-First Search` | 19 ms | [`.java`](Medium/0322-coin-change/Solution.java) |
| 328 | [Odd Even Linked List](https://leetcode.com/problems/odd-even-linked-list/) | `Linked List` | 0 ms | [`.java`](Medium/0328-odd-even-linked-list/Solution.java) |
| 337 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | `Dynamic Programming` `Tree` `Depth-First Search` | 0 ms | [`.java`](Medium/0337-house-robber-iii/Solution.java) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | `Array` `Hash Table` `Divide and Conquer` | 10 ms | [`.java`](Medium/0347-top-k-frequent-elements/Solution.java) |
| 355 | [Design Twitter](https://leetcode.com/problems/design-twitter/) | `Hash Table` `Linked List` `Design` | 38 ms | [`.java`](Medium/0355-design-twitter/Solution.java) |
| 371 | [Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | `Math` `Bit Manipulation` | 0 ms | [`.java`](Medium/0371-sum-of-two-integers/Solution.java) |
| 377 | [Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | `Array` `Dynamic Programming` | 2 ms | [`.java`](Medium/0377-combination-sum-iv/Solution.java) |
| 378 | [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) | `Array` `Binary Search` `Sorting` | 0 ms | [`.java`](Medium/0378-kth-smallest-element-in-a-sorted-matrix/Solution.java) |
| 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | `Array` `Hash Table` `Math` | 27 ms | [`.java`](Medium/0380-insert-delete-getrandom-o1/Solution.java) |
| 384 | [Shuffle an Array](https://leetcode.com/problems/shuffle-an-array/) | `Array` `Math` `Design` | 57 ms | [`.java`](Medium/0384-shuffle-an-array/Solution.java) |
| 406 | [Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | `Array` `Binary Indexed Tree` `Segment Tree` | 7 ms | [`.java`](Medium/0406-queue-reconstruction-by-height/Solution.java) |
| 416 | [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | `Array` `Dynamic Programming` `Knapsack Problem` | 27 ms | [`.java`](Medium/0416-partition-equal-subset-sum/Solution.java) |
| 417 | [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | `Array` `Depth-First Search` `Breadth-First Search` | 4 ms | [`.java`](Medium/0417-pacific-atlantic-water-flow/Solution.java) |
| 421 | [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) | `Array` `Hash Table` `Bit Manipulation` | 19 ms | [`.java`](Medium/0421-maximum-xor-of-two-numbers-in-an-array/Solution.java) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | `Hash Table` `String` `Sliding Window` | 7 ms | [`.java`](Medium/0424-longest-repeating-character-replacement/Solution.java) |
| 435 | [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | `Array` `Dynamic Programming` `Greedy` | 48 ms | [`.java`](Medium/0435-non-overlapping-intervals/Solution.java) |
| 437 | [Path Sum III](https://leetcode.com/problems/path-sum-iii/) | `Tree` `Depth-First Search` `Binary Tree` | 3 ms | [`.java`](Medium/0437-path-sum-iii/Solution.java) |
| 438 | [Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | `Hash Table` `String` `Sliding Window` | 10 ms | [`.java`](Medium/0438-find-all-anagrams-in-a-string/Solution.java) |
| 443 | [String Compression](https://leetcode.com/problems/string-compression/) | `Two Pointers` `String` | 1 ms | [`.java`](Medium/0443-string-compression/Solution.java) |
| 450 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | `Tree` `Binary Search Tree` `Binary Tree` | 0 ms | [`.java`](Medium/0450-delete-node-in-a-bst/Solution.java) |
| 452 | [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | `Array` `Greedy` `Sorting` | 52 ms | [`.java`](Medium/0452-minimum-number-of-arrows-to-burst-balloons/Solution.java) |
| 453 | [Minimum Moves to Equal Array Elements](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/) | `Array` `Math` | 2 ms | [`.java`](Medium/0453-minimum-moves-to-equal-array-elements/Solution.java) |
| 462 | [Minimum Moves to Equal Array Elements II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/) | `Array` `Math` `Sorting` | 9 ms | [`.java`](Medium/0462-minimum-moves-to-equal-array-elements-ii/Solution.java) |
| 468 | [Validate IP Address](https://leetcode.com/problems/validate-ip-address/) | `String` | 1 ms | [`.java`](Medium/0468-validate-ip-address/Solution.java) |
| 475 | [Heaters](https://leetcode.com/problems/heaters/) | `Array` `Two Pointers` `Binary Search` | 16 ms | [`.java`](Medium/0475-heaters/Solution.java) |
| 494 | [Target Sum](https://leetcode.com/problems/target-sum/) | `Array` `Dynamic Programming` `Backtracking` | 3 ms | [`.java`](Medium/0494-target-sum/Solution.java) |
| 516 | [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) | `String` `Dynamic Programming` | 18 ms | [`.java`](Medium/0516-longest-palindromic-subsequence/Solution.java) |
| 518 | [Coin Change II](https://leetcode.com/problems/coin-change-ii/) | `Array` `Dynamic Programming` `Knapsack Problem` | 7 ms | [`.java`](Medium/0518-coin-change-ii/Solution.java) |
| 532 | [K-diff Pairs in an Array](https://leetcode.com/problems/k-diff-pairs-in-an-array/) | `Array` `Hash Table` `Two Pointers` | 69 ms | [`.java`](Medium/0532-k-diff-pairs-in-an-array/Solution.java) |
| 535 | [Encode and Decode TinyURL](https://leetcode.com/problems/encode-and-decode-tinyurl/) | `Hash Table` `String` `Design` | 3 ms | [`.java`](Medium/0535-encode-and-decode-tinyurl/Solution.java) |
| 542 | [01 Matrix](https://leetcode.com/problems/01-matrix/) | `Array` `Dynamic Programming` `Breadth-First Search` | 16 ms | [`.java`](Medium/0542-01-matrix/Solution.java) |
| 547 | [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | `Depth-First Search` `Breadth-First Search` `Union-Find` | 1 ms | [`.java`](Medium/0547-number-of-provinces/Solution.java) |
| 560 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | `Array` `Hash Table` `Prefix Sum` | 24 ms | [`.java`](Medium/0560-subarray-sum-equals-k/Solution.java) |
| 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | `Hash Table` `Two Pointers` `String` | 5 ms | [`.java`](Medium/0567-permutation-in-string/Solution.java) |
| 641 | [Design Circular Deque](https://leetcode.com/problems/design-circular-deque/) | `Array` `Linked List` `Design` | 5 ms | [`.java`](Medium/0641-design-circular-deque/Solution.java) |
| 647 | [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | `Two Pointers` `String` `Dynamic Programming` | 5 ms | [`.java`](Medium/0647-palindromic-substrings/Solution.java) |
| 658 | [Find K Closest Elements](https://leetcode.com/problems/find-k-closest-elements/) | `Array` `Two Pointers` `Binary Search` | 4 ms | [`.java`](Medium/0658-find-k-closest-elements/Solution.java) |
| 695 | [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | `Array` `Depth-First Search` `Breadth-First Search` | 2 ms | [`.java`](Medium/0695-max-area-of-island/Solution.java) |
| 701 | [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/) | `Tree` `Binary Search Tree` `Binary Tree` | 0 ms | [`.java`](Medium/0701-insert-into-a-binary-search-tree/Solution.java) |
| 707 | [Design Linked List](https://leetcode.com/problems/design-linked-list/) | `Linked List` `Design` | 7 ms | [`.java`](Medium/0707-design-linked-list/Solution.java) |
| 735 | [Asteroid Collision](https://leetcode.com/problems/asteroid-collision/) | `Array` `Stack` `Simulation` | 5 ms | [`.java`](Medium/0735-asteroid-collision/Solution.java) |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | `Array` `Stack` `Monotonic Stack` | 24 ms | [`.java`](Medium/0739-daily-temperatures/Solution.java) |
| 740 | [Delete and Earn](https://leetcode.com/problems/delete-and-earn/) | `Array` `Hash Table` `Dynamic Programming` | 2 ms | [`.java`](Medium/0740-delete-and-earn/Solution.java) |
| 787 | [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | `Dynamic Programming` `Depth-First Search` `Breadth-First Search` | 7 ms | [`.java`](Medium/0787-cheapest-flights-within-k-stops/Solution.java) |
| 795 | [Number of Subarrays with Bounded Maximum](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/) | `Array` `Two Pointers` | 4 ms | [`.java`](Medium/0795-number-of-subarrays-with-bounded-maximum/Solution.java) |
| 802 | [Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/) | `Depth-First Search` `Breadth-First Search` `Graph Theory` | 4 ms | [`.java`](Medium/0802-find-eventual-safe-states/Solution.java) |
| 853 | [Car Fleet](https://leetcode.com/problems/car-fleet/) | `Array` `Stack` `Sorting` | 66 ms | [`.java`](Medium/0853-car-fleet/Solution.java) |
| 863 | [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) | `Hash Table` `Tree` `Depth-First Search` | 12 ms | [`.java`](Medium/0863-all-nodes-distance-k-in-binary-tree/Solution.java) |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | `Array` `Binary Search` | 8 ms | [`.java`](Medium/0875-koko-eating-bananas/Solution.java) |
| 904 | [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) | `Array` `Hash Table` `Sliding Window` | 8 ms | [`.java`](Medium/0904-fruit-into-baskets/Solution.java) |
| 912 | [Sort an Array](https://leetcode.com/problems/sort-an-array/) | `Array` `Divide and Conquer` `Sorting` | 25 ms | [`.java`](Medium/0912-sort-an-array/Solution.java) |
| 926 | [Flip String to Monotone Increasing](https://leetcode.com/problems/flip-string-to-monotone-increasing/) | `String` `Dynamic Programming` | 11 ms | [`.java`](Medium/0926-flip-string-to-monotone-increasing/Solution.java) |
| 931 | [Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/) | `Array` `Dynamic Programming` `Matrix` | 5 ms | [`.java`](Medium/0931-minimum-falling-path-sum/Solution.java) |
| 994 | [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | `Array` `Breadth-First Search` `Matrix` | 2 ms | [`.java`](Medium/0994-rotting-oranges/Solution.java) |
| 1004 | [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) | `Array` `Binary Search` `Sliding Window` | 4 ms | [`.java`](Medium/1004-max-consecutive-ones-iii/Solution.java) |
| 1008 | [Construct Binary Search Tree from Preorder Traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) | `Array` `Stack` `Tree` | 0 ms | [`.java`](Medium/1008-construct-binary-search-tree-from-preorder-traversal/Solution.java) |
| 1035 | [Uncrossed Lines](https://leetcode.com/problems/uncrossed-lines/) | `Array` `Dynamic Programming` `Longest Common Subsequence` | 5 ms | [`.java`](Medium/1035-uncrossed-lines/Solution.java) |
| 1049 | [Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) | `Array` `Dynamic Programming` `Knapsack Problem` | 2 ms | [`.java`](Medium/1049-last-stone-weight-ii/Solution.java) |
| 1094 | [Car Pooling](https://leetcode.com/problems/car-pooling/) | `Array` `Sorting` `Heap (Priority Queue)` | 2 ms | [`.java`](Medium/1094-car-pooling/Solution.java) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | `String` `Dynamic Programming` `Longest Common Subsequence` | 11 ms | [`.java`](Medium/1143-longest-common-subsequence/Solution.java) |
| 1170 | [Compare Strings by Frequency of the Smallest Character](https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/) | `Array` `Hash Table` `String` | 5 ms | [`.java`](Medium/1170-compare-strings-by-frequency-of-the-smallest-character/Solution.java) |
| 1201 | [Ugly Number III](https://leetcode.com/problems/ugly-number-iii/) | `Math` `Binary Search` `Combinatorics` | 4 ms | [`.java`](Medium/1201-ugly-number-iii/Solution.java) |
| 1247 | [Minimum Swaps to Make Strings Equal](https://leetcode.com/problems/minimum-swaps-to-make-strings-equal/) | `Math` `String` `Greedy` | 1 ms | [`.java`](Medium/1247-minimum-swaps-to-make-strings-equal/Solution.java) |
| 1248 | [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) | `Array` `Hash Table` `Math` | 4 ms | [`.java`](Medium/1248-count-number-of-nice-subarrays/Solution.java) |
| 1315 | [Sum of Nodes with Even-Valued Grandparent](https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/) | `Tree` `Depth-First Search` `Breadth-First Search` | 1 ms | [`.java`](Medium/1315-sum-of-nodes-with-even-valued-grandparent/Solution.java) |
| 1357 | [Apply Discount Every n Orders](https://leetcode.com/problems/apply-discount-every-n-orders/) | `Array` `Hash Table` `Design` | 109 ms | [`.java`](Medium/1357-apply-discount-every-n-orders/Solution.java) |
| 1448 | [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | `Tree` `Depth-First Search` `Breadth-First Search` | 2 ms | [`.java`](Medium/1448-count-good-nodes-in-binary-tree/Solution.java) |
| 1466 | [Reorder Routes to Make All Paths Lead to the City Zero](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/) | `Depth-First Search` `Breadth-First Search` `Graph Theory` | 36 ms | [`.java`](Medium/1466-reorder-routes-to-make-all-paths-lead-to-the-city-zero/Solution.java) |
| 1497 | [Check If Array Pairs Are Divisible by k](https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/) | `Array` `Hash Table` `Counting` | 4 ms | [`.java`](Medium/1497-check-if-array-pairs-are-divisible-by-k/Solution.java) |
| 1679 | [Max Number of K-Sum Pairs](https://leetcode.com/problems/max-number-of-k-sum-pairs/) | `Array` `Hash Table` `Two Pointers` | 23 ms | [`.java`](Medium/1679-max-number-of-k-sum-pairs/Solution.java) |
| 1992 | [Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/) | `Array` `Depth-First Search` `Breadth-First Search` | 11 ms | [`.java`](Medium/1992-find-all-groups-of-farmland/Solution.java) |
| 2043 | [Simple Bank System](https://leetcode.com/problems/simple-bank-system/) | `Array` `Hash Table` `Design` | 95 ms | [`.java`](Medium/2043-simple-bank-system/Solution.java) |
| 2104 | [Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/) | `Array` `Stack` `Monotonic Stack` | 19 ms | [`.java`](Medium/2104-sum-of-subarray-ranges/Solution.java) |
| 2256 | [Minimum Average Difference](https://leetcode.com/problems/minimum-average-difference/) | `Array` `Prefix Sum` | 4 ms | [`.java`](Medium/2256-minimum-average-difference/Solution.java) |
| 2295 | [Replace Elements in an Array](https://leetcode.com/problems/replace-elements-in-an-array/) | `Array` `Hash Table` `Simulation` | 36 ms | [`.java`](Medium/2295-replace-elements-in-an-array/Solution.java) |
| 2385 | [Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/) | `Hash Table` `Tree` `Depth-First Search` | 11 ms | [`.java`](Medium/2385-amount-of-time-for-binary-tree-to-be-infected/Solution.java) |
| 2491 | [Divide Players Into Teams of Equal Skill](https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/) | `Array` `Hash Table` `Two Pointers` | 20 ms | [`.java`](Medium/2491-divide-players-into-teams-of-equal-skill/Solution.java) |
| 2498 | [Frog Jump II](https://leetcode.com/problems/frog-jump-ii/) | `Array` `Binary Search` `Greedy` | 3 ms | [`.java`](Medium/2498-frog-jump-ii/Solution.java) |
| 2542 | [Maximum Subsequence Score](https://leetcode.com/problems/maximum-subsequence-score/) | `Array` `Greedy` `Sorting` | 77 ms | [`.java`](Medium/2542-maximum-subsequence-score/Solution.java) |
| 2785 | [Sort Vowels in a String](https://leetcode.com/problems/sort-vowels-in-a-string/) | `String` `Sorting` | 52 ms | [`.java`](Medium/2785-sort-vowels-in-a-string/Solution.java) |
| 2896 | [Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/) | `String` `Dynamic Programming` | 1 ms | [`.java`](Medium/2896-apply-operations-to-make-two-strings-equal/Solution.java) |
| 3732 | [Maximum Product of Three Elements After One Replacement](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/) | `Array` `Math` `Greedy` | 21 ms | [`.java`](Medium/3732-maximum-product-of-three-elements-after-one-replacement/Solution.java) |
| 3738 | [Longest Non-Decreasing Subarray After Replacing at Most One Element](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/) | `Array` `Dynamic Programming` | 25 ms | [`.java`](Medium/3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element/Solution.java) |
| 3872 | [Longest Arithmetic Sequence After Changing At Most One Element](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/) | `Array` `Enumeration` | 26 ms | [`.java`](Medium/3872-longest-arithmetic-sequence-after-changing-at-most-one-element/Solution.java) |
| 3983 | [Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/) | `Two Pointers` `String` | 13 ms | [`.java`](Medium/3983-subsequence-after-one-replacement/Solution.java) |
| 4140 | [Count Pairs With Equal Digit Sum and Index Gap](https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/) | — | 302 ms | [`.java`](Medium/4140-count-pairs-with-equal-digit-sum-and-index-gap/Solution.java) |
| 4141 | [Longest Subsequence With Prime Differences II](https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/) | — | 79 ms | [`.java`](Medium/4141-longest-subsequence-with-prime-differences-ii/Solution.java) |

</details>

<details>
<summary><b>🔴 <code>case HARD -></code></b> 32 solutions</summary>

| id | Problem | Topics | Runtime | Solution |
|---:|:--------|:-------|:-------:|:--------:|
| 4 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | `Array` `Binary Search` `Divide and Conquer` | 3 ms | [`.java`](Hard/0004-median-of-two-sorted-arrays/Solution.java) |
| 10 | [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | `String` `Dynamic Programming` `Recursion` | 2 ms | [`.java`](Hard/0010-regular-expression-matching/Solution.java) |
| 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | `Linked List` `Recursion` | 0 ms | [`.java`](Hard/0025-reverse-nodes-in-k-group/Solution.java) |
| 41 | [First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | `Array` `Hash Table` | 19 ms | [`.java`](Hard/0041-first-missing-positive/Solution.java) |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | `Array` `Two Pointers` `Dynamic Programming` | 0 ms | [`.java`](Hard/0042-trapping-rain-water/Solution.java) |
| 44 | [Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) | `String` `Dynamic Programming` `Greedy` | 56 ms | [`.java`](Hard/0044-wildcard-matching/Solution.java) |
| 51 | [N-Queens](https://leetcode.com/problems/n-queens/) | `Array` `Backtracking` `Algorithm X` | 2 ms | [`.java`](Hard/0051-n-queens/Solution.java) |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | `Hash Table` `String` `Sliding Window` | 2 ms | [`.java`](Hard/0076-minimum-window-substring/Solution.java) |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | `Array` `Stack` `Monotonic Stack` | 9 ms | [`.java`](Hard/0084-largest-rectangle-in-histogram/Solution.java) |
| 115 | [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | `String` `Dynamic Programming` | 11 ms | [`.java`](Hard/0115-distinct-subsequences/Solution.java) |
| 123 | [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | `Array` `Dynamic Programming` | 1 ms | [`.java`](Hard/0123-best-time-to-buy-and-sell-stock-iii/Solution.java) |
| 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | `Dynamic Programming` `Tree` `Depth-First Search` | 1 ms | [`.java`](Hard/0124-binary-tree-maximum-path-sum/Solution.java) |
| 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | `Array` `Queue` `Sliding Window` | 30 ms | [`.java`](Hard/0239-sliding-window-maximum/Solution.java) |
| 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | `Two Pointers` `Design` `Sorting` | 131 ms | [`.java`](Hard/0295-find-median-from-data-stream/Solution.java) |
| 297 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | `String` `Tree` `Depth-First Search` | 15 ms | [`.java`](Hard/0297-serialize-and-deserialize-binary-tree/Solution.java) |
| 329 | [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) | `Array` `Dynamic Programming` `Depth-First Search` | 18 ms | [`.java`](Hard/0329-longest-increasing-path-in-a-matrix/Solution.java) |
| 403 | [Frog Jump](https://leetcode.com/problems/frog-jump/) | `Array` `Dynamic Programming` | 52 ms | [`.java`](Hard/0403-frog-jump/Solution.java) |
| 502 | [IPO](https://leetcode.com/problems/ipo/) | `Array` `Greedy` `Sorting` | 109 ms | [`.java`](Hard/0502-ipo/Solution.java) |
| 591 | [Tag Validator](https://leetcode.com/problems/tag-validator/) | `String` `Stack` | 1 ms | [`.java`](Hard/0591-tag-validator/Solution.java) |
| 798 | [Smallest Rotation with Highest Score](https://leetcode.com/problems/smallest-rotation-with-highest-score/) | `Array` `Prefix Sum` | 7 ms | [`.java`](Hard/0798-smallest-rotation-with-highest-score/Solution.java) |
| 887 | [Super Egg Drop](https://leetcode.com/problems/super-egg-drop/) | `Math` `Binary Search` `Dynamic Programming` | 220 ms | [`.java`](Hard/0887-super-egg-drop/Solution.java) |
| 899 | [Orderly Queue](https://leetcode.com/problems/orderly-queue/) | `Math` `String` `Sorting` | 3 ms | [`.java`](Hard/0899-orderly-queue/Solution.java) |
| 956 | [Tallest Billboard](https://leetcode.com/problems/tallest-billboard/) | `Array` `Dynamic Programming` `Meet in the Middle` | 25 ms | [`.java`](Hard/0956-tallest-billboard/Solution.java) |
| 987 | [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) | `Hash Table` `Tree` `Depth-First Search` | 3 ms | [`.java`](Hard/0987-vertical-order-traversal-of-a-binary-tree/Solution.java) |
| 992 | [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) | `Array` `Hash Table` `Sliding Window` | 6 ms | [`.java`](Hard/0992-subarrays-with-k-different-integers/Solution.java) |
| 1172 | [Dinner Plate Stacks](https://leetcode.com/problems/dinner-plate-stacks/) | `Hash Table` `Stack` `Design` | 65 ms | [`.java`](Hard/1172-dinner-plate-stacks/Solution.java) |
| 1192 | [Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/) | `Depth-First Search` `Graph Theory` `Biconnected Component` | 104 ms | [`.java`](Hard/1192-critical-connections-in-a-network/Solution.java) |
| 1203 | [Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) | `Depth-First Search` `Breadth-First Search` `Graph Theory` | 21 ms | [`.java`](Hard/1203-sort-items-by-groups-respecting-dependencies/Solution.java) |
| 1944 | [Number of Visible People in a Queue](https://leetcode.com/problems/number-of-visible-people-in-a-queue/) | `Array` `Stack` `Monotonic Stack` | 6 ms | [`.java`](Hard/1944-number-of-visible-people-in-a-queue/Solution.java) |
| 2223 | [Sum of Scores of Built Strings](https://leetcode.com/problems/sum-of-scores-of-built-strings/) | `String` `Binary Search` `Rolling Hash` | 9 ms | [`.java`](Hard/2223-sum-of-scores-of-built-strings/Solution.java) |
| 3500 | [Minimum Cost to Divide Array Into Subarrays](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/) | `Array` `Dynamic Programming` `Prefix Sum` | 34 ms | [`.java`](Hard/3500-minimum-cost-to-divide-array-into-subarrays/Solution.java) |
| 4142 | [Smallest Balanced Split Queries](https://leetcode.com/problems/smallest-balanced-split-queries/) | — | 60 ms | [`.java`](Hard/4142-smallest-balanced-split-queries/Solution.java) |

</details>

## ▶️ `public static void main(String[] args)`

```bash
git clone https://github.com/Prajin19/java-dsa-solutions.git
cd java-dsa-solutions
```

Open any `Solution.java` and paste it straight into the LeetCode editor to run it. New accepted solutions are committed here automatically as soon as they pass.

## 🤝 `profile.connect();`

<div align="center">

<a href="https://leetcode.com/u/Prajin19/"><img src="https://img.shields.io/badge/LeetCode-FFA116?style=for-the-badge&logo=leetcode&logoColor=black" alt="LeetCode"/></a>
<a href="https://github.com/Prajin19"><img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/></a>

`if (helpful) repo.star();` ⭐

<img src="assets/java-footer.svg" width="100%" alt="End of Solutions.java: 329 accepted"/>

</div>
