import java.util.Random;

public class Main {

    public static void main(String[] args) {


        System.out.println("===== Part 1: MyHashTable =====\n");

        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();
        Random rnd = new Random(42);

        String[] firstNames = {"Alice","Bob","Carol","Dave","Eve",
                "Frank","Grace","Hank","Iris","Jack"};

        for (int i = 0; i < 10_000; i++) {
            int id = rnd.nextInt(100_000);
            String name = firstNames[rnd.nextInt(firstNames.length)] + i;
            MyTestingClass key   = new MyTestingClass(id, name);
            Student        value = new Student("Student_" + i, 18 + rnd.nextInt(10));
            table.put(key, value);
        }

        System.out.println("Total elements inserted: " + table.getSize());
        System.out.println("Elements per bucket:");
        table.printBucketSizes();


        System.out.println("\n===== Part 2: BST =====\n");

        BST<Integer, String> tree = new BST<>();
        tree.put(5,  "five");
        tree.put(3,  "three");
        tree.put(7,  "seven");
        tree.put(1,  "one");
        tree.put(4,  "four");
        tree.put(6,  "six");
        tree.put(9,  "nine");

        System.out.println("Size: " + tree.size());
        System.out.println("get(4): " + tree.get(4));

        System.out.println("\nIn-order traversal:");
        for (var elem : tree.iterator()) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        tree.delete(3);
        System.out.println("\nAfter deleting key 3, size: " + tree.size());
        System.out.println("In-order traversal:");
        for (var elem : tree.iterator()) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}