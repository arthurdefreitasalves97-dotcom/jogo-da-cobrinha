import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {

    final int TILE_SIZE = 25;
    final int WIDTH = 600;
    final int HEIGHT = 600;

    ArrayList<Point> snake = new ArrayList<>();
    Point food;

    int dx = 1;
    int dy = 0;

    Timer timer;
    Random random = new Random();

    public SnakeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        snake.add(new Point(5, 5));
        spawnFood();

        timer = new Timer(100, this);
        timer.start();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        if (dy == 0) { dx = 0; dy = -1; }
                        break;
                    case KeyEvent.VK_DOWN:
                        if (dy == 0) { dx = 0; dy = 1; }
                        break;
                    case KeyEvent.VK_LEFT:
                        if (dx == 0) { dx = -1; dy = 0; }
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (dx == 0) { dx = 1; dy = 0; }
                        break;
                }
            }
        });

        setFocusable(true);
    }

    void spawnFood() {
        food = new Point(
                random.nextInt(WIDTH / TILE_SIZE),
                random.nextInt(HEIGHT / TILE_SIZE)
        );
    }

    public void actionPerformed(ActionEvent e) {

        Point head = new Point(
                snake.get(0).x + dx,
                snake.get(0).y + dy
        );

        if (head.x < 0 || head.y < 0 ||
            head.x >= WIDTH / TILE_SIZE ||
            head.y >= HEIGHT / TILE_SIZE ||
            snake.contains(head)) {

            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over!");
            return;
        }

        snake.add(0, head);

        if (head.equals(food)) {
            spawnFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        g.fillOval(
                food.x * TILE_SIZE,
                food.y * TILE_SIZE,
                TILE_SIZE,
                TILE_SIZE
        );

        g.setColor(Color.GREEN);

        for (Point p : snake) {
            g.fillRect(
                    p.x * TILE_SIZE,
                    p.y * TILE_SIZE,
                    TILE_SIZE,
                    TILE_SIZE
            );
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Jogo da Cobrinha");

        SnakeGame game = new SnakeGame();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
