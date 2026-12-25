package cn.edu.whut.sept.zuul;

/**
 * look 命令处理器：重新查看当前房间的完整描述与房间内物品。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class LookCommand implements CommandHandler
{
    /**
     * 打印当前房间描述，不会退出游戏。
     * @param command 命令对象（本命令未使用第二个词）
     * @param game    游戏主控
     * @return 固定返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        System.out.println(game.getPlayer().getCurrentRoom().getLongDescription());
        return false;
    }
}
