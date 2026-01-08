package com.example.lrucache;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cache")
@CrossOrigin(origins = "*")
public class LRUCacheController {

    private LRUCache cache = null;

    // 1️. Initialize cache with dynamic capacity
    @GetMapping("/init")
    public String init(@RequestParam int capacity) {
        cache = new LRUCache(capacity);
        return "Cache initialized with capacity " + capacity;
    }

    // 2️. PUT operation
    @GetMapping("/put")
    public String put(@RequestParam int key, @RequestParam int value) {
        if (cache == null) return "Initialize cache first";
        cache.put(key, value);
        return "Inserted (" + key + ", " + value + ")";
    }

    // 3️. GET operation
    @GetMapping("/get")
    public int get(@RequestParam int key) {
        if (cache == null) return -1;
        return cache.get(key);
    }

    // 4️. VISUALIZATION ENDPOINT
    @GetMapping("/state")
    public List<String> state() {
        if (cache == null) return List.of();
        return cache.getCacheState();
    }
}
