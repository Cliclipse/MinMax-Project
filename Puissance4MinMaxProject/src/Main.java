//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Puissance4Grid grid = new Puissance4Grid();

        grid.play(1  , 0);
        grid.play(-1 , 0);
        grid.showGrid();
        System.out.println(grid.checkVictory());

        grid.play(1 , 1);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());

        grid.play(1 , 1);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());


        grid.play(1 , 1);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());


        grid.play(1 , 1);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());

        grid.play(1 , 2);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());

        grid.play(1 , 3);
        grid.play(-1 , 5);
        grid.showGrid();
        System.out.println(grid.checkVictory());

    }
}