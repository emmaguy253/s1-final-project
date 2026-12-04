
//import java.util.Random;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Memory extends JPanel implements MouseListener {
    //private int score;
    private int xClick = -11;
    private int yClick = -11;
    
    ArrayList<tile> tiles = new ArrayList<tile>();
   

    public Memory() {

        //this.score = score;
        initializeTiles();



        JFrame myFrame = new JFrame();
        myFrame.setSize(400, 1000);
        myFrame.add(this);
        myFrame.setVisible(true);
        addMouseListener(this);
        

    }       
    
    // -------------------------------------------------------------------------------------------------------------------------
     public ArrayList<Color> setAnswer(){
        Random ran = new Random();
        ArrayList<Color> answer = new ArrayList<>();
        ArrayList<Color> colors = new ArrayList<>(List.of(Color.RED, Color.BLUE, Color.YELLOW, Color.PINK));

        for(int x = 0; x < 4; x++){
            int a = ran.nextInt(colors.size());
            answer.add(colors.get(a));
        }


        return answer;

    }

 // -------------------------------------------------------------------------------------------------------------------------

        public void paintComponent (Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(10.0f));
        
             g.setColor(Color.RED);
        g.fillRect(100, 400, 150, 150); //1
        g.setColor(Color.BLUE);
        g.fillRect(350, 400, 150, 150);
        g.setColor(Color.YELLOW);
        g.fillRect(600, 400, 150, 150);
        g.setColor(Color.PINK);
        g.fillRect(850, 400, 150, 150);


        // set up the game instructions
        g.setColor(Color.BLACK);
        g.drawString("look carefully at the sequence of colors, then select the colors in order to earn a point!", 50, 50);

            }


 // -------------------------------------------------------------------------------------------------------------------------            

        public void initializeTiles() {
      
      for (Color color : this.setAnswer()){

        //setting x placement from x=100 to x=850
        int x = 100;

         tile atile = new tile(x, color);
        tiles.add(atile);


         x += 250;


      }
    }
   

        // posible colors
        
       
    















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

