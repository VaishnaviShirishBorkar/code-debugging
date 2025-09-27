/*
 Question 8: Implement LRU Cache - Deep Sea Memory Storage

 Theme: Underwater / Deep Sea Lab

 Aliens/Researchers store data in a deep sea lab. Implement an LRU (Least Recently Used) cache
 to access frequently used items quickly. When the cache reaches its capacity, remove the least
 recently used item before adding a new one.

 Input Example:
 LRUCache capacity = 2
 Operations: put(1,1), put(2,2), get(1), put(3,3), get(2)

 Output:
 get(1) -> 1
 get(2) -> -1 (not found, evicted)
*/

import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache {
    private int capacity;
    private LinkedHashMap<Integer, Integer> cache;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        // accessOrder = true maintains LRU order
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            cache.put(key, value); // update value
        } else {
            if (cache.size() >= capacity) {
                // remove least recently used
                int lruKey = cache.keySet().iterator().next();
                cache.remove(lruKey);
            }
            cache.put(key, value);
        }
    }

    // For testing
    public static void main(String[] args) {
        LRUCache lru = new LRUCache(2);
        lru.put(1, 1);
        lru.put(2, 2);
        System.out.println("get(1) -> " + lru.get(1)); // 1
        lru.put(3, 3);                                 // evicts key 2
        System.out.println("get(2) -> " + lru.get(2)); // -1
    }
}
