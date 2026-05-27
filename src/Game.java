import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

final class Game {
    static Scanner input = new Scanner(System.in);
    private final Grid grid;
    private final int connectN;
    private final Player[] players;
    private final Map<String, Integer> score;
    private final int targetScore;

    public Game(Grid grid, int connectN, int targetScore) {
        this.grid = grid;
        this.connectN = connectN;
        this.targetScore = targetScore;

        this.players = new Player[] {
            new Player("Player 1", GridLayout.YELLOW),
            new Player("Player 2", GridLayout.RED)
        };

        this.score = new HashMap<>();
        for (Player player : this.players) {
            this.score.put(player.getName(), 0);
        }
    }

    private void printBoard() {
        System.out.println("Board:");
        int[][] grids = this.grid.getGrid();
        for (int[] grid1 : grids) {
            String row = "";
            for (int piece : grid1) {
                if (piece == GridLayout.EMPTY.ordinal()) {
                    row += "0 ";
                } else if (piece == GridLayout.YELLOW.ordinal()) {
                    row += "Y ";
                } else if (piece == GridLayout.RED.ordinal()) {
                    row += "R ";
                }
            }
            System.out.println(row);
        }
        System.out.println();
    }

    private int[] playMove(Player player) {
        printBoard();
        System.out.println(player.getName() + "'s turn");
        int colCnt = this.grid.getColumnCount();
        
        System.out.print("Enter column between 0 and " + (colCnt - 1) + " to add piece: ");
        int moveColumn = input.nextInt();
        int moveRow = this.grid.placePiece(moveColumn, player.getPieceColor());
        return new int[] { moveRow, moveColumn };
    }

    private Player playRound() {
        while (true) {
            for (Player player : this.players) {
                int[] pos = playMove(player);
                int row = pos[0];
                int col = pos[1];
                GridLayout pieceColor = player.getPieceColor();
                if (this.grid.checkWin(this.connectN, row, col, pieceColor)) {
                    this.score.put(player.getName(), this.score.get(player.getName()) + 1);
                    return player;
                }
            }
        }
    }

    public void play() {
        int maxScore = 0;
        Player winner = null;
        while (maxScore < this.targetScore) {
            winner = playRound();
            System.out.println(winner.getName() + " won the round");
            maxScore = Math.max(this.score.get(winner.getName()), maxScore);

            this.grid.initGrid(); // reset grid
        } 
        if (winner != null){
            System.out.println(winner.getName() + " won the game");
        }
    }
}