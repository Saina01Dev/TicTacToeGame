import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {
    private JButton[][] board = new JButton[3][3];
    private JLabel statusLabel;
    private JButton resetBtn;
    private boolean xTurn = true;
    private boolean gameOver = false;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(238, 238, 238));
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        boardPanel.setBackground(new Color(238, 238, 238));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = new JButton("");
                board[i][j].setFont(new Font("Segoe UI", Font.BOLD, 40));
                board[i][j].setFocusPainted(false);
                board[i][j].setBackground(new Color(200, 200, 200));
                board[i][j].setForeground(new Color(80, 80, 80));
                board[i][j].addActionListener(this);
                boardPanel.add(board[i][j]);
            }
        }

        statusLabel = new JLabel("X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 32));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(Color.WHITE);
        statusLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        statusLabel.setPreferredSize(new Dimension(350, 80));

        JPanel statusWrapper = new JPanel(new FlowLayout());
        statusWrapper.setBackground(new Color(238, 238, 238));
        statusWrapper.add(statusLabel);

        resetBtn = new JButton("Reset-Game");
        resetBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resetBtn.setFocusPainted(false);
        resetBtn.setBackground(new Color(220, 220, 220));
        resetBtn.setPreferredSize(new Dimension(150, 40));
        resetBtn.addActionListener(e -> resetGame());
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));
        bottomPanel.setBackground(new Color(238, 238, 238));
        bottomPanel.add(resetBtn);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(238, 238, 238));

        centerPanel.add(boardPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(statusWrapper);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(bottomPanel);

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        JButton clickedBtn = (JButton) e.getSource();
        if (!clickedBtn.getText().equals("")) return;

        if (xTurn) {
            clickedBtn.setText("X");
            statusLabel.setText("O's Turn");
        } else {
            clickedBtn.setText("O");
            statusLabel.setText("X's Turn");
        }

        xTurn = !xTurn;
        checkWinner();
    }

    private void checkWinner() {
        String winner = "";

        for (int i = 0; i < 3; i++) {
            if (checkTriple(board[i][0], board[i][1], board[i][2])) winner = board[i][0].getText();
            if (checkTriple(board[0][i], board[1][i], board[2][i])) winner = board[0][i].getText();
        }

        if (checkTriple(board[0][0], board[1][1], board[2][2])) winner = board[0][0].getText();
        if (checkTriple(board[0][2], board[1][1], board[2][0])) winner = board[0][2].getText();

        if (!winner.equals("")) {
            statusLabel.setText(winner + " Won");
            gameOver = true;
            disableBoard();
            return;
        }

        boolean full = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].getText().equals("")) full = false;
            }
        }

        if (full) {
            statusLabel.setText("Draw");
            gameOver = true;
        }
    }

    private boolean checkTriple(JButton b1, JButton b2, JButton b3) {
        String t1 = b1.getText();
        String t2 = b2.getText();
        String t3 = b3.getText();
        return !t1.equals("") && t1.equals(t2) && t2.equals(t3);
    }

    private void disableBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j].setEnabled(false);
            }
        }
    }

    private void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j].setText("");
                board[i][j].setEnabled(true);
            }
        }
        xTurn = true;
        gameOver = false;
        statusLabel.setText("X's Turn");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}
        new TicTacToe();
    }
}
