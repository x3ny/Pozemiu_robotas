import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Main extends JFrame{

    public static void main(String[] args) throws InterruptedException {

        boolean gameOver = false;


        Map zemelapis = new Map();

        Robot robotas = new Robot(1,2,zemelapis);

        GameRenderer gameRenderer = new GameRenderer(zemelapis,robotas);


        JFrame frame = new JFrame("Robot Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,600);
        frame.setFocusable(true);



        frame.addKeyListener(robotas);
        frame.add(gameRenderer);
        frame.setVisible(true);

        robotas.updateFog();

        while (!gameOver){
            gameRenderer.render();
            Thread.sleep(800);

        }



    }
}