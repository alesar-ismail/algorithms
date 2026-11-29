# Algorithms
Java implementations of common algorithms and data structures.

## Insertion Sort

Insertion sort builds a sorted array one element at a time. It is efficient for small or nearly sorted arrays.

- **Time complexity:** O(n²) average and worst case, O(n) best case
- **Space complexity:** O(1)
- **Stable:** Yes


## Merge Sort

Merge sort recursively divides an array into smaller halves, sorts them, and merges the sorted halves. It provides consistent performance for large datasets.

- **Time complexity:** O(n log n) best, average, and worst case
- **Space complexity:** O(n)
- **Stable:** Yes

 
## Usage

```java
int[] numbers = {5, 2, 4, 6, 1, 3};
InsertionSort.sort(numbers);
```

## Running the Project

```bash
javac *.java
java Main
```
````

