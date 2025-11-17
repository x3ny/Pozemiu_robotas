public class Map {
    private int height;
    private int width;

    //Siena - 1 , Raktai - 2, durys - 3, Spastai - 4 , Isejimas - 5;

    private int [][] map = {
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,1,0,2,0,0,0,0,0,1,4,0,0,2,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,1,0,0,0,0,1,0,0,1,0,0,1,0,0,0,0,1,1,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,1,0,0,1,0,0,0,0,0,1,2,0,0,4,0,0,1},
            {1,1,3,1,1,1,0,0,0,1,0,0,3,0,0,1,0,0,3,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,2,0,1,0,0,1,0,0,0,0,0,1,0,0,4,0,0,0,1},
            {1,3,1,1,1,1,3,1,1,1,1,0,1,1,1,1,1,0,1,0,4,0,1,1,0,1},
            {1,0,0,0,4,0,0,0,0,0,1,0,2,0,0,0,0,0,1,0,0,0,1,1,3,1},
            {1,0,1,1,1,0,1,1,1,0,1,0,4,0,1,1,1,0,1,0,0,0,3,0,0,5},
            {5,0,1,0,1,0,0,0,1,3,1,0,0,0,1,0,0,0,3,2,0,4,1,0,0,1},
            {1,0,1,0,1,1,2,4,0,0,0,0,0,0,1,0,1,1,1,0,0,0,1,0,0,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,0,1},

    };

    private boolean [][] visibleMap;

    public Map() {
        this.height = map.length;
        this.width = map[0].length;
        this.visibleMap = new boolean[height][width];
    }
    public boolean isVisible(int y, int x){
        return visibleMap[y][x];
    }
    public void reveal(int y, int x){
        visibleMap[y][x] = true;
    }

    public void resetVisibility(){
        for(int y = 0; y < visibleMap.length; y++){
            for(int x = 0; x < visibleMap[y].length; x++){
                visibleMap[y][x] = false;
            }
        }
    }

    public int getHeight(){
        return map.length;
    }

    public int getWidth(){
        return map[0].length;
    }

    public boolean isEmpty(int x, int y){
        return map[x][y] == 0;
    }

    public boolean isWall(int x, int y){
        return map[x][y] == 1;
    }

    public boolean isKey(int x, int y){
        return map[x][y] == 2;
    }

    public boolean isDoor(int x, int y){
        return map[x][y] == 3;
    }

    public boolean isTrap(int x, int y){
        return map[x][y] == 4;
    }

    public boolean isExit(int x, int y){
        return map[x][y] == 5;
    }

    public int[][] getMap(){
        return map;
    }
}
