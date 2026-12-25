package cn.edu.whut.sept.zuul;

/**
 * help 命令处理器：打印游戏帮助信息和可用命令列表。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class HelpCommand implements CommandHandler
{
    /**
     * 展示帮助信息，不会退出游戏。
     * @param command 命令对象（本命令未使用第二个词）
     * @param game    游戏主控
     * @return 固定返回 false，表示不退出游戏
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        game.printHelp();
        return false;
    }
}
