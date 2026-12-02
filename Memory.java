
//import java.util.Random;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Memory extends JPanel implements MouseListener {
    private int score;
    private int xClick = -11;
    private int yClick = -11;
    
   

    public Memory() {
        JFrame myFrame = new JFrame();
        myFrame.setSize(400, 1000);
        myFrame.add(this);
        myFrame.setVisible(true);
      
       


        addMouseListener(this);
    }       
    
    public ArrayList<String> setAnswer(){
        Random ran = new Random();
        ArrayList<String> answer = new ArrayList<>();
        ArrayList<String> colors = new ArrayList<>(List.of("red", "blue", "yellow", "purple"));

        for(int x = 0; x < 4; x++){
            int a = ran.nextInt(4) + 1;
            answer.add(colors.get(a));
        }
        return answer;

    }
        public void paintComponent (Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(10.0f));
        // fill three cirles well spaced
        g.fillRect(100, 100, 150, 150); //1
        g.fillRect(350, 100, 150, 150);
        g.fillRect(600, 100, 150, 150);
        g.fillRect(850, 100, 150, 150);

        // posible colors
        g.setColor("pink");
        g.fillRect(100, 400, 150, 150); //1
        g.fillRect(350, 400, 150, 150);
        g.fillRect(600, 400, 150, 150);
        g.fillRect(850, 400, 150, 150);
        // conditionals that determine whether to fill a filloval
        }
    
       


    public void mouseDragged(MouseEvent event) {

    }

    public void mouseMoved(MouseEvent event) {
       
    }

    public void mouseClicked(MouseEvent event) {
        this.xClick = event.getX();
        this.yClick = event.getY();


    }

    public void mouseReleased(MouseEvent event) {
    }

    public void mousePressed(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }
}

