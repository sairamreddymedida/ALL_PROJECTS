
import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadder {

    static int[] snakeHead  = {99, 70, 52, 25, 64};
    static int[] snakeTail  = { 4, 55, 42,  2, 60};
    static int[] ladderBase = { 6, 11, 60, 46,  8};
    static int[] ladderTop  = {25, 40, 85, 90, 30};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter number of players (2-4): ");
        int n = Integer.parseInt(sc.nextLine());

        String[] players = new String[n];
        int[] positions  = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of player " + (i + 1) + ": ");
            players[i] = sc.nextLine();
            positions[i] = 0;
        }

        System.out.println("\nGame Start! Press ENTER to roll dice.");

        int turn = 0;
        while (true) {
            int i = turn % n;
            System.out.print(players[i] + " (pos: " + positions[i] + ") - Press ENTER: ");
            sc.nextLine();

            int dice = random.nextInt(6) + 1;
            int newPos = positions[i] + dice;

            System.out.println("Rolled: " + dice + " -> " + newPos);

            if (newPos > 100) {
                System.out.println("Need exact roll. Stay at " + positions[i]);
            } else {
                positions[i] = newPos;
                positions[i] = checkSnake(positions[i]);
                positions[i] = checkLadder(positions[i]);
            }

            if (positions[i] == 100) {
                System.out.println(players[i] + " wins!");
                break;
            }

            turn++;
        }

        sc.close();
    }

    static int checkSnake(int pos) {
        for (int i = 0; i < snakeHead.length; i++) {
            if (pos == snakeHead[i]) {
                System.out.println("Snake! " + pos + " -> " + snakeTail[i]);
                return snakeTail[i];
            }
        }
        return pos;
    }

    static int checkLadder(int pos) {
        for (int i = 0; i < ladderBase.length; i++) {
            if (pos == ladderBase[i]) {
                System.out.println("Ladder! " + pos + " -> " + ladderTop[i]);
                return ladderTop[i];
            }
        }
        return pos;
    }
}
