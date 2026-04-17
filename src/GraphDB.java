import java.io.IOException;

/**
 * The database implementation for this project.
 * We have two hash tables and graph.
 *
 * @author CS3114/5040 Staff
 * @version Spring 2026
 */
public class GraphDB implements GPInterface {

    private Hash artistTable;
    private Hash songTable;
    private boolean init;

    // ----------------------------------------------------------
    /**
     * Create a new GraphDB object.
     * But don't set anything -- that gets done by "create"
     */
    public GraphDB() {
    }


    /**
     * Create a brave new World.
     *
     * @param inHash
     *            Initial size for hash tables
     * @return Error messages if appropriate
     */
    public String create(int inHash) {
        if (inHash <= 0) {
            return "Initial hash table size must be positive";
        }

        if (init) {
            return "Database already exists";
        }
        artistTable = new Hash("artist", inHash);
        songTable = new Hash("song", inHash);
        init = true;
        return null;
    }


    /**
     * Re-initialize the database
     * 
     * @return true on successful clear of database
     */
    public boolean clear() {
        if (!init) {
            return false;
        }
        artistTable = null;
        songTable = null;
        init = false;
        return true;
    }


    // ----------------------------------------------------------
    /**
     * Insert to the hash table
     *
     * @param artistString
     *            Artist string to insert
     * @param songString
     *            Song string to insert
     * @return Status message as appropriate
     * @throws IOException
     */
    public String insert(String artistString, String songString)
        throws IOException {
        if (!init) {
            return "Database not initialized";
        }
        if ((artistString == null || artistString.isEmpty())
            || (songString == null || songString.isEmpty())) {
            return "Input strings cannot be null or empty";
        }
        int oldSongCapacity = songTable.getCapacity();
        int oldArtistCapacity = artistTable.getCapacity();
        GraphNode artist = artistTable.find(artistString);
        GraphNode song = songTable.find(songString);
        String output = "";

        // check duplicate
        if (artist != null && song != null) {
            int[] adj = artist.getAdjList();
            int size = artist.getAdjSize();
            for (int i = 0; i < size; i++) {
                if (adj[i] == song.getIndex()) {
                    return "|" + artistString + "<SEP>" + songString
                        + "| duplicates a record already in the database";
                }
            }
        }
        if (artist == null) {
            artist = new GraphNode(artistString, artistTable.getSize(),
                artistTable.getCapacity());

            artistTable.insert(artistString, artist);
            if (artistTable.getCapacity() > oldArtistCapacity) {
                output += "song hash table size doubled\r\n";
            }
            output += "|" + artistString
                + "| is added to the Artist database\n";
        }
        if (song == null) {
            song = new GraphNode(songString, songTable.getSize(), songTable
                .getCapacity());

            songTable.insert(songString, song);
            if (songTable.getCapacity() > oldSongCapacity) {
                output += "song hash table size doubled\r\n";
            }
            output += "|" + songString + "| is added to the Song database\n";
        }
        artist.addEdge(song.getIndex());
        song.addEdge(artist.getIndex());
        return output;
    }


    // ----------------------------------------------------------
    /**
     * Remove from the hash table
     *
     * @param type
     *            The table to be removed from
     * @param nameString
     *            The string to be removed from the table
     * @return Status message as appropriate
     * @throws IOException
     */
    public String remove(String type, String nameString) throws IOException {
        if (!init) {
            return "Database not initialized";
        }
        if (type == null || nameString == null || type.isEmpty() || nameString
            .isEmpty()) {
            return "Input strings cannot be null or empty";
        }
        GraphNode removed = null;
        if (type.equals("artist")) {
            removed = artistTable.find(nameString);
            if (removed == null) {
                return "|" + nameString
                    + "| does not exist in the Artist database";
            }
            //artistTable.remove(nameString);
            return "";
        }
        else if (type.equals("song")) {
            removed = songTable.find(nameString);
            if (removed == null) {
                return "|" + nameString
                    + "| does not exist in the song database";
            }
            //songTable.remove(nameString);
            return "";
        }
        else {
            return "Bad type value |" + type + "| on remove";
        }
    }


    // ----------------------------------------------------------
    /**
     * Print out the hash table contents
     *
     * @param type
     *            Controls what object is being printed
     * @return Status message as appropriate
     * @throws IOException
     */
    public String print(String type) throws IOException {
        if (!init) {
            return "Database not initialized";
        }
        if (type == null || type.isEmpty()) {
            return "Input strings cannot be null or empty";
        }
        if (!type.equals("artist") && !type.equals("song")) {
            return "Bad print parameter";
        }
        if (type.equals("artist")) {
            return artistTable.print("artist");
        }
        else {
            return songTable.print("song");
        }
    }


    // ----------------------------------------------------------
    /**
     * Print out the graph information
     *
     * @return The string that was printed
     */
    public String printgraph() {
        if (!init) {
            return "Database not initialized";
        }
        return "There are 0 connected components\r\n"
            + "The largest connected component has 0 elements\r\n"
            + "The diameter of the largest component is 0\r\n";
    }
}
