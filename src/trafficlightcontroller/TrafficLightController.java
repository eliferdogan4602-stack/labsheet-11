
package trafficlightcontroller;

import java.awt.*;
import javax.swing.Timer;

import javax.swing.*;

public class TrafficLightController extends JPanel {
    private int activeLight=0;
    private int seconds=0;
     Timer timer;
    public TrafficLightController(){
        setPreferredSize(new Dimension(240,380));
        setBackground(new Color(235,235,235));
        timer=new Timer(1000,e->  { 
            seconds++;
            if(activeLight==0&&seconds>=10){
                activeLight=1;
                seconds=0;
                repaint();
            }else if(activeLight==1&&seconds>=3){
                activeLight=2;
                seconds=0;
                repaint();
            }else if(activeLight==2&&seconds>=7){
                activeLight=0;
                seconds=0;
             }   repaint();
           }); timer.setInitialDelay(1000);
             timer.start();
       
    } public void restart(){
        activeLight=0;
        seconds=0;
        timer.stop();
        timer.start();
        repaint();
    }@Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(45,45,45));
        g2.fillRoundRect(70, 30,100, 310, 25, 25);
        g2.setColor(activeLight==0?Color.RED:new Color(90,30,30));
        g2.fillOval(85, 50, 70,70);
        g2.setColor(activeLight==1?Color.YELLOW:new Color(95,90,30));
        g2.fillOval(85, 150, 70, 70);
        g2.setColor(activeLight==2?Color.GREEN:new Color(30,85,35));
        g2.fillOval(85, 250, 70, 70);
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("Arial",Font.BOLD,18));
        g2.drawString("Seconds:"+seconds+"s",62,375);
    }

    public static void main(String[] args) {
        JFrame frame=new JFrame("Traffic Light Controller");
        frame.setLayout(new BorderLayout());
       TrafficLightController lightPanel=new TrafficLightController();
       JButton button=new JButton("restart");
       button.addActionListener(e -> lightPanel.restart());
       frame.add(lightPanel,BorderLayout.CENTER);
       frame.add(button,BorderLayout.SOUTH);
       frame.pack();
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setLocationRelativeTo(null);
       frame.setResizable(false);
       frame.setVisible(true);
    }
    
}
