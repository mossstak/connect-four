public class App {
    public static void main(String[] args) throws Exception {
        Grid grid = new Grid(6, 7);
        Game game = new Game(grid, 4, 10);
        game.play();
    }
}
