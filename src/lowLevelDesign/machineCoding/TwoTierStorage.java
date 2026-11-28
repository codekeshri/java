import java.util.*;

public class Main {
    static class Entry {
        String key;
        String data;
        long ttl;
        long expiry;
        long version;

        Entry(String key, String data, long ttl){
            this.key = key;
            this.data = data;
            this.ttl = ttl;
            refresh();
        }

        void refresh(){
            expiry = System.currentTimeMillis() + ttl;
            version++;
        }
    }

    static class Expiry {
        String key;
        long expiry;
        long verison;

        Expiry(Entry e){
            key = e.key;
            expiry = e.expiry;
            verison = e.version;
        }
    }

    static class TwoTierStore {
        int capacity;
        Map<String, Entry> b1 = new HashMap<>();
        Map<String, Entry> b2 = new HashMap<>();
        PriorityQueue<Expiry> pq = new PriorityQueue<>(Comparator.comparingLong(e->e.expiry));
        
        TwoTierStore(int capacity){
            this.capacity = capacity;
        }

        void schedule(Entry e){
            pq.offer(new Expiry(e));
        }

        // ignore outdated heap records after ttl refresh
        
    }
}