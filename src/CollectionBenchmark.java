import java.util.*;
import java.util.stream.Collectors;

public class CollectionBenchmark {
    public static void main(String[] args) {
        int n = 1000000;
        System.out.println("n = " + n);
        int iterations = 10;
        System.out.println("iterations = " + iterations);
        Random rand = new Random();
        List<Integer> data = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            data.add(rand.nextInt(1000000));
        }
        int searchValue = data.get(rand.nextInt(n));
        int removeValue = data.get(rand.nextInt(n));

        // 1. ArrayList
        System.out.println("=== ArrayList ===");
        long totalAdd = 0, totalSearch = 0, totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            List<Integer> arrayList = new ArrayList<>(data);
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            arrayList.contains(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            arrayList.remove(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");

        // 2. LinkedList
        System.out.println("\n=== LinkedList ===");
        totalAdd = 0; totalSearch = 0; totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            List<Integer> linkedList = new LinkedList<>(data);
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            linkedList.contains(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            linkedList.remove(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");

        // 3. HashSet
        System.out.println("\n=== HashSet ===");
        totalAdd = 0; totalSearch = 0; totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            Set<Integer> hashSet = new HashSet<>(data);
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            hashSet.contains(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            hashSet.remove(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");

        // 4. TreeSet
        System.out.println("\n=== TreeSet ===");
        totalAdd = 0; totalSearch = 0; totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            Set<Integer> treeSet = new TreeSet<>(data);
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            treeSet.contains(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            treeSet.remove(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");

        // 5. HashMap
        System.out.println("\n=== HashMap ===");
        totalAdd = 0; totalSearch = 0; totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            Map<Integer, Integer> hashMap = new HashMap<>();
            for (int j : data) {
                hashMap.put(j, j);
            }
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            hashMap.containsKey(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            hashMap.remove(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");

        // 6. Stack
        System.out.println("\n=== Stack ===");
        totalAdd = 0; totalSearch = 0; totalRemove = 0;
        for (int i = 0; i < iterations; i++) {
            long startAdd = System.nanoTime();
            Stack<Integer> stack = new Stack<>();
            for (int j : data) {
                stack.push(j);
            }
            totalAdd += System.nanoTime() - startAdd;

            long startSearch = System.nanoTime();
            stack.contains(searchValue);
            totalSearch += System.nanoTime() - startSearch;

            long startRemove = System.nanoTime();
            stack.removeElement(removeValue);
            totalRemove += System.nanoTime() - startRemove;
        }
        System.out.println("Среднее время добавления: " + (totalAdd / iterations) / 1e6 + " мс");
        System.out.println("Среднее время поиска: " + (totalSearch / iterations) / 1e6 + " мс");
        System.out.println("Среднее время удаления: " + (totalRemove / iterations) / 1e6 + " мс");
    }
}