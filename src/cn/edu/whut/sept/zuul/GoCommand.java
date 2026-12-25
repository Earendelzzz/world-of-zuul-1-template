package cn.edu.whut.sept.zuul;

/**
 * go 命令处理器：按指定方向在房间之间移动。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class GoCommand implements CommandHandler
{
    /**
     * 执行移动，不会退出游戏。
     * @param command 命令对象，第二个词为目标方向
     * @param game    游戏主控
     * @return 固定返回 false，表示不退出游戏
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        game.goRoom(command);
        return false;
    }
}
