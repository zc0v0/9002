package com.rhythmgame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class RhythmGame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String selectedDifficulty;
    private int selectedSong;
    private GamePanel gamePanel;

    public static final String[] DIFFICULTIES = {"Easy", "Medium", "Hard"};
    public static final Color[] DIFFICULTY_COLORS = {new Color(76, 175, 80), new Color(255, 193, 7), new Color(244, 67, 54)};
    public static final String[] SONG_NAMES = {"Spring Melody", "Summer Breeze", "Autumn Leaves", "Winter Song"};

    public RhythmGame() {
        setTitle("音乐节奏游戏");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createMainMenuPanel(), "MainMenu");
        mainPanel.add(createDifficultyPanel(), "Difficulty");
        mainPanel.add(createSongPanel(), "Song");
        mainPanel.add(createGamePanel(), "Game");
        mainPanel.add(createGameOverPanel(), "GameOver");

        add(mainPanel);
        cardLayout.show(mainPanel, "MainMenu");

        setVisible(true);
    }

    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 50));

        JLabel titleLabel = new JLabel("音乐节奏游戏", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 50, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 30));
        buttonPanel.setOpaque(false);

        JButton startButton = createStyledButton("开始游戏", new Color(76, 175, 80));
        startButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty"));

        JButton exitButton = createStyledButton("退出游戏", new Color(244, 67, 54));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);

        JLabel instructionLabel = new JLabel("按 D、F、J、K 键击打音符", SwingConstants.CENTER);
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        instructionLabel.setForeground(Color.LIGHT_GRAY);
        instructionLabel.setBorder(BorderFactory.createEmptyBorder(50, 0, 100, 0));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(instructionLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createDifficultyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 50));

        JLabel titleLabel = new JLabel("选择难度", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(80, 0, 40, 0));

        JPanel difficultyPanel = new JPanel();
        difficultyPanel.setLayout(new GridLayout(1, 3, 30, 0));
        difficultyPanel.setOpaque(false);
        difficultyPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        for (int i = 0; i < DIFFICULTIES.length; i++) {
            final String difficulty = DIFFICULTIES[i];
            final Color color = DIFFICULTY_COLORS[i];

            JButton button = new JButton(difficulty);
            button.setFont(new Font("Arial", Font.BOLD, 24));
            button.setForeground(Color.WHITE);
            button.setBackground(color);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setPreferredSize(new Dimension(180, 100));

            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setBackground(color.darker());
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    button.setBackground(color);
                }
            });

            button.addActionListener(e -> {
                selectedDifficulty = difficulty;
                cardLayout.show(mainPanel, "Song");
            });

            difficultyPanel.add(button);
        }

        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 80, 0));

        JButton backButton = createStyledButton("返回", new Color(100, 100, 100));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
        backPanel.add(backButton);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(difficultyPanel, BorderLayout.CENTER);
        panel.add(backPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createSongPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 50));

        JLabel titleLabel = new JLabel("选择歌曲", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(80, 0, 40, 0));

        JPanel songPanel = new JPanel();
        songPanel.setLayout(new GridLayout(4, 1, 20, 20));
        songPanel.setOpaque(false);
        songPanel.setBorder(BorderFactory.createEmptyBorder(0, 150, 0, 150));

        for (int i = 0; i < SONG_NAMES.length; i++) {
            final int songIndex = i + 1;
            final String songName = SONG_NAMES[i];

            JButton button = new JButton("歌曲 " + songIndex + ": " + songName);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(63, 81, 181));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setPreferredSize(new Dimension(400, 60));

            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setBackground(new Color(48, 63, 159));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    button.setBackground(new Color(63, 81, 181));
                }
            });

            button.addActionListener(e -> {
                selectedSong = songIndex;
                startGame();
            });

            songPanel.add(button);
        }

        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 60, 0));

        JButton backButton = createStyledButton("返回", new Color(100, 100, 100));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty"));
        backPanel.add(backButton);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(songPanel, BorderLayout.CENTER);
        panel.add(backPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createGamePanel() {
        gamePanel = new GamePanel();
        return gamePanel;
    }

    private JPanel createGameOverPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 50));

        JLabel titleLabel = new JLabel("游戏结束", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(80, 0, 40, 0));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(3, 1, 20, 20));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(0, 200, 0, 200));

        JLabel scoreLabel = new JLabel("最终得分: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 28));
        scoreLabel.setForeground(new Color(255, 193, 7));
        scoreLabel.setName("ScoreLabel");

        JLabel comboLabel = new JLabel("最高连击: 0", SwingConstants.CENTER);
        comboLabel.setFont(new Font("Arial", Font.BOLD, 28));
        comboLabel.setForeground(new Color(76, 175, 80));
        comboLabel.setName("ComboLabel");

        JLabel gradeLabel = new JLabel("评价: -", SwingConstants.CENTER);
        gradeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        gradeLabel.setForeground(Color.WHITE);
        gradeLabel.setName("GradeLabel");

        infoPanel.add(scoreLabel);
        infoPanel.add(comboLabel);
        infoPanel.add(gradeLabel);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 30));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 80, 0));

        JButton retryButton = createStyledButton("重新开始", new Color(76, 175, 80));
        retryButton.addActionListener(e -> startGame());

        JButton menuButton = createStyledButton("返回主菜单", new Color(63, 81, 181));
        menuButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));

        buttonPanel.add(retryButton);
        buttonPanel.add(menuButton);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void startGame() {
        gamePanel.resetGame();
        cardLayout.show(mainPanel, "Game");
        gamePanel.requestFocus();
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(180, 50));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    public void showGameOver(int score, int maxCombo, double accuracy) {
        JPanel panel = (JPanel) mainPanel.getComponent(4);
        Component[] components = panel.getComponents();
        
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel infoPanel = (JPanel) comp;
                for (Component c : infoPanel.getComponents()) {
                    if (c instanceof JLabel) {
                        JLabel label = (JLabel) c;
                        if ("ScoreLabel".equals(label.getName())) {
                            label.setText("最终得分: " + score);
                        } else if ("ComboLabel".equals(label.getName())) {
                            label.setText("最高连击: " + maxCombo);
                        } else if ("GradeLabel".equals(label.getName())) {
                            String grade;
                            if (accuracy >= 95) grade = "S";
                            else if (accuracy >= 90) grade = "A";
                            else if (accuracy >= 80) grade = "B";
                            else if (accuracy >= 70) grade = "C";
                            else grade = "D";
                            label.setText("评价: " + grade);
                        }
                    }
                }
            }
        }
        
        cardLayout.show(mainPanel, "GameOver");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(RhythmGame::new);
    }

    class GamePanel extends JPanel implements ActionListener, KeyListener {
        private Timer timer;
        private ArrayList<Note> notes;
        private Random random;
        private int score;
        private int combo;
        private int maxCombo;
        private int totalNotes;
        private int hitNotes;
        private int perfectCount;
        private int goodCount;
        private int missCount;
        private long lastSpawnTime;
        private long gameStartTime;
        private boolean isPlaying;
        private int spawnInterval;
        private int noteSpeed;
        private String currentJudgment;
        private long judgmentDisplayTime;

        private static final int LANES = 4;
        private static final int[] LANE_KEYS = {KeyEvent.VK_D, KeyEvent.VK_F, KeyEvent.VK_J, KeyEvent.VK_K};
        private static final Color[] LANE_COLORS = {
            new Color(244, 67, 54),
            new Color(76, 175, 80),
            new Color(33, 150, 243),
            new Color(255, 193, 7)
        };
        private static final int JUDGMENT_LINE_Y = 500;
        private static final int PERFECT_RANGE = 30;
        private static final int GOOD_RANGE = 60;
        private static final int MISS_RANGE = 80;

        public GamePanel() {
            setLayout(null);
            setBackground(new Color(20, 20, 30));
            setFocusable(true);
            addKeyListener(this);

            notes = new ArrayList<>();
            random = new Random();
            timer = new Timer(16, this);
        }

        public void resetGame() {
            notes.clear();
            score = 0;
            combo = 0;
            maxCombo = 0;
            totalNotes = 0;
            hitNotes = 0;
            perfectCount = 0;
            goodCount = 0;
            missCount = 0;
            currentJudgment = "";
            judgmentDisplayTime = 0;

            switch (selectedDifficulty) {
                case "Easy":
                    spawnInterval = 1000;
                    noteSpeed = 3;
                    break;
                case "Medium":
                    spawnInterval = 700;
                    noteSpeed = 5;
                    break;
                case "Hard":
                    spawnInterval = 400;
                    noteSpeed = 7;
                    break;
            }

            isPlaying = true;
            gameStartTime = System.currentTimeMillis();
            lastSpawnTime = gameStartTime;
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            int laneWidth = 800 / LANES;
            for (int i = 0; i < LANES; i++) {
                g2d.setColor(LANE_COLORS[i].darker());
                g2d.fillRect(i * laneWidth, 0, laneWidth, getHeight());
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRect(i * laneWidth, 0, laneWidth, getHeight());

                g2d.setColor(LANE_COLORS[i]);
                g2d.setFont(new Font("Arial", Font.BOLD, 36));
                String keyChar = KeyEvent.getKeyText(LANE_KEYS[i]);
                g2d.drawString(keyChar, i * laneWidth + laneWidth / 2 - 15, JUDGMENT_LINE_Y + 50);
            }

            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(4));
            g2d.drawLine(0, JUDGMENT_LINE_Y, getWidth(), JUDGMENT_LINE_Y);

            g2d.setColor(new Color(255, 255, 255, 50));
            g2d.fillRect(0, JUDGMENT_LINE_Y - MISS_RANGE, getWidth(), MISS_RANGE * 2);

            for (Note note : notes) {
                g2d.setColor(note.color);
                g2d.fillRoundRect(note.x, note.y, note.width, note.height, 10, 10);
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(note.x, note.y, note.width, note.height, 10, 10);
            }

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            g2d.drawString("分数: " + score, 20, 40);
            g2d.drawString("连击: " + combo, 20, 80);
            g2d.drawString("最高连击: " + maxCombo, 20, 120);

            g2d.setColor(new Color(244, 67, 54));
            g2d.drawString("难度: " + selectedDifficulty, 20, 160);
            g2d.setColor(Color.WHITE);
            g2d.drawString("歌曲: " + SONG_NAMES[selectedSong - 1], 20, 200);

            if (!currentJudgment.isEmpty() && System.currentTimeMillis() - judgmentDisplayTime < 500) {
                g2d.setFont(new Font("Arial", Font.BOLD, 48));
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(currentJudgment)) / 2;
                int y = JUDGMENT_LINE_Y - 80;

                if (currentJudgment.equals("Perfect")) {
                    g2d.setColor(new Color(255, 193, 7));
                } else if (currentJudgment.equals("Good")) {
                    g2d.setColor(new Color(76, 175, 80));
                } else {
                    g2d.setColor(new Color(244, 67, 54));
                }

                g2d.drawString(currentJudgment, x, y);
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!isPlaying) return;

            long currentTime = System.currentTimeMillis();

            if (currentTime - lastSpawnTime > spawnInterval) {
                spawnNote();
                lastSpawnTime = currentTime;
            }

            for (int i = notes.size() - 1; i >= 0; i--) {
                Note note = notes.get(i);
                note.y += noteSpeed;

                if (note.y > JUDGMENT_LINE_Y + MISS_RANGE && !note.isHit) {
                    missCount++;
                    totalNotes++;
                    combo = 0;
                    showJudgment("Miss");
                    notes.remove(i);
                }
            }

            if (currentTime - gameStartTime > 30000) {
                endGame();
            }

            repaint();
        }

        private void spawnNote() {
            int laneWidth = 800 / LANES;
            int lane = random.nextInt(LANES);
            Note note = new Note(
                lane * laneWidth + 10,
                -60,
                laneWidth - 20,
                50,
                LANE_COLORS[lane],
                lane
            );
            notes.add(note);
        }

        private void showJudgment(String judgment) {
            currentJudgment = judgment;
            judgmentDisplayTime = System.currentTimeMillis();
        }

        private void checkHit(int lane) {
            for (int i = notes.size() - 1; i >= 0; i--) {
                Note note = notes.get(i);
                if (note.lane == lane && !note.isHit) {
                    int distance = Math.abs(note.y + note.height / 2 - JUDGMENT_LINE_Y);

                    if (distance <= PERFECT_RANGE) {
                        score += 100 + combo * 10;
                        combo++;
                        maxCombo = Math.max(maxCombo, combo);
                        hitNotes++;
                        totalNotes++;
                        perfectCount++;
                        note.isHit = true;
                        showJudgment("Perfect");
                        notes.remove(i);
                        return;
                    } else if (distance <= GOOD_RANGE) {
                        score += 50 + combo * 5;
                        combo++;
                        maxCombo = Math.max(maxCombo, combo);
                        hitNotes++;
                        totalNotes++;
                        goodCount++;
                        note.isHit = true;
                        showJudgment("Good");
                        notes.remove(i);
                        return;
                    } else if (distance <= MISS_RANGE) {
                        missCount++;
                        totalNotes++;
                        combo = 0;
                        note.isHit = true;
                        showJudgment("Miss");
                        notes.remove(i);
                        return;
                    }
                }
            }
        }

        private void endGame() {
            isPlaying = false;
            timer.stop();
            double accuracy = totalNotes > 0 ? (double) hitNotes / totalNotes * 100 : 0;
            showGameOver(score, maxCombo, accuracy);
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (!isPlaying) return;

            int keyCode = e.getKeyCode();
            for (int i = 0; i < LANE_KEYS.length; i++) {
                if (keyCode == LANE_KEYS[i]) {
                    checkHit(i);
                    break;
                }
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }
    }

    class Note {
        int x, y, width, height, lane;
        Color color;
        boolean isHit;

        public Note(int x, int y, int width, int height, Color color, int lane) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.color = color;
            this.lane = lane;
            this.isHit = false;
        }
    }
}
