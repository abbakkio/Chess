public class Figure {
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
}
