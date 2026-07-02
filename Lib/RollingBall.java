package Lib;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RollingBall extends JPanel implements ActionListener{
    int x = 100, y = 90;
    int arcS = 0;
    
    public RollingBall(){
        Timer timer = new Timer(50, this);
        timer.start();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.drawOval(x, y,100,100);
        g.fillArc(x, y, 100, 100, arcS, 180);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        x -= 10;
        arcS += 10;

        if(x == -100)
            x = 300;

        if(arcS == 360)
            arcS = 0;

        repaint();
        
        
    }
}

