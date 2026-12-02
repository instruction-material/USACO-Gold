# Why Did the Cow Cross the Road II

[February 2017 USACO Gold problem](https://usaco.org/index.php?page=viewproblem2&cpid=718)

Read N from nocross.in, followed by two permutations of breed IDs 1 through N. N is 1 through 1,000. Each crosswalk connects opposite entries whose IDs differ by at most four. An entry can belong to at most one crosswalk. Crosswalks must preserve the order of chosen entries on both sides so they do not intersect. Write the maximum number followed by a newline to nocross.out.

For prefixes of lengths i and j, compare skipping the last left entry, skipping the last right entry, and pairing the two last entries when they are friendly. Pairing contributes one plus the result from the two shorter prefixes. Use a small full table to trace the recurrence. In the rolling row, save the old above value before replacing it so it can become the next diagonal value. The algorithm takes O(N²) time and O(N) auxiliary space.

The sample orders are 1,2,3,4,5,6 and 6,1,2,3,4,5. Pair the five identical IDs 1 through 5. Six pairs would force every entry to match its opposite position, but the first pair differs by five. Check the at-most-four boundary, N=1, and a tiny case where greedy matching loses. For tiny inputs, enumerate two increasing lists of chosen positions and test each resulting set of pairs.

Complete maximumCrosswalks in Main.java. An unfinished attempt exits 2 and preserves any existing answer file.

Use JDK 17 or newer. From this folder, run:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare nocross.out with sample.expected.
