package cn.edu.whut.sept.zuul;

/**
 * drop 命令处理器：将玩家背包中的指定物品丢弃到当前房间。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class DropCommand implements CommandHandler
{
    /**
     * 执行丢弃。
     * @param command 命令对象，第二个词为物品名称
     * @param game    游戏主控
     * @return 固定返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();
        String itemName = command.getSecondWord();
        Item item = player.drop(itemName);

        if(item == null) {
            System.out.println("你身上没有这个物品。");
            return false;
        }
        room.addItem(item);
        System.out.println("已丢弃：" + item.getName());
        return false;
    }
}
