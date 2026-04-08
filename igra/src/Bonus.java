import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

// Класс бонуса
class Bonus extends JPanel {
    String type;  // Тип бонуса (например, "life" или "shield")
    int x, y;     // Координаты бонуса

    public Bonus(int x, int y, String type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }
}
