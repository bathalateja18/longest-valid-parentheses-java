# longest-valid-parentheses-java

# Longest Valid Parentheses - Java Implementation

## 📌 Problem Description
Given a string containing just the characters `'('` and `')'`, find the length of the longest valid (well-formed) parentheses substring.

---

## ⚡ Solution Breakdown

### 1. Brute Force Approach
* **Core Idea:** Generate all O(N^2) substrings and validate each substring of length L in O(L) time.
* **Time Complexity:** O(N^3)
* **Space Complexity:** O(1)

### 2. Optimal Approach (Stack-based)
* **Core Idea:** Store indices in a Stack to track boundaries. Initialize the stack with `-1` as a virtual boundary before index 0.
* **Algorithm:**
  1. Push `-1` onto the stack to act as an initial boundary.
  2. Iterate through the string character by character:
     * If `'('` is encountered, push its index onto the stack.
     * If `')'` is encountered, pop the top index.
     * If the stack becomes empty after popping, push the current index as the new invalid boundary.
     * If the stack is NOT empty, calculate the length of the current valid substring: `i - stack.peek()` and update the maximum answer.
* **Time Complexity:** O(N) — Single pass through the string.
* **Space Complexity:** O(N) — Auxiliary space for stack storage.

---

## 💻 Tech Stack & Setup
* **Language:** Java 8+
* **IDE/Tools used:** Eclipse IDE / Standard Java Compiler

### How to Run Locally:
1. Clone the repository:
 git clone [https://github.com/bathalateja18/longest-valid-parentheses-java.git](https://github.com/bathalateja18/longest-valid-parentheses-java.git)
