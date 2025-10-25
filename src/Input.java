import java.util.ArrayList;
import java.util.Scanner;
public class Input {

    public int[][] collect() {
        Scanner sc = new Scanner(System.in);
        ArrayList<int[]> list = new ArrayList<>();

        int[] node;

        do {
            node = collect_node(sc);
            list.add(node);

        } while (node.length != 0);
        //an empty node indicates end of graph

        //iterate over graph and see if any invalid elements exist
        int[][] graph = list.toArray(new int[list.size()][]);
        if (!is_graph_valid(graph)) {
            System.out.println("Invalid graph. Please try again.");
            return collect();
        }

        return graph;
    }

    private int[] collect_node(Scanner sc) {
        //temporary collection for input
        ArrayList<Integer> node = new ArrayList<>();

        //collect next endpoint
        int entry = query_and_collect(sc);
        //-1 indicates input should end
        while (entry != -1) {
            //avoid duplicate endpoints
            if (!node.contains(entry))
                node.add(entry);

            //collect next endpoint
            entry = query_and_collect(sc);
        }

        //unwrap array for output and sort
        int[] node_array = node.stream().mapToInt(i -> i).toArray();
        sort_row(node_array);

        return node_array;
    }
    private int query_and_collect(Scanner sc) {

        //prompt for user input
        String input;
        System.out.print("Enter a number corresponding to a graph endpoint. Enter -1 to finish: ");
        try {
            //collect and parse input
            input = sc.nextLine();
            return Integer.parseInt(input);

        }
        catch (NumberFormatException e) {
            //input invalid. retry collecting input.
            System.out.println("Invalid input. Please try again.");
            return query_and_collect(sc);
        }
    }

    private boolean is_graph_valid(int[][] graph) {
        //iterate over each component's endpoints and scan for invalid values
        for (int[] node : graph) {
            if (!is_valid(node, graph.length))
                return false;
        }
        return true;
    }
    private boolean is_valid(int[] node, int graph_len) {
        //check for invalid graph entries
        for (int entry : node) {
            if (entry < 0 || entry >= graph_len)
                return false;
        }

        return true;
    }

    private void sort_row(int[] row) {
        //bubble sort
        for (int i = 0; i < row.length - 1; i++) {
            for (int j = i + 1; j < row.length; j++) {
                if (row[i] > row[j]) {
                    int temp = row[i];
                    row[i] = row[j];
                    row[j] = temp;
                }
            }
        }
    }
}
