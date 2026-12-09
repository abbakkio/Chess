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

    public boolean rookCheck(Square start, Square end, Square[][] board) {
        boolean vertical = (start.x == end.x);
        if (vertical || (start.y == end.y)) {
            int a = start.x;
            int b = end.x;
            if (vertical) {
                a = start.y;
                b = end.y;
            }
            if (a < b) {
                int tmp = a;
                a = b;
                b = tmp;
            }
            for (int i = b + 1; i < a; i++) {
                Square sq = vertical ? board[start.x][i] : board[i][start.y];
                if (sq.figure != null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean bishopCheck(Square start, Square end, Square[][] board) {
        int absX = Math.abs(start.x - end.x);
        int absY = Math.abs(start.y - end.y);

        int stepX = Integer.compare(end.x, start.x);
        int stepY = Integer.compare(end.y, start.y);

        if (absX == absY) {
            int x = start.x + stepX;
            int y = start.y + stepY;
            while (x != end.x && y != end.y) {
                if (board[x][y].figure != null) {
                    return false;
                }
                x += stepX;
                y += stepY;
            }
            return true;
        }

        return false;
    }

    public boolean canMoveTo(Square start, Square end, Square[][] board) {
        if (start == end) return false;
        if (end.figure != null && end.figure.color == this.color) return false;
        return isValidMove(start, end, board);
    }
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

class Knight extends Figure {
    public Knight(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        if (start.figure.piece == Piece.N) {
            int absX = Math.abs(start.x - end.x);
            int absY = Math.abs(start.y - end.y);

            if ((absX == 1 && absY == 2) || (absX == 2 && absY == 1)) {
                return true;
            } else return false;
        } else return false;
    }
}

class King extends Figure {
    public King(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        int absX = Math.abs(start.x - end.x);
        int absY = Math.abs(start.y - end.y);
        if (start.figure.piece == Piece.K) {
            return absX <= 1 && absY <= 1;
        } else return false;
    }
}

class Rook extends Figure {
    public Rook(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        if (start.figure.piece == Piece.R && rookCheck(start, end, board)) {
            return true;
        }
        return false;
    }
}

class Bishop extends Figure {
    public Bishop(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        if (start.figure.piece == Piece.R && bishopCheck(start, end, board)) {
            return true;
        }
        return false;
    }
}

class Queen extends Figure {
    public Queen(Piece piece, Color color) {
        super(piece, color);
    }

    @Override
    public boolean isValidMove(Square start, Square end, Square[][] board) {
        if (start.figure.piece == Piece.R && (bishopCheck(start, end, board) || rookCheck(start, end, board))) {
            return true;
        }
        return false;
    }
}