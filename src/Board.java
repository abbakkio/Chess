public class Board {
    Square[][] board = new Square[8][8];

    public void generateBoard(){
        for (int i = 0; i<=7; i++){
            for(int j = 0; j<=7;j++){
                board[i][j] = new Square(i, j, null);
            }
        }
    }

    public void printBoard(){
        for (int i = 0; i<=7; i++){
            for(int j = 0; j<=7;j++){
                if(board[i][j].figure != null) { System.out.print(board[i][j].figure); } else { System.out.print(0); }
            }
            System.out.println();
        }
    }
}
