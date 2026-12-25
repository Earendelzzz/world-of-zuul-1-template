package cn.edu.whut.sept.zuul;

/**
 * take 命令处理器：将当前房间内的指定物品拾取到玩家背包。
 * 超过负重上限时拾取失败并给出提示。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class TakeCommand implements CommandHandler
{
    /**
     * 执行拾取。
     * @param command 命令对象，第二个词为物品名称
     * @param game    游戏主控
     * @return 固定返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();
        String itemName = command.getSecondWord();
        Item item = room.getItem(itemName);

        if(item == null) {
            System.out.println("这里没有这个物品。");
            return false;
        }
        if(!player.pickup(item)) {
            System.out.println("背包超重，拿不动 " + item.getName() + "！");
            return false;
        }
        room.removeItem(item.getName());
        System.out.println("已拾取：" + item.getDetails());
        return false;
    }
}
