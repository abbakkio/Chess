public abstract class Figure {
    public enum Color {
        WHITE,
        BLACK
    }

    public enum Piece {
        P,
        N,
        B,
        R,
        Q,
        K
    }

    Color color;
    Piece piece;

    public Figure(Piece piece, Color color) {
        this.piece = piece;
        this.color = color;
    }

    public abstract boolean isValidMove(Square start, Square end, Square[][] board);
}


class Pawn extends Figure {
    public Pawn(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        Color white = Color.WHITE;
        Color black = Color.BLACK;
        boolean sameColumn = end.y == start.y;
        if (start.figure.piece == Figure.Piece.P) {
            if (((start.figure.color == white && end.x == start.x - 2 && board[start.x - 1][start.y].figure == null && start.x == 6)
                    || (start.figure.color == black && end.x == start.x + 2 && board[start.x + 1][start.y].figure == null && start.x == 1)) && sameColumn && end.figure == null) {
                return true;
            } else if (((start.figure.color == white && end.x == start.x - 1) ||
                    (start.figure.color == black && end.x == start.x + 1)) && sameColumn && end.figure == null) {
                return true;
            } else if (end.figure != null) {
                if (((start.figure.color == white && end.x == start.x - 1 && end.figure.color == black)
                        || (start.figure.color == black && end.x == start.x + 1 && end.figure.color == white))
                        && (end.y == start.y + 1 || end.y == start.y - 1)) {
                    return true;
                } else return false;
            } else return false;
        } else return false;
    }

}