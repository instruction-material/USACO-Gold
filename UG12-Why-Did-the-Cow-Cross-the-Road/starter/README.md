# Why Did the Cow Cross the Road

[February 2017 USACO Gold problem](https://usaco.org/index.php?page=viewproblem2&cpid=717)

Read N and T from visitfj.in, followed by an N × N matrix of meal costs. N is 3 through 100, T is 0 through 1,000,000 and each meal costs 1 through 100,000. Start in the northwest corner and reach the southeast corner. Move one field at a time in four cardinal directions, paying T per move. On the third, sixth and each later multiple-of-three move, pay the meal cost at the destination field. The starting position provides no free meal. The final field may incur a meal. Write the minimum total followed by a newline to visitfj.out.

Use one shortest-path state per row, column and move count modulo three. Relax each legal adjacent move, advancing the phase and charging the new field only when the phase becomes zero. All transition costs are nonnegative. Use a priority queue, skip stale entries and accept the first settled state at the goal. There are three states per cell and at most four edges per state. The algorithm takes O(N² log N) time and O(N²) space.

The sample is a 3 × 3 grid with T=2 and unit meal costs. Every shortest-length route takes four moves and pays one meal, for a minimum of 9. Trace the phase and cost at each step. Check a zero crossing cost and a 4 × 4 case where the destination on move six incurs a meal. On a tiny grid, compare with repeated full edge-relaxation passes.

Complete minimumTime in Main.java. An unfinished attempt exits 2 and preserves any existing answer file.

Use JDK 17 or newer. From this folder, run:

    javac --release 17 -encoding UTF-8 -Xlint:all -Werror Main.java
    java Main

After a successful exit, compare visitfj.out with sample.expected.
