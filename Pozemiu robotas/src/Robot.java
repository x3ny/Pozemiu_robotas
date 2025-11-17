import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Robot implements KeyListener {
    private int robotX;
    private int robotY;
    private int keysCollected = 0;

    private Map map;


    public Robot(int robotX, int robotY, Map map) {
        this.robotX = robotX;
        this.robotY = robotY;
        this.map = map;
    }

    public void moveLeft() throws InterruptedException {
        int nextX = robotX-1;
        int nextY = robotY;
        keyCollected();

        if(!map.isWall(nextY,nextX) && !map.isDoor(nextY,nextX)){
            robotX--;
        }
        else if(map.isDoor(nextY,nextX) && keysCollected > 0){

            robotX--;
            keysCollected--;
            map.getMap()[robotY][robotX] = 0;
        }

        if(map.isTrap(nextY,nextX)){
            System.out.println("You stepped on a trap , game over !");
            System.exit(0);

        }
        if(map.isExit(nextY,nextX)){
            System.out.println("Congratulations! You found the exit and won the game!");
            System.exit(0);
        }


        else{
            //
        }

        updateFog();


    }

    public void moveRight() throws InterruptedException {
        int nextX = robotX+1;
        int nextY = robotY;
        keyCollected();

        if(!map.isWall(nextY,nextX) && !map.isDoor(nextY,nextX)){
              robotX++;
        }
        else if(map.isDoor(nextY,nextX) && keysCollected > 0){

            robotX++;
            keysCollected--;
            map.getMap()[robotY][robotX] = 0;
        }
        else {
            //
        }
        if(map.isTrap(nextY,nextX)){
            System.out.println("You stepped on a trap , game over !");
            System.exit(0);

        }

        if(map.isExit(nextY,nextX)){
            System.out.println("Congratulations! You found the exit and won the game!");
            System.exit(0);
        }

        updateFog();



    }

    public void moveUp() throws InterruptedException {
        int nextX = robotX;
        int nextY = robotY-1;
        keyCollected();

        if(!map.isWall(nextY,nextX) && !map.isDoor(nextY,nextX)){
            robotY--;
        }
        else if(map.isDoor(nextY,nextX) && keysCollected > 0){

            robotY--;
            keysCollected--;
            map.getMap()[robotY][robotX] = 0;
        }

        else{
            //
        }
        if(map.isTrap(nextY,nextX)){
            System.out.println("You stepped on a trap , game over !");
            System.exit(0);

        }
        if(map.isExit(nextY,nextX)){
            System.out.println("Congratulations! You found the exit and won the game!");
            System.exit(0);
        }

        updateFog();


    }

    public void moveDown() throws InterruptedException {
        int nextX = robotX;
        int nextY = robotY+1;
        keyCollected();

        if(!map.isWall(nextY,nextX) &&  !map.isDoor(nextY,nextX)){
            robotY++;
        }
        else if(map.isDoor(nextY,nextX) && keysCollected > 0){

            robotY++;
            keysCollected--;
            map.getMap()[robotY][robotX] = 0;
        }
        else{
           //
        }
        if(map.isTrap(nextY,nextX)){
            System.out.println("You stepped on a trap , game over !");
            System.exit(0);

        }

        if(map.isExit(nextY,nextX)){
            System.out.println("Congratulations! You found the exit and won the game!");
            System.exit(0);
        }

        updateFog();


    }

    public void keyCollected(){
        if(map.isKey(robotY,robotX)){
            keysCollected++;
            map.getMap()[robotY][robotX] = 0;

        }
    }


    public void updateFog(){
        int radius = 1;
        map.resetVisibility();

        for (int y = robotY - radius; y <= robotY + radius; y++) {
            for (int x = robotX - radius; x <= robotX + radius; x++) {

                if (x >= 0 && y >= 0 && y < map.getHeight() && x < map.getWidth()) {
                    map.reveal(y, x);
                }
            }
        }
    }

    public int getX() {
        return robotX;
    }

    public int getY() {
        return robotY;
    }


    @Override
    public void keyTyped(KeyEvent e) {

    }


    @Override
    public void keyPressed(KeyEvent e) {
        int newRobotX = robotX;
        int newRobotY = robotY;

        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_UP) {
            try {
                this.moveUp();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        } else if (keyCode == KeyEvent.VK_DOWN) {

            try {
                this.moveDown();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        } else if (keyCode == KeyEvent.VK_LEFT) {

            try {
                this.moveLeft();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        } else if (keyCode == KeyEvent.VK_RIGHT) {

            try {
                this.moveRight();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }


}
