import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class WhackAMoleGame extends JFrame implements ActionListener {

    private final JLabel scoreLabel = new JLabel("Score: 0");
    private final JLabel timeLabel = new JLabel("Time: 30s");
    private final JLabel highScoreLabel = new JLabel("High Score: 0");

    private final JButton[] holeButtons = new JButton[GameEngine.GRID_SIZE];
    private final JButton startButton = new JButton("Start Game");
    private final JButton exitButton = new JButton("Exit");

    private GameEngine gameEngine;
    private Thread gameThread;

    private final HighScoreManager highScoreManager = new HighScoreManager();
    private List<PlayerScore> highScores = new ArrayList<>();

    public WhackAMoleGame() {
        super("Whack-A-Mole");
        loadHighScores();
        buildGui();
        attachWindowListener();
    }

   
    private void buildGui() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        infoPanel.add(scoreLabel);
        infoPanel.add(highScoreLabel);
        infoPanel.add(timeLabel);
        add(infoPanel, BorderLayout.NORTH);

        
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        for (int i = 0; i < holeButtons.length; i++) {
            JButton btn = new JButton();
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(100, 100));
            btn.setHorizontalAlignment(SwingConstants.CENTER);
            btn.setVerticalAlignment(SwingConstants.CENTER);
            btn.setActionCommand("HOLE_" + i);
            btn.addActionListener(this);

            holeButtons[i] = btn;
            gridPanel.add(btn);
        }
        add(gridPanel, BorderLayout.CENTER);

        
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        startButton.setActionCommand("START");
        exitButton.setActionCommand("EXIT");
        startButton.addActionListener(this);
        exitButton.addActionListener(this);
        controlPanel.add(startButton);
        controlPanel.add(exitButton);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void attachWindowListener() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                
                if (gameThread != null && gameThread.isAlive()) {
                    gameEngine.stopGame();
                    gameThread.interrupt();
                }
                saveHighScores();
                dispose();
                System.exit(0);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ("START".equals(command)) {
            startNewGame();
        } else if ("EXIT".equals(command)) {
             dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
        } else if (command.startsWith("HOLE_")) {
            int index = Integer.parseInt(command.substring("HOLE_".length()));
            if (gameEngine != null) {
                gameEngine.whackHole(index);
            }
        }
    }


    private void startNewGame() {
        if (gameThread != null && gameThread.isAlive()) {
            gameEngine.stopGame();
            gameThread.interrupt();
        }

        gameEngine = new GameEngine(this);
        gameThread = new Thread(gameEngine, "GameEngineThread");
        gameThread.start();
    }

    
    public void showOccupantAt(int index, HoleOccupant occ) {
        SwingUtilities.invokeLater(() -> {
            JButton btn = holeButtons[index];
            btn.setIcon(occ != null ? occ.getImageIcon() : null);
            btn.setText(""); 
        });
    }

    public void updateScore(int score) {
        SwingUtilities.invokeLater(() -> scoreLabel.setText("Score: " + score));
    }

    public void updateTime(int secondsRemaining) {
        SwingUtilities.invokeLater(() -> timeLabel.setText("Time: " + secondsRemaining + "s"));
    }

    public void handleGameOver(int finalScore) {
        SwingUtilities.invokeLater(() -> {
            updateScore(finalScore);

            String name = JOptionPane.showInputDialog(
                    this,
                    "Game Over! Your score: " + finalScore + "\nEnter your name:",
                    "Game Over",
                    JOptionPane.PLAIN_MESSAGE
            );

            if (name != null && !name.trim().isEmpty()) {
                PlayerScore ps = new PlayerScore(name.trim(), finalScore);
                highScores.add(ps);
                sortHighScores();
                updateHighScoreLabel();
                saveHighScores();
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Play another round?",
                    "Whack-A-Mole",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                startNewGame();
            }
        });
    }

    
    private void loadHighScores() {
        try {
            highScores = highScoreManager.loadScores();
        } catch (HighScoreException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load high scores. Starting with an empty table.\n" + e.getMessage(),
                    "High Scores",
                    JOptionPane.WARNING_MESSAGE
            );
            highScores = new ArrayList<>();
        }
        sortHighScores();
        updateHighScoreLabel();
    }

    private void saveHighScores() {
        try {
            highScoreManager.saveScores(highScores);
        } catch (HighScoreException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not save high scores.\n" + e.getMessage(),
                    "High Scores",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

   
    private void sortHighScores() {
        Collections.sort(
                highScores,
                Comparator.comparingInt(PlayerScore::getScore).reversed()
        );

        if (highScores.size() > 10) {
            highScores = new ArrayList<>(highScores.subList(0, 10));
        }
    }

    private void updateHighScoreLabel() {
        int best = highScores.isEmpty() ? 0 : highScores.get(0).getScore();
        highScoreLabel.setText("High Score: " + best);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WhackAMoleGame game = new WhackAMoleGame();
            game.setVisible(true);
        });
    }
}
