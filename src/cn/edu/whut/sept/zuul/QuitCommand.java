package cn.edu.whut.sept.zuul;

/**
 * quit 命令处理器：请求退出游戏。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class QuitCommand implements CommandHandler
{
    /**
     * 校验退出意图，返回是否结束游戏。
     * @param command 命令对象，第二个词存在时视为退出指令不明确
     * @param game    游戏主控
     * @return 确认退出时返回 true，否则返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        return game.quit(command);
    }
}
