package cn.edu.whut.sept.zuul;

import java.util.Collection;

/**
 * items 命令处理器：打印当前房间物品、玩家随身背包及重量，以及当前体力。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class ItemsCommand implements CommandHandler
{
    /**
     * 展示物品与状态信息，不会退出游戏。
     * @param command 命令对象（本命令未使用第二个词）
     * @param game    游戏主控
     * @return 固定返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();

        System.out.println("--- 房间物品 ---");
        if(!room.hasItems()) {
            System.out.println("（无）");
        } else {
            for(Item item : room.getItems()) {
                System.out.println("  - " + item.getDetails());
            }
        }

        System.out.println("--- 随身背包（重量 " + player.getCurrentWeight() + " / " + player.getMaxWeight() + "）---");
        Collection<Item> inventory = player.getInventory();
        if(inventory.isEmpty()) {
            System.out.println("（空）");
        } else {
            for(Item item : inventory) {
                System.out.println("  - " + item.getDetails());
            }
        }

        System.out.println("体力：" + player.getEnergy() + " / " + player.getMaxEnergy());
        return false;
    }
}
