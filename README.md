# DNA Sequence Comparison using LCS

A Java implementation of the **Longest Common Subsequence (LCS)** algorithm using bottom-up Dynamic Programming to compare real biological DNA sequences from human (*Homo sapiens*) and chimpanzee (*Pan troglodytes*).

> *"Measuring evolutionary closeness by finding the longest shared nucleotide pattern."*

---

## Project Overview

DNA sequences consist of four nucleotide bases: Adenine (`A`), Thymine (`T`), Guanine (`G`), and Cytosine (`C`). Because biological sequences accumulate point mutations, insertions, and deletions over time, exact contiguous matching often falls short. 

This project leverages Dynamic Programming to:
* Clean and normalize raw biological sequence files (`FASTA` / `GenBank` formats).
* Compute the exact LCS length and reconstruct the shared sequence without stack overflow risks.
* Quantify genetic similarity and divergence between species.
* Extract multiple valid common subsequences across different regions of the LCS.

---

## Key Features

* **Sequence Parsing & Cleaning (`readSequence`)**
  Reads `homosapiens.txt` and `chimpanzee.txt`, skips FASTA headers (`>`) and empty lines, strips GenBank line numbers, and filters strictly for valid uppercase `A`, `T`, `G`, and `C` bases.
* **Bottom-Up DP Table**
  Constructs a 2D Dynamic Programming table of size $(m + 1) \times (n + 1)$ to compute the optimal LCS length in $O(m \times n)$ time.
* **Iterative LCS Reconstruction (`reconstructLCS`)**
  Backtracks from `dp[m][n]` iteratively—avoiding recursion depth limits on long sequences—and formats the output into clean 60-character lines.
* **Genetic Similarity Analysis**
  Calculates similarity percentages relative to the longer sequence, shorter sequence, and their average, along with the exact count of diverging characters.
* **Common Subsequence Sampling (`printCommonSubsequences`)**
  Extracts five distinct valid subsequences from the LCS:
  1. First 20 characters (head region)
  2. Middle 20 characters (center region)
  3. Last 20 characters (tail region)
  4. Every 3rd character (non-contiguous subsequence)
  5. Quarter-to-half slice ($1/4$ to $1/2$ index)

---

## Complexity & Design Decisions

* **Time Complexity:** $O(m \times n)$ for populating the DP table, plus $O(m + n)$ for iterative backtracking.
* **Space Complexity:** $O(m \times n)$ to retain the full 2D DP table in memory. While space can be reduced to $O(n)$ using two rolling rows, keeping the full table is necessary to backtrack and reconstruct the actual nucleotide string rather than only computing its length.

---

## Tech Stack

* **Language:** Java
* **Core Concepts:** Dynamic Programming, String Manipulation, Regex, File I/O (`BufferedReader`)

---

## How to Run

1. Make sure `SequenceComparison.java`, `homosapiens.txt`, and `chimpanzee.txt` are in the same directory.
2. Compile and run via terminal:
   ```bash
   javac SequenceComparison.java
   java SequenceComparison
