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
    private int numguess = 0;
    private ArrayList<Color> answers;
    
    ArrayList<tile> tiles = new ArrayList<tile>();
   

    public Memory() {


        //ArrayList<Color> 
        this.answers = setAnswer();

      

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
s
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


    int x = 100;
      for (Color color : this.answers){

        //setting x placement from x=100 to x=850
        

         //tile atile =
          new tile(g, x, color);
        //tiles.add(atile);


         x += 250;


      }



            }


 // -------------------------------------------------------------------------------------------------------------------------            

      



    public void mouseDragged(MouseEvent event) {

    }

    public void mouseMoved(MouseEvent event) {
       
    }

    public void mouseClicked(MouseEvent event) {
        Color colorguess = null;
        numguess ++;

        this.xClick = event.getX();

        if (xClick >= 100 && xClick <= 250){
            colorguess = Color.RED;
        }
        else if (xClick >= 350 && xClick <= (350 + 150)){
            colorguess = Color.BLUE;
        }

        else if (xClick >= 600 && xClick <= (600 + 150)){
            colorguess = Color.YELLOW;
        }
        else if (xClick >= 850 && xClick <= (850 + 150)){
            colorguess = Color.PINK;
        }


        if (answers.get(numguess).equals(colorguess)){
            score++;
        }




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