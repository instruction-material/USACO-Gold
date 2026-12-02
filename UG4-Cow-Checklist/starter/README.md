# Cow Checklist

[December 2016 USACO Gold problem](https://usaco.org/index.php?page=viewproblem2&cpid=670)

Read `checklist.in`. The first line gives H and G. The next H points are Holsteins, followed by G Guernseys. Each coordinate is in 0 through 1000. This practice uses H from 2 through 1000 and G from 1 through 1000, so the first and last Holsteins are distinct visits. Coordinates may coincide.

Visit each cow once, preserving each breed's listed order. Start at the first Holstein and finish at the last. Each move costs the squared coordinate distance. Write the least total energy followed by a newline to `checklist.out`.

Complete `minimumEnergy` in `Main.java`. Track two costs for each pair of visited prefix lengths, one for each possible last breed. Start with just the first Holstein visited. For each endpoint, compare the feasible predecessor breeds after removing the last visit. Use the Holstein endpoint after both prefixes are exhausted. The table takes O(H × G) time and space.

For the included case, both valid routes cost 10. Trace one route and compare it with the alternative. For a larger tiny case, enumerate every order-preserving interleaving and retain the minimum legal cost. Check duplicate coordinates and a route that alternates breeds.

Compile with `javac --release 17 Main.java`, then run `java Main` from the folder containing `checklist.in`. After a successful run, compare `checklist.out` with `sample.expected`. The unfinished learner exits 2 before touching the answer file.
