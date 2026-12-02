# Bovine Genomics

[2017 US Open Gold problem](https://usaco.org/index.php?page=viewproblem2&cpid=741)

Read N and M from cownomics.in, then N spotted rows and N plain rows. N is 1 through 500. Each row has M letters from A, C, G and T, with M from 3 through 500. Full rows may repeat within one group. No full row appears in both groups.

Choose one contiguous window of columns shared by every row. Its spotted substrings and plain substrings must be disjoint. Write the smallest feasible window length as one integer and a newline to cownomics.out.

For one starting column, a cross-group pair remains indistinguishable as long as their runs match. For each pair, scan from right to left. A match adds one to the run at the next column and a mismatch resets the run to zero. Keep the longest run across all cross-group pairs at each start. The required length for that start is one more than the longest run. Discard it if it extends past the last column. Minimize over all starts, including the last column. This exact approach takes O(N²M) time and O(M) auxiliary space.

The included rows are AAAT and CCCT in one group, AAAG and CCCG in the other. All earlier windows contain a cross-group match, while the last column distinguishes both groups, so the answer is 1. For a small custom input, enumerate lengths and all feasible starts and compare the actual substrings. Include a case that requires the entire row and duplicate rows within one group.

Complete shortestWindow in Main.java. Predict the sample before editing the method. An unfinished attempt exits 2 and preserves any existing answer file.

Use JDK 17 or newer. From this folder, run:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare cownomics.out with sample.expected.
