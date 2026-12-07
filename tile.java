import java.awt.*;


public class tile {

    private int x;
    private Color answer;
    
    
        public tile(Graphics g, int x, Color answer) {
        this.x = x;
        this.answer = answer;
        draw(g);


    }

            public void waitABeat(int ms){
        try {
            Thread.sleep(ms); //milliseconds
        } catch(Exception e){
        
        }
    }

    


     public void draw (Graphics g){
         
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(10.0f));
        g.setColor(answer);
        g.fillRect(x, 100, 150, 150); 

        waitABeat(100);
         g.setColor(Color.BLACK);
        g.fillRect(x, 100, 150, 150); 



    
     }

    
}
