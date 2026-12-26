# Hashing DSA Revision

Six completed problems covering frequency arrays, HashSet operations, XOR, and sequence detection.

## Problems

| # | Problem | Platform | Technique | Time | Space |
|---|---|---|---|---|---|
| 1 | [Intersection of Two Arrays](IntersectionOfTwoArrays.java) | LeetCode 349 | HashSet | O(n + m) average | O(n + m) |
| 2 | [Single Number](SingleNumber.java) | LeetCode 136 | XOR | O(n) | O(1) |
| 3 | [Count Distinct Elements](CountDistinctElements.java) | GFG | HashSet | O(n) average | O(n) |
| 4 | [Union of Two Arrays](UnionOfTwoArrays.java) | GFG | HashSet | O(n + m) average | O(n + m) |
| 5 | [Ransom Note](RansomNote.java) | LeetCode 383 | Frequency array | O(n + m) | O(1) — 26 entries |
| 6 | [Longest Consecutive Sequence](LongestConsecutiveSequence.java) | LeetCode 128 | HashSet | O(n) average | O(n) |

## Revision concepts

- **HashSet:** stores unique values; use `add()`, `contains()`, and `size()`.
- **Intersection:** keep values present in both arrays and avoid duplicates.
- **Union:** combine values from both arrays without duplicates.
- **Frequency array:** count available characters, then consume one count for each required character.
- **XOR:** `x ^ x = 0` and `x ^ 0 = x`; duplicate pairs cancel out.
- **Longest consecutive sequence:** only start counting from a value whose predecessor is absent.

## How to revise each problem

1. Read the problem and example.
2. Explain the approach before coding.
3. Trace the important set/frequency changes.
4. State time and space complexity.

All solutions are written in Java. The GFG files expose reusable methods; LeetCode files use the corresponding `Solution` method signature inside a uniquely named class so the files can coexist in this repository.
