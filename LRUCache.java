import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1, "Data1");
        cache.put(2, "Data2");
        cache.put(3, "Data3");
        cache.get(1); // Accessing 1 makes it recently used
        cache.put(4, "Data4"); // Evicts 2
        System.out.println(cache);
    }
}