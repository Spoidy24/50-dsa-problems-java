# 50 DSA Problems in Java

A practice collection of **50 classic Data Structures & Algorithms problems** solved in Java, organised by topic. Each file is self-contained: it states the problem, explains the approach, gives time/space complexity, and includes a small `main` demo so you can run it and see the output.

This repository is a learning/practice collection put together for revision and interview-style preparation — the value is in reading, running, and re-solving each problem yourself.

## Topics

| Topic | Problems |
|---|---|
| [Arrays](#arrays) | 7 |
| [Strings](#strings) | 6 |
| [Searching & Sorting](#searching-sorting) | 5 |
| [Recursion & Backtracking](#recursion-backtracking) | 5 |
| [Linked List](#linked-list) | 5 |
| [Stack & Queue](#stack-queue) | 5 |
| [Trees](#trees) | 5 |
| [Graphs](#graphs) | 4 |
| [Dynamic Programming](#dynamic-programming) | 5 |
| [Maths & Bit Manipulation](#maths-bit-manipulation) | 3 |
| **Total** | **50** |

## Arrays

| # | Problem | Time | Space |
|---|---|---|---|
| 1 | [Two Sum](arrays/TwoSum.java) | `O(n)` | `O(n)` |
| 2 | [Best Time to Buy and Sell Stock](arrays/BestTimeToBuyAndSellStock.java) | `O(n)` | `O(1)` |
| 3 | [Maximum Subarray (Kadane's Algorithm)](arrays/MaximumSubarray.java) | `O(n)` | `O(1)` |
| 4 | [Move Zeroes](arrays/MoveZeroes.java) | `O(n)` | `O(1)` |
| 5 | [Rotate Array](arrays/RotateArray.java) | `O(n)` | `O(1)` |
| 6 | [Product of Array Except Self](arrays/ProductOfArrayExceptSelf.java) | `O(n)` | `O(1) extra (output excluded)` |
| 7 | [Container With Most Water](arrays/ContainerWithMostWater.java) | `O(n)` | `O(1)` |

## Strings

| # | Problem | Time | Space |
|---|---|---|---|
| 8 | [Valid Anagram](strings/ValidAnagram.java) | `O(n)` | `O(1) for a fixed alphabet` |
| 9 | [Valid Palindrome](strings/ValidPalindrome.java) | `O(n)` | `O(1)` |
| 10 | [Longest Substring Without Repeating Characters](strings/LongestSubstringWithoutRepeating.java) | `O(n)` | `O(min(n, alphabet))` |
| 11 | [Group Anagrams](strings/GroupAnagrams.java) | `O(n * k log k)` | `O(n * k)` |
| 12 | [Reverse Words in a String](strings/ReverseWordsInString.java) | `O(n)` | `O(n)` |
| 13 | [Longest Common Prefix](strings/LongestCommonPrefix.java) | `O(S) total characters` | `O(1)` |

## Searching & Sorting

| # | Problem | Time | Space |
|---|---|---|---|
| 14 | [Binary Search](searching-sorting/BinarySearch.java) | `O(log n)` | `O(1)` |
| 15 | [Search in Rotated Sorted Array](searching-sorting/SearchInRotatedSortedArray.java) | `O(log n)` | `O(1)` |
| 16 | [Merge Sort](searching-sorting/MergeSort.java) | `O(n log n)` | `O(n)` |
| 17 | [Quick Sort](searching-sorting/QuickSort.java) | `O(n log n) average, O(n^2) worst` | `O(log n) average stack` |
| 18 | [Kth Largest Element in an Array](searching-sorting/KthLargestElement.java) | `O(n log k)` | `O(k)` |

## Recursion & Backtracking

| # | Problem | Time | Space |
|---|---|---|---|
| 19 | [Tower of Hanoi](recursion/TowerOfHanoi.java) | `O(2^n)` | `O(n) stack` |
| 20 | [Subsets (Power Set)](recursion/Subsets.java) | `O(n * 2^n)` | `O(n) stack` |
| 21 | [Permutations](recursion/Permutations.java) | `O(n * n!)` | `O(n) stack` |
| 22 | [N-Queens](recursion/NQueens.java) | `O(n!)` | `O(n)` |
| 23 | [Combination Sum](recursion/CombinationSum.java) | `O(2^t) roughly, t = target/min candidate` | `O(t) stack` |

## Linked List

| # | Problem | Time | Space |
|---|---|---|---|
| 24 | [Reverse Linked List](linked-list/ReverseLinkedList.java) | `O(n)` | `O(1)` |
| 25 | [Merge Two Sorted Lists](linked-list/MergeTwoSortedLists.java) | `O(n + m)` | `O(1)` |
| 26 | [Linked List Cycle](linked-list/LinkedListCycle.java) | `O(n)` | `O(1)` |
| 27 | [Remove Nth Node From End of List](linked-list/RemoveNthNodeFromEnd.java) | `O(n)` | `O(1)` |
| 28 | [Palindrome Linked List](linked-list/PalindromeLinkedList.java) | `O(n)` | `O(1)` |

## Stack & Queue

| # | Problem | Time | Space |
|---|---|---|---|
| 29 | [Valid Parentheses](stack-queue/ValidParentheses.java) | `O(n)` | `O(n)` |
| 30 | [Min Stack](stack-queue/MinStack.java) | `O(1) per operation` | `O(n)` |
| 31 | [Evaluate Reverse Polish Notation](stack-queue/EvaluateReversePolishNotation.java) | `O(n)` | `O(n)` |
| 32 | [Daily Temperatures](stack-queue/DailyTemperatures.java) | `O(n)` | `O(n)` |
| 33 | [Implement Queue Using Stacks](stack-queue/QueueUsingStacks.java) | `Amortised O(1) per operation` | `O(n)` |

## Trees

| # | Problem | Time | Space |
|---|---|---|---|
| 34 | [Maximum Depth of Binary Tree](trees/MaximumDepthOfBinaryTree.java) | `O(n)` | `O(h) stack` |
| 35 | [Invert Binary Tree](trees/InvertBinaryTree.java) | `O(n)` | `O(h) stack` |
| 36 | [Binary Tree Level Order Traversal](trees/BinaryTreeLevelOrderTraversal.java) | `O(n)` | `O(n)` |
| 37 | [Validate Binary Search Tree](trees/ValidateBinarySearchTree.java) | `O(n)` | `O(h) stack` |
| 38 | [Lowest Common Ancestor of a BST](trees/LowestCommonAncestorBST.java) | `O(h)` | `O(1)` |

## Graphs

| # | Problem | Time | Space |
|---|---|---|---|
| 39 | [Breadth-First Search (BFS)](graphs/BreadthFirstSearch.java) | `O(V + E)` | `O(V)` |
| 40 | [Depth-First Search (DFS)](graphs/DepthFirstSearch.java) | `O(V + E)` | `O(V)` |
| 41 | [Number of Islands](graphs/NumberOfIslands.java) | `O(rows * cols)` | `O(rows * cols) worst-case stack` |
| 42 | [Course Schedule (Cycle Detection / Topological Sort)](graphs/CourseSchedule.java) | `O(V + E)` | `O(V + E)` |

## Dynamic Programming

| # | Problem | Time | Space |
|---|---|---|---|
| 43 | [Climbing Stairs](dynamic-programming/ClimbingStairs.java) | `O(n)` | `O(1)` |
| 44 | [Coin Change](dynamic-programming/CoinChange.java) | `O(amount * coins)` | `O(amount)` |
| 45 | [Longest Increasing Subsequence](dynamic-programming/LongestIncreasingSubsequence.java) | `O(n log n)` | `O(n)` |
| 46 | [House Robber](dynamic-programming/HouseRobber.java) | `O(n)` | `O(1)` |
| 47 | [Edit Distance (Levenshtein)](dynamic-programming/EditDistance.java) | `O(m * n)` | `O(m * n)` |

## Maths & Bit Manipulation

| # | Problem | Time | Space |
|---|---|---|---|
| 48 | [Sieve of Eratosthenes (Count Primes)](maths-bit-manipulation/SieveOfEratosthenes.java) | `O(n log log n)` | `O(n)` |
| 49 | [Single Number](maths-bit-manipulation/SingleNumber.java) | `O(n)` | `O(1)` |
| 50 | [Fast Exponentiation (Power)](maths-bit-manipulation/FastExponentiation.java) | `O(log n)` | `O(1)` |

## How to Run

You need a JDK (Java 17 or newer recommended). Every file compiles and runs on its own — no build tool or external libraries required.

```bash
# Compile and run a single solution
javac arrays/TwoSum.java
java -cp arrays TwoSum

# Compile everything at once
find . -name '*.java' | xargs javac
```

## Complexity Notes

- Complexities in the table refer to the algorithm used in each file; `n` is the input size unless stated otherwise (e.g. `V`/`E` for graph vertices/edges, `h` for tree height).
- Where a solution trades space for speed (hash maps, DP tables), the file header explains why.
- A few problems (N-Queens, permutations, subsets) are inherently exponential — the goal there is pruning and clean backtracking, not polynomial time.

## Structure

```
50-dsa-problems-java/
├── arrays/  (7 problems)
├── strings/  (6 problems)
├── searching-sorting/  (5 problems)
├── recursion/  (5 problems)
├── linked-list/  (5 problems)
├── stack-queue/  (5 problems)
├── trees/  (5 problems)
├── graphs/  (4 problems)
├── dynamic-programming/  (5 problems)
├── maths-bit-manipulation/  (3 problems)
└── README.md
```

Happy coding! 🚀
