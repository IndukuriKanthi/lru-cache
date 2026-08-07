# 🚀 LRU Cache Implementation

A Java implementation of an **LRU (Least Recently Used) Cache** using efficient data structures to provide constant-time cache operations.

The project demonstrates how an LRU cache works by automatically removing the least recently accessed item when the cache reaches its maximum capacity.

---

## 📖 Overview

An **LRU Cache** is a cache replacement policy that discards the least recently used item whenever the cache becomes full.

This implementation supports:

- Fast insertion
- Fast retrieval
- Automatic eviction
- O(1) average time complexity for cache operations

---

## ✨ Features

- ✅ Put (Insert) operation
- ✅ Get (Retrieve) operation
- ✅ Automatic removal of least recently used entries
- ✅ Configurable cache capacity
- ✅ Efficient implementation using Java collections
- ✅ Maven project structure

---

## 🛠️ Tech Stack

- Java
- Maven
- IntelliJ IDEA / VS Code
- Git & GitHub

---

# 📂 Project Structure

```
lru-cache/
│
├── .mvn/
├── src/
│   ├── main/
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

---

# ⚙️ How It Works

The cache maintains recently accessed elements.

- When an item is accessed, it becomes the **most recently used**.
- When inserting into a full cache, the **least recently used** item is removed automatically.
- This ensures efficient memory usage.

Example:

```
Capacity = 3

Put(1)
Put(2)
Put(3)

Cache:
1 2 3

Get(1)

Cache:
2 3 1

Put(4)

Cache:
3 1 4

(2 is removed because it was the least recently used.)
```

---

# 🧠 Algorithm

```
Put(Key, Value)

If key exists
    Update value
    Move node to front

Else

    If cache is full
        Remove least recently used node

    Insert new node at front
```

---

# ⏱️ Time Complexity

| Operation | Complexity |
|-----------|------------|
| Get | O(1) |
| Put | O(1) |
| Remove LRU | O(1) |

---

# 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/IndukuriKanthi/lru-cache.git
```

### Navigate into the project

```bash
cd lru-cache
```

### Build using Maven

```bash
mvn clean install
```

### Run the application

```bash
mvn exec:java
```

> Alternatively, run the `main()` method directly from your IDE.

---

# 📸 Sample Output

```
Cache Capacity : 3

Put(1)
Put(2)
Put(3)

Cache:
1 2 3

Get(1)

Cache:
2 3 1

Put(4)

Cache:
3 1 4

Evicted:
2
```

*(Actual output may vary depending on your implementation.)*

---

# 🎯 Learning Objectives

This project demonstrates:

- Cache replacement algorithms
- Data Structures
- HashMap usage
- Doubly Linked List concepts
- Java Collections Framework
- Time complexity optimization

---

# 🔮 Future Improvements

- Generic key-value support
- Thread-safe implementation
- Unit tests
- Performance benchmarking
- REST API integration
- Cache statistics (Hits & Misses)
- Expiration (TTL) support

---

# 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push the branch
5. Open a Pull Request

---

# 📄 License

This project is licensed under the MIT License.

---

# 👨‍💻 Author

**Indukuri Kanthi**

B.Tech Computer Science and Engineering

---

## ⭐ If you found this project useful, consider giving it a star!
