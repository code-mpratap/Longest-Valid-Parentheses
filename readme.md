# Longest Valid Parentheses

## Problem
Return the length of the longest valid parentheses substring.

## Intuition

- A valid parentheses substring always starts after the last unmatched parenthesis.
- Instead of storing the parentheses themselves, store their **indices** in a stack.
- Whenever a matching pair is found, the top of the stack represents the index just before the start of the current valid substring.
- Therefore, the length of the current valid substring can be calculated as **`currentIndex - stack.peek()`**.
- Keep updating the maximum length while traversing the string.

## Approach

- Use a stack to store the indices of parentheses.
- Push `-1` initially to act as the base index.
- Traverse the string one character at a time.
  - If the current character is '(', **push** its index onto the stack.
  - Otherwise (')'), **pop** the top element from the stack.
    - If the stack becomes **empty**, push the current index as the new base.
    - Otherwise, calculate the current valid substring length and update the maximum length.

## Complexity
Time: O(n)

Space: O(n)
