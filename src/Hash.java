import java.io.IOException;

/**
 * Implement a hash table.
 * Data: Strings
 * Hash function: sfold
 * Collision Resolution: Quadratic probing
 *
 * @author Vishana Baskaran and Sital Paudel
 * @version Spring 2026
 */

public class Hash {
    private GraphNode[] table;
    private int capacity;
    private int size;
    private String name;
    private static final GraphNode TOMB = new GraphNode("TOMB", -1, 1);

    /**
     * Create a new Hash object.
     *
     * @param n
     *            String for the table name
     * @param isize
     *            The initial size (and increment size) for the table
     */
    public Hash(String n, int isize) {
        name = n;
        capacity = isize;
        table = new GraphNode[capacity];
        size = 0;
    }


    /**
     * Compute the hash function. Uses the "sfold" method from the OpenDSA
     * module on hash functions
     *
     * @param s
     *            The string that we are hashing
     * @param m
     *            The size of the hash table
     * @return The home slot for that string
     */
    public int h(String s, int m) {
        long sum = 0;
        long mult = 1;
        for (int i = 0; i < s.length(); i++) {
            mult = (i % 4 == 0) ? 1 : mult * 256;
            sum += s.charAt(i) * mult;
        }
        return (int)(Math.abs(sum) % m);
    }


    /**
     * Insert to the hash table
     *
     * @param hand
     *            handle to insert
     * @return Error message if appropriate
     * @throws IOException
     */
    public String insert(String s, GraphNode n) {

        if ((size + 1) > capacity / 2) {
            resize();
        }
        int home = h(s, capacity);
        int slot = home;
        int i = 0;
        int fTomb = -1;
        while (table[slot] != null) {
            if (TOMB == table[slot] && fTomb == -1) {
                fTomb = slot;
            }
            else if (table[slot].getName().equals(s)) {
                return "";
            }
            i++;
            if (i >= capacity) {
                break;
            }
            slot = (home + i * i) % capacity;
        }
        if (fTomb != -1) {
            slot = fTomb;
        }
        table[slot] = n;
        size++;
        return "";
    }


    // ----------------------------------------------------------
    /**
     * Remove from the hash table
     *
     * @param nameString
     *            The string to be removed from the table
     * @return Error message if appropriate
     * @throws IOException
     */

    public String remove(String nameString) throws IOException {
        /*
        int home = h(nameString, capacity);
        int slot = home;
        int i = 0;
        while (table[slot] != null) {
            if (TOMB != table[slot]) {
                if (table[slot].getName().equals(nameString)) {
                    table[slot] = TOMB;
                    size--;
                    return "";
                }
            }
            i++;
            if (i >= capacity) {
                return "";
            }
            slot = (home + i * i) % capacity;
        }*/
        return "";
    }


    /**
     * resize table (x2 capacity) if over 50% full
     */
    public void resize() {
        GraphNode[] old = table;
        capacity = capacity * 2;
        table = new GraphNode[capacity];
        size = 0;
        for (GraphNode n : old) {
            if (n != null && n != TOMB) {
                insert(n.getName(), n);
            }
        }
    }


    /**
     * find the handle associated with a string
     *
     * @param s
     *            the string to find
     * @return Handle that was found
     */
    public GraphNode find(String s) {
        int home = h(s, capacity);
        int slot = home;
        int i = 0;
        while (table[slot] != null) {
            if (TOMB != table[slot]) {
                if (table[slot].getName().equals(s)) {
                    return table[slot];
                }
            }
            i++;
            if (i >= capacity) {
                return null;
            }
            slot = (home + i * i) % capacity;
        }
        return null;
    }


    /**
     * returns the size of table
     *
     * @return size of table
     */
    public int getSize() {
        return size;
    }


    /**
     * returns the capacity of table
     *
     * @return capacity of table
     */
    public int getCapacity() {
        return capacity;
    }


    /**
     * print the hash table
     *
     * @param type
     *            The type of table
     * @return String representation of the table
     */
    public String print(String type) {
        String output = "";
        for (int i = 0; i < capacity; i++) {
            if (TOMB == table[i]) {
                output += i + ": TOMBSTONE\n";
            }
            else if (table[i] != null) {
                output += i + ": |" + table[i].getName() + "|\n";
            }
        }
        output += "total " + type + "s: " + size;
        return output;
    }
}
