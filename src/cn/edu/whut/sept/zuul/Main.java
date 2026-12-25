package cn.edu.whut.sept.zuul;

/**
 * 程序入口类。创建游戏对象并启动游戏主循环。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Main {

    /**
     * 程序主方法，启动 World of Zuul 游戏。
     * @param args 命令行参数，本游戏未使用
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
