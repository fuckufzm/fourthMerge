import core.game;

import java.io.IOException;

public class App {
    static game game =new game();
    public static void main(String[] args) {
        //主体函数
        try {
            game.gameStart();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
