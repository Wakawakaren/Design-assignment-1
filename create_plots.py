import pandas as pd
import matplotlib.pyplot as plt

try:
    data = pd.read_csv('metrics.csv')
except FileNotFoundError:
    print("Ошибка: файл metrics.csv не найден. Убедитесь, что вы запустили Java-программу.")
    exit()

mergesort_data = data[data['Algorithm'] == 'MergeSort']
quicksort_data = data[data['Algorithm'] == 'QuickSort']
select_data = data[data['Algorithm'] == 'DeterministicSelect']
closest_data = data[data['Algorithm'] == 'ClosestPair']

plt.figure(figsize=(10, 6))
plt.plot(mergesort_data['InputSize'], mergesort_data['Time_ms'], label='MergeSort')
plt.plot(quicksort_data['InputSize'], quicksort_data['Time_ms'], label='QuickSort')
plt.title('Time vs. Input Size (Sorting Algorithms)')
plt.xlabel('Input Size (n)')
plt.ylabel('Time (ms)')
plt.legend()
plt.grid(True)
plt.savefig('time_vs_n.png')
print("График 'time_vs_n.png' успешно создан.")

plt.figure(figsize=(10, 6))
plt.plot(mergesort_data['InputSize'], mergesort_data['MaxDepth'], label='MergeSort')
plt.plot(quicksort_data['InputSize'], quicksort_data['MaxDepth'], label='QuickSort')
plt.plot(select_data['InputSize'], select_data['MaxDepth'], label='DeterministicSelect')
plt.plot(closest_data['InputSize'], closest_data['MaxDepth'], label='ClosestPair')
plt.title('Depth vs Input Size (n) for Different Algorithms')
plt.xlabel('Input Size (n)')
plt.ylabel('Depth')
plt.legend()
plt.grid(True)
plt.savefig('depth_vs_n.png')
print("График 'depth_vs_n.png' успешно создан.")