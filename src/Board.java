import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Board {
    Square[][] board = new Square[8][8];
    public boolean currentTurn = true;

    public Board() {
        initBoard();
    }

    public void initBoard() {
        generateBoard();
        fulfillBoard();
    }

    private void generateBoard() {
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                board[i][j] = new Square(i, j, null);
            }
        }
    }

    private void fulfillBoard() {
        putPawns(6, Figure.Color.WHITE);
        putPawns(1, Figure.Color.BLACK);
        putFigures(Figure.Color.BLACK);
        putFigures(Figure.Color.WHITE);
    }

    public void printBoard() {
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                if (board[i][j].figure != null) {
                    String output = board[i][j].figure.piece.toString();
                    if (board[i][j].figure.color == Figure.Color.BLACK) {
                        output = output.toLowerCase();
                    }
                    System.out.print(output + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println(" " + (8 - i));
        }
        System.out.println("a b c d e f g h");
    }

    void putPawns(int row, Figure.Color color) {
        for (int i = 0; i <= 7; i++) {
            board[row][i].figure = new Pawn(Figure.Piece.P, color);
        }
    }

    void putFigures(Figure.Color color) {
        int row = 0;
        if (color == Figure.Color.WHITE) {
            row = 7;
        }
        board[row][0].figure = new Rook(Figure.Piece.R, color);
        board[row][1].figure = new Knight(Figure.Piece.N, color);
        board[row][2].figure = new Bishop(Figure.Piece.B, color);
        board[row][3].figure = new Queen(Figure.Piece.Q, color);
        board[row][4].figure = new King(Figure.Piece.K, color);
        board[row][5].figure = new Bishop(Figure.Piece.B, color);
        board[row][6].figure = new Knight(Figure.Piece.N, color);
        board[row][7].figure = new Rook(Figure.Piece.R, color);
    }

    int[] translatePosition(String pos) {
        if (pos == null || pos.length() != 2) {
            throw new IllegalArgumentException("Invalid position: " + pos);
        }

        String[] letters = {"a", "b", "c", "d", "e", "f", "g", "h"};
        int row;
        try {
            row = Integer.parseInt(pos.substring(1, 2));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid position: " + pos, e);
        }
        if (row < 1 || row > 8) {
            throw new IllegalArgumentException("Invalid position: " + pos);
        }

        String column = pos.substring(0, 1);
        int colIndex = -1;
        for (int i = 0; i <= 7; i++) {
            if (letters[i].equals(column)) {
                colIndex = i;
                break;
            }
        }
        if (colIndex == -1) {
            throw new IllegalArgumentException("Invalid position: " + pos);
        }

        return new int[]{8 - row, colIndex};
    }

    public void move(String s) {
        if (s == null || s.length() != 5) {
            throw new IllegalArgumentException("Invalid move: " + s);
        }

        String movingFigure = s.substring(0, 1);
        int[] startPos = translatePosition(s.substring(1, 3));
        int[] endPos = translatePosition(s.substring(3, 5));

        Square startingSquare = board[startPos[0]][startPos[1]];
        Square endSquare = board[endPos[0]][endPos[1]];

        Figure figure = startingSquare.figure;
        if (figure == null) {
            throw new IllegalStateException("No piece at starting square: " + s.substring(1, 3));
        }

        if ((figure.color == Figure.Color.WHITE && currentTurn) || (figure.color == Figure.Color.BLACK && !currentTurn)) {
            if (figure.canMoveTo(startingSquare, endSquare, board)) {
                if (!figure.piece.toString().equalsIgnoreCase(movingFigure)) {
                    throw new IllegalArgumentException(
                            "Expected " + movingFigure + " at " + s.substring(1, 3) + ", found " + figure.piece
                    );
                }
                startingSquare.figure = null;
                board[endPos[0]][endPos[1]].figure = figure;
                currentTurn = !currentTurn;
            }
        }
    }

    public void listAllMoves() {
        List<String> possibleMoves = new ArrayList<>();
        Figure.Color color = currentTurn ? Figure.Color.WHITE : Figure.Color.BLACK;

        String letters = "abcdefgh";

        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                if (board[i][j].figure != null) {
                    String figure = board[i][j].figure.piece.toString();
                    if (board[i][j].figure.color == color) {
                        if (color == Figure.Color.BLACK) {
                            figure = figure.toLowerCase(Locale.ROOT);
                        }
                        for (int x = 0; x <= 7; x++) {
                            for (int y = 0; y <= 7; y++) {
                                if (board[i][j].figure.canMoveTo(board[i][j], board[x][y], board)) {
                                    String move = figure + letters.charAt(j) + (8 - i) + letters.charAt(y) + (8 - x);
                                    possibleMoves.add(move);
                                }
                            }
                        }
                    }
                }

            }
        }
        System.out.print(possibleMoves + " ");
    }

    public void translateToChessNotation(Square start, Square end) {

    }
}
