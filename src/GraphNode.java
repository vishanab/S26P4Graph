
public class GraphNode {

    private String name;
    private int index;

    private int[] adjList;
    private int adjSize;

    public GraphNode(String name, int index, int capacity) {
        this.name = name;
        this.index = index;

        this.adjList = new int[capacity];
        this.adjSize = 0;
    }


    public String getName() {
        return name;
    }


    public int getIndex() {
        return index;
    }


    public int[] getAdjList() {
        return adjList;
    }


    public int getAdjSize() {
        return adjSize;
    }


    public void addEdge(int neighbor) {
        adjList[adjSize++] = neighbor;
    }

}
