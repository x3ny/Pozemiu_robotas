import javax.swing.*;

public class GameRenderer extends JPanel {
    private Map map;
    private Robot robot;

    public GameRenderer(Map map, Robot robot){
        this.map = map;
        this.robot = robot;

    }

    public void render(){

        for(int i=0; i<map.getHeight(); i++){

            for(int j=0; j<map.getWidth(); j++) {

                    if(!map.isVisible(i,j)){
                        System.out.print("-");
                        continue;
                    }

                    if(map.isWall(i, j)){
                        System.out.print("X"); //Sienos
                    }
                    else if(j == robot.getX() && i == robot.getY()){
                        System.out.print("R"); //Robotas
                    }
                    else if(map.isDoor(i, j)){
                        System.out.print("D"); //Durys
                    }
                    else if(map.isKey(i, j)){
                        System.out.print("K"); //Raktai
                    }
                    else if(map.isTrap(i, j)){
                        System.out.print("!"); //Spastai
                    }
                    else if(map.isExit(i, j)){
                        System.out.print("E"); //Isejimas
                    }
                    else {
                        System.out.print("-");
                    }

            }

            System.out.println();

        }
        System.out.println();

    }

    }



