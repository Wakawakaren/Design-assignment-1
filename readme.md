## 1. Architecture Notes


### Recursion Depth Control

- **QuickSort**: To guarantee an $O(\log n)$ stack depth, the implementation recurses only on the smaller of the two partitions, while the larger partition is handled iteratively.

- **MergeSort & ClosestPair**: Depth is naturally bounded by $O(\log n)$ as the input is halved at each step.


### Memory Allocation Control

- **MergeSort**: A single auxiliary buffer of size $O(n)$ is allocated once and reused across all recursive calls to avoid the $O(n \log n)$ memory allocation overhead of naive implementations.


## 2. Recurrence Analysis


### MergeSort (Master Theorem, Case 2)

- **Recurrence**: $T(n) = 2T(n/2) + O(n)$.

- **Analysis**: With $a=2, b=2, d=1$, we have $\log_b(a) = 1$, which equals $d$. This fits Case 2 of the Master Theorem.

- **Result**: $T(n) = O(n \log n)$.


### QuickSort (Average Case)

- **Recurrence**: $T(n) \approx 2T(n/2) + O(n)$.

- **Analysis**: On average, a random pivot splits the array into roughly equal halves. The analysis is identical to MergeSort. The worst-case ($O(n^2)$) is highly unlikely due to randomized pivots.

- **Result**: $T(n) = O(n \log n)$.


### Deterministic Select (Akra-Bazzi Intuition)

- **Recurrence**: $T(n) \le T(n/5) + T(7n/10) + O(n)$.

- **Analysis**: The algorithm recurses on a list of medians (size $n/5$) and then on one of the partitions (at most $7n/10$). Since the work of the recursive calls ($1/5 + 7/10 = 9/10$) is less than the linear work at each step, the total complexity is dominated by the linear term.

- **Result**: $T(n) = O(n)$.


### Closest Pair of Points

- **Recurrence**: $T(n) = 2T(n/2) + O(n \log n)$.

- **Analysis**: Each step involves two recursive calls on halves of the input. The "combine" step, which checks the strip, takes $O(n \log n)$ due to sorting the strip by the y-coordinate. If a pre-sorted y-coordinate list is maintained, this can be reduced to $O(n)$, yielding an overall $O(n \log n)$ runtime.

- **Result**: $T(n) = O(n \log n)$.


## 3. Plots and Discussion


### Time vs. Input Size
![Time vs Input Size for Sorting Algorithms](time_vs_n.png)

### Recursion Depth vs. Input Size (QuickSort)
![Recursion Depth vs Input Size for QuickSort](depth_vs_n.png)





### Discussion

- **Theory vs. Practice**: The collected metrics align with theoretical complexities. The $O(n \log n)$ algorithms show a clear curve, distinct from linear-time expectations.

- **Constant Factors**: QuickSort often outperforms MergeSort in practice due to better cache locality and fewer data movements, despite having the same asymptotic complexity. The cutoff to insertion sort in MergeSort provides a measurable performance gain by avoiding the overhead of recursion for small problem sizes.


## 4. Summar
The implementations successfully meet the assignment's criteria. Performance measurements validate the theoretical analysis, confirming the efficiency of the divide-and-conquer paradigm. Architectural choices, such as controlling stack depth and minimizing memory allocations, proved crucial for creating robust and efficient solutions.

