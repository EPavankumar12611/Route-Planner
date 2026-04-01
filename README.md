# 🚀 Smart Route Planner (DSA Project)

## 📌 Overview

The **Smart Route Planner** is a Java-based project that computes the shortest path between nodes using **Dijkstra’s Algorithm**.
It simulates real-world route optimization problems like navigation systems (e.g., maps and logistics).

---

## 🧠 Concepts Used

* Graph Data Structure (Adjacency List)
* Dijkstra’s Algorithm
* Priority Queue (Min Heap)
* Greedy Algorithm
* Path Reconstruction using Parent Array

---

## ⚙️ Features

* ✅ Compute shortest distance from source to all nodes
* ✅ Display actual path (not just distance)
* ✅ Efficient implementation using priority queue
* ✅ Handles weighted graphs

---

## 🏗️ Project Structure

```
SmartRoutePlanner/
│── Main.java          // Entry point
│── Graph.java         // Graph representation
│── Dijkstra.java      // Shortest path logic
│── Pair.java          // Helper class
```

---

## ▶️ How to Run

### 1. Compile the code

```
javac *.java
```

### 2. Run the program

```
java Main
```

---

## 🧪 Sample Output

```
Path to 0: 0 | Distance = 0
Path to 1: 0 -> 1 | Distance = 2
Path to 2: 0 -> 1 -> 2 | Distance = 3
Path to 3: 0 -> 1 -> 3 | Distance = 7
Path to 4: 0 -> 1 -> 2 -> 4 | Distance = 6
```

---

## 📈 Time Complexity

* **O((V + E) log V)**
  Where:
* V = Number of vertices
* E = Number of edges

---

## ⚠️ Limitations

* Does not work with negative edge weights
* Static graph (no real-time updates)

---

## 🚀 Future Enhancements

* Add user input (source & destination)
* Build GUI using Java Swing / React
* Integrate real-world maps (Google Maps API)
* Add traffic simulation (dynamic weights)

---

## 🎯 Use Cases

* Navigation systems
* Delivery route optimization
* Network routing

---

## 👨‍💻 Author

**Pavan Kumar**

---

## 📌 Note

This project is implemented for learning and demonstrating core **Data Structures and Algorithms concepts**, especially graph-based shortest path problems.
