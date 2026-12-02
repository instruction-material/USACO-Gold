# Circular Barn

[February 2016 USACO Gold problem](https://usaco.org/index.php?page=viewproblem2&cpid=621)

Read N from cbarn.in, followed by N counts in clockwise order. There are 3 through 100,000 rooms. Each count is nonnegative and all counts sum to N. Reassign cows clockwise until every room has one cow. A cow that crosses d doors costs d² energy. Write the least total energy as one integer and a newline to cbarn.out.

Trace the cumulative sum of arrivals minus one room served per step. Start immediately after a minimum prefix so the queue can fill every room in one lap. At each room, add the cows from its entrance and settle the cow that joined the queue first. For two waiting cows with one starting earlier, compare the total squared distance when their destinations are swapped. This explains why the earlier cow can take the earlier room. Use 64-bit arithmetic before squaring. The prefix scan and queue pass take O(N) time and O(N) space.

The included counts are 0, 3, 0. Beginning at the second room gives distances 0, 1 and 2, for total energy 5. For a small custom input, list every assignment of distinct destinations and compute the clockwise squared-distance total directly. Try rotated inputs, evenly stocked rooms, and all cows at one entrance.

Complete minimumEnergy in Main.java. Predict the sample before editing the method. An unfinished attempt exits 2 and preserves any existing answer file.

Use JDK 17 or newer. From this folder, run:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare cbarn.out with sample.expected.
