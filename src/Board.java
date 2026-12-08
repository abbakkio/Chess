public class Board {
    Square[][] board = new Square[8][8];
   Figure.Piece[] lastRowFigures = {
           Figure.Piece.R,
           Figure.Piece.N,
           Figure.Piece.B,
           Figure.Piece.Q,
           Figure.Piece.K,
           Figure.Piece.B,
           Figure.Piece.N,
           Figure.Piece.R
   };

    public Board(){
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
        putFigures();
//        putFigures(0, Figure.Piece.R);
//        putFigures(1, Figure.Piece.N);
//        putFigures(2, Figure.Piece.B);
//        putValuable(3, Figure.Piece.Q);
//        putValuable(4, Figure.Piece.K);

    }

    public void printBoard() {
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                if (board[i][j].figure != null) {
                    String output = board[i][j].figure.piece.toString();
                    if (board[i][j].figure.color == Figure.Color.BLACK) {
                        output = output.toLowerCase();
                    }
                    System.out.print(output);
                } else {
                    System.out.print(0);
                }
            }
            System.out.println();
        }
    }

    void putPawns(int row, Figure.Color color) {
        for (int i = 0; i <= 7; i++) {
            board[row][i].figure = new Figure(Figure.Piece.P, color);
        }
    }

    void putFigures() {
        for(int i = 0; i<=7; i++){
            board[0][i].figure = new Figure(lastRowFigures[i], Figure.Color.BLACK);
            board[7][i].figure = new Figure(lastRowFigures[i], Figure.Color.WHITE);
        }
//        int i = 7;
//        board[0][deltaCorner].figure = new Figure(figure, Figure.Color.BLACK);
//        board[0][i - deltaCorner].figure = new Figure(figure, Figure.Color.BLACK);
//        board[7][i - deltaCorner].figure = new Figure(figure, Figure.Color.WHITE);
//        board[7][deltaCorner].figure = new Figure(figure, Figure.Color.WHITE);
    }

    void putValuable(int column, Figure.Piece figure) {
        board[0][column].figure = new Figure(figure, Figure.Color.BLACK);
        board[7][column].figure = new Figure(figure, Figure.Color.WHITE);
    }
}
