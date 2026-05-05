public class Puissance4Grid {
    private int[][] grid; //une grile de puissance 4 fait du 7 sur 7
    private int[]  heightOfColumns;


    public Puissance4Grid() {
        this.grid = new int[7][7];;
        this.heightOfColumns = new int[7];
    }

    public int[][] getGrid() {
        return grid;
    }

    public void showGrid(){
        for(int row=0;row<grid.length;row++){
            for(int col=0;col<grid[row].length;col++){
                System.out.print(grid[row][col]+" ");
            }
            System.out.println();
        }
    }


    public void play(int player , int column){
        grid[6 - heightOfColumns[column]][column] = player;
        heightOfColumns[column]++;
    }

    public boolean checkVictory(){
        return horizontalVictory() || verticalVictory();
    }
    public boolean horizontalVictory(){
        int ALaSuite = 0;
        int joueur = 0;
        for(int line = 0; line < 7; line++){ // Je hard code que ça soit des grilles 7 x 7 comme dans le jeu classique
            for (int column = 0 ;  column < 7; column++){
                if (grid[line][column] == joueur && joueur != 0){
                    if (ALaSuite == 3 ) return true;
                    else ALaSuite++;
                }
                else{
                    ALaSuite = 1;
                    joueur =  grid[line][column];
                }
            }
        }
        return false;
    }

    public boolean verticalVictory(){
        int ALaSuite = 0;
        int joueur = 0;
        for(int column = 0; column < 7; column++){ // Je hard code que ça soit des grilles 7 x 7 comme dans le jeu classique
            for (int line = 0 ;  line < 7; line++){
                if (grid[line][column] == joueur && joueur != 0){
                    if (ALaSuite == 3 ) return true;
                    else ALaSuite++;
                }
                else{
                    ALaSuite = 1;
                    joueur =  grid[line][column];
                }
            }
        }
        return false;
    }

}
