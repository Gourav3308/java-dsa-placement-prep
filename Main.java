public class Main {
    public static void main(String[] args) {

        int x = 5;

        for (int i = 0; i < 5; i++, x--) {
            x = x + i;
            System.out.print(x + " ");
        }
    }
}