public class Program {

    public static void main(String[] args) {
        Input input = new Input();

        int[][] graph = input.collect();

        System.out.println("Graph: ");

        for (int[] row : graph) {
            System.out.print("[ ");
            for (int entry : row) {
                System.out.print(entry + " ");
            }
            System.out.println("]");
        }
    }
}
