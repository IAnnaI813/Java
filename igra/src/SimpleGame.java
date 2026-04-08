import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;
public class SimpleGame extends JPanel implements ActionListener, KeyListener {
    private int playerX = 175;
    private int playerY = 480;
    private int playerSpeed = 15;
    private ArrayList<Integer> enemyX = new ArrayList<>();
    private ArrayList<Integer> enemyY = new ArrayList<>();
    private int enemySpeed = 20;
    private ArrayList<Bonus> bonuses = new ArrayList<>();
    private int bonusSpeed = 20;
    private Timer timer;
    private boolean gameOver = false;
    private int lives = 3;
    private boolean shieldActive = false;
    private long shieldDuration = 50;
    private long shieldStartTime = 0;
    private int score = 0;
    public SimpleGame() {
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(100, this);
        timer.start();}
    public static void main(String[] args) {
        JFrame frame = new JFrame("Веселый космос");
        SimpleGame game = new SimpleGame();
        frame.add(game);
        frame.setSize(450, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);}
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.PINK);
        g.fillRect(0, 0, 450, 650);
        g.setColor(Color.white);
        g.fillRect(playerX, playerY, 50, 50);
        for (int i = 0; i < enemyX.size(); i++) {
            g.setColor(Color.RED);
            g.fillOval(enemyX.get(i), enemyY.get(i), 20, 20);}
        for (Bonus b : bonuses) {
            if (b.type.equals("life")) {
                g.setColor(Color.GREEN);
            } else if (b.type.equals("shield")) {
                g.setColor(Color.BLUE);}
            g.fillOval(b.x, b.y, 20, 20);}
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Счет: " + score, 10, 30);
        g.drawString("Жизни: " + lives, 320, 30);
        if (shieldActive) {
            g.setColor(Color.CYAN);
            g.drawString("ЩИТ АКТИВЕН", 130, 550);}
        if (gameOver) {
            g.setFont(new Font("Arial", Font.PLAIN, 40));
            g.drawString("Конец игры", 120, 300);
            timer.stop();}
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            moveBonuses();
            for (int i = 0; i < enemyX.size(); i++) {
                enemyY.set(i, enemyY.get(i) + enemySpeed);
                if (enemyY.get(i) >= 600) {
                    enemyX.remove(i);
                    enemyY.remove(i);
                    score++;}
            }
            repaint();
            if (enemyX.isEmpty()) {
                spawnEnemyOrBonusInRows();}
            checkCollisions();}
    }
    public void spawnEnemyOrBonusInRows() {
        Random rand = new Random();
        int numRows = rand.nextInt(3) + 1;
        for (int row = 0; row < numRows; row++) {
            int numEntities = rand.nextInt(5) + 1;
            for (int i = 0; i < numEntities; i++) {
                int x = rand.nextInt(350);
                int y = row * 80;
                if (rand.nextDouble() < 0.05) {
                    String bonusType = rand.nextBoolean() ? "life" : "shield";
                    bonuses.add(new Bonus(x, y, bonusType));
                } else {
                    enemyX.add(x);
                    enemyY.add(y);}
            }
        }
    }
    public void moveBonuses() {
        for (int i = 0; i < bonuses.size(); i++) {
            bonuses.get(i).y += bonusSpeed;
            if (bonuses.get(i).y >= 600) {
                bonuses.remove(i--);}
        }
    }
    public void checkCollisions() {
        Rectangle playerBounds = new Rectangle(playerX, playerY, 50, 50);
        for (int i = 0; i < enemyX.size(); i++) {
            Rectangle enemyBounds = new Rectangle(enemyX.get(i), enemyY.get(i), 20, 20);
            if (playerBounds.intersects(enemyBounds)) {
                if (!shieldActive) {
                    lives--;
                    if (lives <= 0) {
                        gameOver = true;}
                }
                enemyX.remove(i);
                enemyY.remove(i);
                break;}
        }
        for (int i = 0; i < bonuses.size(); i++) {
            Rectangle bonusBounds = new Rectangle(bonuses.get(i).x, bonuses.get(i).y, 20, 20);
            if (playerBounds.intersects(bonusBounds)) {
                if (bonuses.get(i).type.equals("life")) {
                    lives++;}
                else if (bonuses.get(i).type.equals("shield")) {
                    activateShield();}
                bonuses.remove(i--);}
        }
    }
    public void activateShield() {
        shieldActive = true;
        shieldStartTime = System.currentTimeMillis();}
    public void updateShieldStatus() {
        if (shieldActive && System.currentTimeMillis() - shieldStartTime > shieldDuration) {
            shieldActive = false;}
    }
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (!gameOver) {
            if (key == KeyEvent.VK_LEFT && playerX > 0) {
                playerX -= playerSpeed;}
            if (key == KeyEvent.VK_RIGHT && playerX < 350) {
                playerX += playerSpeed;}
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {}
}
