public class Main {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            if (i == 16) {
                break; // Skip the iteration when i is 10
            }
            System.out.println("Iteration: " + i);
        }
        
    }
}