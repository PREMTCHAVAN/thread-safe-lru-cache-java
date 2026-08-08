# Thread-Safe LRU Cache in Java

A generic, thread-safe in-memory LRU (Least Recently Used) cache implemented from scratch in Java.

The project combines a `ConcurrentHashMap` with a custom doubly linked list to provide efficient cache operations while using `ReentrantLock` to protect shared state during concurrent access.

---

## Features

- Generic `LRUCache<K, V>` implementation
- O(1) average `get()` operation
- O(1) average `put()` operation
- O(1) `remove()` operation
- LRU-based eviction
- Fixed cache capacity
- Thread-safe concurrent access
- Custom doubly linked list
- `ConcurrentHashMap` for key-to-node lookup
- `ReentrantLock` for protecting cache state
- Multi-threaded stress testing

---

## Architecture

The cache uses two core data structures:

```text
                    LRUCache<K,V>
                         |
             +-----------+-----------+
             |                       |
             v                       v
      ConcurrentHashMap       DoublyLinkedList
             |                       |
       Key -> Node              LRU       MRU
             |                    |         |
             +----------------> Node <-> Node
