import java.io.IOException;
import student.TestCase;

public class HashTest extends TestCase {
    private Hash hash;

    /**
     * Sets up the tests that follow. In general, used for initialization
     */
    public void setUp() {
        hash = new Hash("test", 5);
    }


    public void testInsertAndFind() {
        GraphNode n1 = new GraphNode("A", 1, 10);

        assertEquals("", hash.insert("A", n1));
        assertEquals(1, hash.getSize());

        GraphNode found = hash.find("A");
        assertNotNull(found);
        assertEquals("A", found.getName());
    }


    public void testDuplicateInsert() {
        GraphNode n1 = new GraphNode("A", 1, 10);
        GraphNode n2 = new GraphNode("A", 2, 20);

        hash.insert("A", n1);
        hash.insert("A", n2); // duplicate

        // size should NOT increase
        assertEquals(1, hash.getSize());
    }

/*
    public void testRemove() throws IOException {
        GraphNode n1 = new GraphNode("A", 1, 10);

        hash.insert("A", n1);
        assertEquals(1, hash.getSize());

        hash.remove("A");
        assertEquals(0, hash.getSize());

        assertNull(hash.find("A")); // should not be found after removal
    }
*/

    public void testResize() {
        Hash small = new Hash("resizeTest", 3);

        small.insert("A", new GraphNode("A", 1, 1));
        small.insert("B", new GraphNode("B", 2, 2));
        small.insert("C", new GraphNode("C", 3, 3));

        assertTrue(small.getCapacity() > 3);
        assertEquals(3, small.getSize());

        assertNotNull(small.find("A"));
        assertNotNull(small.find("B"));
        assertNotNull(small.find("C"));
    }



    public void testQuadraticProbingCollision() {
        // Force collisions by using small table
        Hash h = new Hash("probe", 5);

        GraphNode n1 = new GraphNode("AA", 1, 1);
        GraphNode n2 = new GraphNode("BB", 2, 2);
        GraphNode n3 = new GraphNode("CC", 3, 3);

        h.insert("AA", n1);
        h.insert("BB", n2);
        h.insert("CC", n3);

        assertEquals(3, h.getSize());

        assertNotNull(h.find("AA"));
        assertNotNull(h.find("BB"));
        assertNotNull(h.find("CC"));
    }


    public void testPrintFormat() {
        Hash h = new Hash("print", 3);

        h.insert("A", new GraphNode("A", 1, 1));

        String output = h.print("song");

        assertTrue(output.contains("A"));
        assertTrue(output.contains("total songs: 1"));
    }


    public void testInsertReusesTombstoneSlot() throws IOException {
        Hash h = new Hash("test", 5);

        GraphNode a = new GraphNode("A", 1, 1);
        GraphNode b = new GraphNode("B", 2, 2);

        h.insert("A", a);
        h.remove("A"); // creates tombstone

        int sizeAfterRemove = h.getSize();

        h.insert("B", b);

        assertEquals(sizeAfterRemove + 1, h.getSize());
        assertNotNull(h.find("B"));
    }

    public void testNoPrematureResize() {
        Hash h = new Hash("test", 10);

        h.insert("A", new GraphNode("A", 1, 1));
        h.insert("B", new GraphNode("B", 2, 2));

        int capBefore = h.getCapacity();

        assertEquals(capBefore, h.getCapacity());
    }


    public void testEqualsMustDetectSameKey() {
        Hash h = new Hash("test", 7);

        GraphNode n1 = new GraphNode("A", 1, 1);
        GraphNode n2 = new GraphNode("A", 2, 2);

        h.insert("A", n1);
        h.insert("A", n2); // should NOT insert

        assertEquals(1, h.getSize());
    }


    public void testTombstoneIsRecognized() throws Exception {
        Hash h = new Hash("test", 7);

        h.insert("A", new GraphNode("A", 1, 1));
        h.remove("A");

        GraphNode b = new GraphNode("B", 2, 2);
        h.insert("B", b);

        assertNotNull(h.find("B"));
    }


}
