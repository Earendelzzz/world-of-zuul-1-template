package cn.edu.whut.sept.zuul;

/**
 * 命令处理器接口（命令模式）。
 * 每个具体命令实现该接口，封装自己的执行逻辑；游戏主控通过命令注册表
 * 查找对应处理器并调用，不再使用一长串 if-else 进行分派。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public interface CommandHandler
{
    /**
     * 执行该命令。
     * @param command 待处理的命令对象，含命令词与第二个词
     * @param game    游戏主控，提供房间状态与帮助等能力
     * @return 若该命令请求退出游戏则返回 true，否则返回 false
     */
    boolean execute(Command command, Game game);
}
