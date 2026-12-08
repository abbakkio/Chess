public class Figure {
    public enum Piece {
        PAWN,
        KNIGHT,
        BISHOP,
        ROOK,
        QUEEN,
        KING
    }

    int x;
    int y;
    boolean color;
    Piece piece = null;

    public Figure(Piece piece, boolean color){
        this.piece = piece;
        this.color = color;

    }
}
