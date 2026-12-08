import java.util.Locale;

public class Board {
    Square[][] board = new Square[8][8];

    public void generateBoard(){
        for (int i = 0; i<=7; i++){
            for(int j = 0; j<=7;j++){
                board[i][j] = new Square(i, j, null);
            }
        }
    }

    public void fulfillBoard(){
        putPawns(6, true);
        putPawns(1, false);
        putFigures(0, Figure.Piece.ROOK);
        putFigures(1, Figure.Piece.BISHOP);
        putFigures(2, Figure.Piece.KNIGHT);
        putFigures(3, Figure.Piece.QUEEN);
        putKings();
    }

    public void initBoard(){
        generateBoard();
        fulfillBoard();
    }

    void putPawns(int row, boolean color){
        for (int i = 0; i<=7; i++){
            board[row][i].figure = new Figure(Figure.Piece.PAWN, color);
        }
    }

    void putKings(){
        board[0][4].figure = new Figure(Figure.Piece.KING, false);
        board[7][4].figure = new Figure(Figure.Piece.KING, true);
    }

    void putFigures(int deltaCorner, Figure.Piece figure){
        int i = 7;
        board[0][deltaCorner].figure = new Figure(figure, false);
        board[0][i-deltaCorner].figure = new Figure(figure, false);
        board[7][i-deltaCorner].figure = new Figure(figure, true);
        board[7][deltaCorner].figure = new Figure(figure, true);
    }

    public void printBoard(){
        for (int i = 0; i<=7; i++){
            for(int j = 0; j<=7;j++){
                if(board[i][j].figure != null) {
                    String output = board[i][j].figure.piece.toString();
                    if (board[i][j].figure.piece == Figure.Piece.KNIGHT){
                        output = output.substring(1,2);
                    }
                    output = output.substring(0,1);
                    if(!board[i][j].figure.color){
                        output = output.toLowerCase();
                    }
                    System.out.print(output);

                } else { System.out.print(0); }
            }
            System.out.println();
        }
    }

}
