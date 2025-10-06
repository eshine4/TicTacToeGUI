import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {
    private static final int ROW = 3;
    private static final int COL = 3;
    private JButton[][] buttons = new JButton[ROW][COL];
    private String[][] board = new String[ROW][COL];
    private String player = "X";
    private int moveCount = 0;
    private final int MOVES_FOR_WIN = 5;
    private final int MOVES_FOR_TIE = 7;

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(ROW, COL));
        Font font = new Font("Arial", Font.BOLD, 60);

        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                buttons[r][c] = new JButton(" ");
                buttons[r][c].setFont(font);
                buttons[r][c].setFocusPainted(false);
                board[r][c] = " ";
                final int row = r;
                final int col = c;
                buttons[r][c].addActionListener(e -> handleMove(row, col));
                boardPanel.add(buttons[r][c]);
            }
        }

        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));

        add(boardPanel, BorderLayout.CENTER);
        add(quitButton, BorderLayout.SOUTH);

        setSize(400, 450);
        setVisible(true);
    }

    private void handleMove(int row, int col) {
        if (!board[row][col].equals(" ")) {
            JOptionPane.showMessageDialog(this, "Invalid move. Try again!");
            return;
        }

        board[row][col] = player;
        buttons[row][col].setText(player);
        moveCount++;

        if (moveCount >= MOVES_FOR_WIN && isWin(player)) {
            JOptionPane.showMessageDialog(this, "Player " + player + " wins!");
            if (playAgain()) resetGame();
            else System.exit(0);
            return;
        }

        if (moveCount >= MOVES_FOR_TIE && isTie()) {
            JOptionPane.showMessageDialog(this, "It's a tie!");
            if (playAgain()) resetGame();
            else System.exit(0);
            return;
        }

        player = (player.equals("X")) ? "O" : "X";
    }

    private boolean playAgain() {
        int choice = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
        return choice == JOptionPane.YES_OPTION;
    }

    private void resetGame() {
        player = "X";
        moveCount = 0;
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                board[r][c] = " ";
                buttons[r][c].setText(" ");
            }
        }
    }

    private boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagWin(player);
    }

    private boolean isRowWin(String player) {
        for (int r = 0; r < ROW; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player))
                return true;
        }
        return false;
    }

    private boolean isColWin(String player) {
        for (int c = 0; c < COL; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player))
                return true;
        }
        return false;
    }

    private boolean isDiagWin(String player) {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
            return true;
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player))
            return true;
        return false;
    }

    private boolean isTie() {
        boolean xFlag = false;
        boolean oFlag = false;
        for (int r = 0; r < ROW; r++) {
            if (board[r][0].equals("X") || board[r][1].equals("X") || board[r][2].equals("X"))
                xFlag = true;
            if (board[r][0].equals("O") || board[r][1].equals("O") || board[r][2].equals("O"))
                oFlag = true;
            if (!(xFlag && oFlag))
                return false;
            xFlag = oFlag = false;
        }

        for (int c = 0; c < COL; c++) {
            if (board[0][c].equals("X") || board[1][c].equals("X") || board[2][c].equals("X"))
                xFlag = true;
            if (board[0][c].equals("O") || board[1][c].equals("O") || board[2][c].equals("O"))
                oFlag = true;
            if (!(xFlag && oFlag))
                return false;
            xFlag = oFlag = false;
        }

        if (!(hasBoth("X", "O", 0, 0, 1, 1, 2, 2))) return false;
        if (!(hasBoth("X", "O", 0, 2, 1, 1, 2, 0))) return false;

        return true;
    }

    private boolean hasBoth(String x, String o, int r1, int c1, int r2, int c2, int r3, int c3) {
        boolean xFlag = false, oFlag = false;
        if (board[r1][c1].equals("X") || board[r2][c2].equals("X") || board[r3][c3].equals("X"))
            xFlag = true;
        if (board[r1][c1].equals("O") || board[r2][c2].equals("O") || board[r3][c3].equals("O"))
            oFlag = true;
        return xFlag && oFlag;
    }
}
