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
    private JLabel scoreLabel;
    private JLabel comboLabel;
    private JLabel maxComboLabel;
    private JLabel difficultyLabel;
    private JLabel songLabel;
    private JLabel timeLabel;
    private JLabel notesLeftLabel;

    public static final String[] DIFFICULTIES = {"Easy", "Medium", "Hard"};
    public static final Color[] DIFFICULTY_COLORS = {new Color(76, 175, 80), new Color(255, 193, 7), new Color(244, 67, 54)};
    public static final String[] SONG_NAMES = {"Spring Melody", "Summer Breeze", "Autumn Leaves", "Winter Song"};
    public static final String[] CHINESE_SONG_NAMES = {"春天旋律", "夏日微风", "秋日落叶", "冬日恋歌"};

    private static Font getChineseFont(int style, int size) {
        Font font = new Font("Microsoft YaHei", style, size);
        if (!font.canDisplay('中')) {
            font = new Font("SimHei", style, size);
            if (!font.canDisplay('中')) {
                font = new Font("SimSun", style, size);
                if (!font.canDisplay('中')) {
                    font = new Font("Dialog", style, size);
                }
            }
        }
        return font;
    }

    public RhythmGame() {
        setTitle("音乐节奏游戏");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createMainMenuPanel(), "MainMenu");
        mainPanel.add(createDifficultyPanel(), "Difficulty");
        mainPanel.add(createSongPanel(), "Song");
        mainPanel.add(createGameContainerPanel(), "Game");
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
        titleLabel.setFont(getChineseFont(Font.BOLD, 56));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(120, 0, 60, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 60, 40));
        buttonPanel.setOpaque(false);

        JButton startButton = createStyledButton("开始游戏", new Color(76, 175, 80));
        startButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty"));

        JButton exitButton = createStyledButton("退出游戏", new Color(244, 67, 54));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);

        JLabel instructionLabel = new JLabel("按 D、F、J、K 键击打音符", SwingConstants.CENTER);
        instructionLabel.setFont(getChineseFont(Font.PLAIN, 22));
        instructionLabel.setForeground(Color.LIGHT_GRAY);
        instructionLabel.setBorder(BorderFactory.createEmptyBorder(60, 0, 120, 0));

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
        titleLabel.setFont(getChineseFont(Font.BOLD, 42));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 50, 0));

        JPanel difficultyPanel = new JPanel();
        difficultyPanel.setLayout(new GridLayout(1, 3, 40, 0));
        difficultyPanel.setOpaque(false);
        difficultyPanel.setBorder(BorderFactory.createEmptyBorder(0, 80, 0, 80));

        String[] chineseDifficulties = {"简单", "中等", "困难"};
        for (int i = 0; i < DIFFICULTIES.length; i++) {
            final String difficulty = DIFFICULTIES[i];
            final Color color = DIFFICULTY_COLORS[i];
            final String chineseDiff = chineseDifficulties[i];

            JButton button = new JButton("<html><center>" + chineseDiff + "<br><font size='4'>" + difficulty + "</font></center></html>");
            button.setFont(getChineseFont(Font.BOLD, 28));
            button.setForeground(Color.WHITE);
            button.setBackground(color);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setPreferredSize(new Dimension(220, 130));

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
        backPanel.setBorder(BorderFactory.createEmptyBorder(70, 0, 100, 0));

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
        titleLabel.setFont(getChineseFont(Font.BOLD, 42));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 50, 0));

        JPanel songPanel = new JPanel();
        songPanel.setLayout(new GridLayout(4, 1, 25, 25));
        songPanel.setOpaque(false);
        songPanel.setBorder(BorderFactory.createEmptyBorder(0, 180, 0, 180));

        for (int i = 0; i < SONG_NAMES.length; i++) {
            final int songIndex = i + 1;
            final String songName = SONG_NAMES[i];
            final String chineseName = CHINESE_SONG_NAMES[i];

            JButton button = new JButton("<html><center>歌曲 " + songIndex + ": " + chineseName + "<br><font size='4'>" + songName + "</font></center></html>");
            button.setFont(getChineseFont(Font.BOLD, 22));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(63, 81, 181));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setPreferredSize(new Dimension(450, 75));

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
        backPanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 80, 0));

        JButton backButton = createStyledButton("返回", new Color(100, 100, 100));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Difficulty"));
        backPanel.add(backButton);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(songPanel, BorderLayout.CENTER);
        panel.add(backPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createGameContainerPanel() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(20, 20, 30));

        JPanel infoPanel = new JPanel(new GridLayout(2, 7, 10, 10));
        infoPanel.setBackground(new Color(40, 40, 60));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        scoreLabel = new JLabel("分数: 0");
        scoreLabel.setFont(getChineseFont(Font.BOLD, 18));
        scoreLabel.setForeground(new Color(255, 193, 7));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);

        comboLabel = new JLabel("连击: 0");
        comboLabel.setFont(getChineseFont(Font.BOLD, 18));
        comboLabel.setForeground(new Color(76, 175, 80));
        comboLabel.setHorizontalAlignment(SwingConstants.CENTER);

        maxComboLabel = new JLabel("最高连击: 0");
        maxComboLabel.setFont(getChineseFont(Font.BOLD, 18));
        maxComboLabel.setForeground(new Color(33, 150, 243));
        maxComboLabel.setHorizontalAlignment(SwingConstants.CENTER);

        difficultyLabel = new JLabel("难度: -");
        difficultyLabel.setFont(getChineseFont(Font.BOLD, 18));
        difficultyLabel.setForeground(new Color(244, 67, 54));
        difficultyLabel.setHorizontalAlignment(SwingConstants.CENTER);

        songLabel = new JLabel("歌曲: -");
        songLabel.setFont(getChineseFont(Font.BOLD, 18));
        songLabel.setForeground(Color.WHITE);
        songLabel.setHorizontalAlignment(SwingConstants.CENTER);

        timeLabel = new JLabel("剩余时间: 30秒");
        timeLabel.setFont(getChineseFont(Font.BOLD, 18));
        timeLabel.setForeground(new Color(255, 152, 0));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        notesLeftLabel = new JLabel("剩余音符: 0");
        notesLeftLabel.setFont(getChineseFont(Font.BOLD, 18));
        notesLeftLabel.setForeground(new Color(156, 39, 176));
        notesLeftLabel.setHorizontalAlignment(SwingConstants.CENTER);

        infoPanel.add(scoreLabel);
        infoPanel.add(comboLabel);
        infoPanel.add(maxComboLabel);
        infoPanel.add(difficultyLabel);
        infoPanel.add(songLabel);
        infoPanel.add(timeLabel);
        infoPanel.add(notesLeftLabel);

        gamePanel = new GamePanel();

        container.add(infoPanel, BorderLayout.NORTH);
        container.add(gamePanel, BorderLayout.CENTER);

        return container;
    }

    private JPanel createGameOverPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 50));

        JLabel titleLabel = new JLabel("游戏结束", SwingConstants.CENTER);
        titleLabel.setFont(getChineseFont(Font.BOLD, 56));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 0, 50, 0));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(3, 1, 25, 25));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(0, 250, 0, 250));

        JLabel scoreLabel = new JLabel("最终得分: 0", SwingConstants.CENTER);
        scoreLabel.setFont(getChineseFont(Font.BOLD, 32));
        scoreLabel.setForeground(new Color(255, 193, 7));
        scoreLabel.setName("ScoreLabel");

        JLabel comboLabel = new JLabel("最高连击: 0", SwingConstants.CENTER);
        comboLabel.setFont(getChineseFont(Font.BOLD, 32));
        comboLabel.setForeground(new Color(76, 175, 80));
        comboLabel.setName("ComboLabel");

        JLabel gradeLabel = new JLabel("评价: -", SwingConstants.CENTER);
        gradeLabel.setFont(getChineseFont(Font.BOLD, 32));
        gradeLabel.setForeground(Color.WHITE);
        gradeLabel.setName("GradeLabel");

        infoPanel.add(scoreLabel);
        infoPanel.add(comboLabel);
        infoPanel.add(gradeLabel);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 60, 40));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(70, 0, 100, 0));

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
        String[] chineseDifficulties = {"简单", "中等", "困难"};
        int diffIndex = 0;
        for (int i = 0; i < DIFFICULTIES.length; i++) {
            if (DIFFICULTIES[i].equals(selectedDifficulty)) {
                diffIndex = i;
                break;
            }
        }
        difficultyLabel.setText("难度: " + chineseDifficulties[diffIndex] + " (" + selectedDifficulty + ")");
        songLabel.setText("歌曲: " + CHINESE_SONG_NAMES[selectedSong - 1]);
        
        gamePanel.resetGame();
        cardLayout.show(mainPanel, "Game");
        gamePanel.requestFocus();
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(getChineseFont(Font.BOLD, 22));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(200, 60));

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

    public void updateInfoPanel(int score, int combo, int maxCombo, int timeLeft, int notesLeft, int totalNotes) {
        if (scoreLabel != null) {
            scoreLabel.setText("分数: " + score);
        }
        if (comboLabel != null) {
            comboLabel.setText("连击: " + combo);
        }
        if (maxComboLabel != null) {
            maxComboLabel.setText("最高连击: " + maxCombo);
        }
        if (timeLabel != null) {
            timeLabel.setText("剩余时间: " + timeLeft + "秒");
        }
        if (notesLeftLabel != null) {
            notesLeftLabel.setText("剩余音符: " + notesLeft + " / " + totalNotes);
        }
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
        private int totalGameNotes;
        private int spawnedNotes;
        private static final int GAME_DURATION_SECONDS = 30;

        private static final int LANES = 4;
        private static final int[] LANE_KEYS = {KeyEvent.VK_D, KeyEvent.VK_F, KeyEvent.VK_J, KeyEvent.VK_K};
        private static final Color[] LANE_COLORS = {
            new Color(244, 67, 54),
            new Color(76, 175, 80),
            new Color(33, 150, 243),
            new Color(255, 193, 7)
        };
        private static final int JUDGMENT_LINE_Y = 550;
        private static final int PERFECT_RANGE = 35;
        private static final int GOOD_RANGE = 70;
        private static final int MISS_RANGE = 90;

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
            spawnedNotes = 0;

            switch (selectedDifficulty) {
                case "Easy":
                    spawnInterval = 1000;
                    noteSpeed = 4;
                    totalGameNotes = 30;
                    break;
                case "Medium":
                    spawnInterval = 700;
                    noteSpeed = 6;
                    totalGameNotes = 45;
                    break;
                case "Hard":
                    spawnInterval = 450;
                    noteSpeed = 8;
                    totalGameNotes = 65;
                    break;
                default:
                    spawnInterval = 1000;
                    noteSpeed = 4;
                    totalGameNotes = 30;
            }

            isPlaying = true;
            gameStartTime = System.currentTimeMillis();
            lastSpawnTime = gameStartTime;
            updateInfoPanel(score, combo, maxCombo, GAME_DURATION_SECONDS, totalGameNotes, totalGameNotes);
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            int laneWidth = 1000 / LANES;
            for (int i = 0; i < LANES; i++) {
                g2d.setColor(LANE_COLORS[i].darker());
                g2d.fillRect(i * laneWidth, 0, laneWidth, getHeight());
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(3));
                g2d.drawRect(i * laneWidth, 0, laneWidth, getHeight());

                g2d.setColor(LANE_COLORS[i]);
                g2d.setFont(getChineseFont(Font.BOLD, 42));
                String keyChar = KeyEvent.getKeyText(LANE_KEYS[i]);
                g2d.drawString(keyChar, i * laneWidth + laneWidth / 2 - 20, JUDGMENT_LINE_Y + 60);
            }

            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(5));
            g2d.drawLine(0, JUDGMENT_LINE_Y, getWidth(), JUDGMENT_LINE_Y);

            g2d.setColor(new Color(255, 255, 255, 40));
            g2d.fillRect(0, JUDGMENT_LINE_Y - MISS_RANGE, getWidth(), MISS_RANGE * 2);

            for (Note note : notes) {
                g2d.setColor(note.color);
                g2d.fillRoundRect(note.x, note.y, note.width, note.height, 15, 15);
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(3));
                g2d.drawRoundRect(note.x, note.y, note.width, note.height, 15, 15);
            }

            if (!currentJudgment.isEmpty() && System.currentTimeMillis() - judgmentDisplayTime < 600) {
                g2d.setFont(getChineseFont(Font.BOLD, 56));
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(currentJudgment)) / 2;
                int y = JUDGMENT_LINE_Y - 100;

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
            long elapsedTime = currentTime - gameStartTime;
            int timeLeft = GAME_DURATION_SECONDS - (int) (elapsedTime / 1000);
            if (timeLeft < 0) timeLeft = 0;

            if (currentTime - lastSpawnTime > spawnInterval && spawnedNotes < totalGameNotes) {
                spawnNote();
                lastSpawnTime = currentTime;
            }

            int activeNotes = 0;
            for (int i = notes.size() - 1; i >= 0; i--) {
                Note note = notes.get(i);
                note.y += noteSpeed;

                if (note.y > JUDGMENT_LINE_Y + MISS_RANGE && !note.isHit) {
                    missCount++;
                    totalNotes++;
                    combo = 0;
                    showJudgment("Miss");
                    notes.remove(i);
                } else if (!note.isHit) {
                    activeNotes++;
                }
            }

            int remainingNotes = totalGameNotes - spawnedNotes + activeNotes;
            updateInfoPanel(score, combo, maxCombo, timeLeft, remainingNotes, totalGameNotes);

            if (elapsedTime > GAME_DURATION_SECONDS * 1000 || (spawnedNotes >= totalGameNotes && notes.isEmpty())) {
                endGame();
            }

            repaint();
        }

        private void spawnNote() {
            int laneWidth = 1000 / LANES;
            int lane = random.nextInt(LANES);
            Note note = new Note(
                lane * laneWidth + 15,
                -70,
                laneWidth - 30,
                60,
                LANE_COLORS[lane],
                lane
            );
            notes.add(note);
            spawnedNotes++;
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
                        score += 100 + combo * 15;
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
                        score += 50 + combo * 8;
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
