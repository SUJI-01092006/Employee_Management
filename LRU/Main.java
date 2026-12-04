public class Main {

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(3);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);

        System.out.println("Initial Cache:");
        cache.display();

        System.out.println("Get 1: " + cache.get(1));

        cache.put(4, 40);

        System.out.println("After inserting 4:");
        cache.display();
    }
}
