## KMP String Matching Algorithm

This repository contains an implementation of the Knuth–Morris–Pratt (KMP) algorithm for efficient substring search.
The program builds the LPS (Longest Prefix Suffix) array and uses it to find all occurrences of a pattern within a text.

#### Features

Builds the LPS array for the pattern

Searches for pattern occurrences in linear time

Prints all starting indexes where the pattern appears

Includes sample inputs, outputs, and complexity analysis

#### How It Works

The KMP algorithm consists of two main steps:

1. LPS Array Construction

The LPS array stores, for each position in the pattern, the length of the longest prefix which is also a suffix.

2. Pattern Search

The algorithm compares characters of the text and pattern.
When mismatches occur, it uses the LPS array to avoid redundant comparisons.

## Time and Space Complexity

##### Time Complexity:

LPS construction: O(m)

Pattern search: O(n)

Total: O(n + m)

##### Space Complexity:

LPS array: O(m)

Additional variables: O(1)

Total: O(m)