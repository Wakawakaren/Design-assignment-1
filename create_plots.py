import pandas as pd
import matplotlib.pyplot as plt

data = pd.read_csv('metrics.csv')

mergesort_data = data[data['Algorithm'] == 'MergeSort']
quicksort_data = data[data['Algorithm'] == 'QuickSort']

plt.figure(figsize=(10, 6))
plt.plot(mergesort_data['InputSize'], mergesort_data['Time_ms'], label='MergeSort')
plt.plot(quicksort_data['InputSize'], quicksort_data['Time_ms'], label='QuickSort')
plt.title('Time vs. Input Size')
plt.xlabel('Input Size (n)')
plt.ylabel('Time (ms)')
plt.legend()
plt.grid(True)
plt.savefig('time_vs_n.png')

plt.figure(figsize=(10, 6))
plt.plot(quicksort_data['InputSize'], quicksort_data['MaxDepth'], label='QuickSort Depth', color='green')
plt.title('Recursion Depth vs. Input Size (QuickSort)')
plt.xlabel('Input Size (n)')
plt.ylabel('Max Recursion Depth')
plt.legend()
plt.grid(True)
plt.savefig('depth_vs_n.png')