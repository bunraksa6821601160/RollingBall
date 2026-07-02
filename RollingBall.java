package Lib;

import java.awt.*;
import javax.swing.*;

public class RollingBall extends JPanel{
    public void paintComponent(Graphics g){
        g.setColor(Color.BLACK);
        g.drawOval(100,90,100,100);
        g.fillArc(100, 90, 100, 100, 0, 180);
    }
}

