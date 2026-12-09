import java.util.Scanner;

public class Chess {
    public static void main(String[] args) {
        Board board = new Board();

        while (true) {
            board.printBoard();
            board.listAllMoves();
            Scanner scanner = new Scanner(System.in);
            String move = scanner.nextLine();
            board.move(move);

        }

    }
}
