package cn.edu.whut.sept.zuul;

/**
 * eat 命令处理器：食用背包中的食物以恢复体力，食物吃完后从背包移除。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class EatCommand implements CommandHandler
{
    /**
     * 执行进食。
     * @param command 命令对象，第二个词为食物名称
     * @param game    游戏主控
     * @return 固定返回 false
     */
    @Override
    public boolean execute(Command command, Game game)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Eat what?");
            return false;
        }

        Player player = game.getPlayer();
        String foodName = command.getSecondWord();
        Item food = player.getItem(foodName);

        if(food == null) {
            System.out.println("你身上没有这个物品。");
            return false;
        }
        if(!food.isFood()) {
            System.out.println(food.getName() + " 不能吃。");
            return false;
        }

        double restored = player.eat(food);
        player.drop(food.getName());
        System.out.println("你吃下了 " + food.getName() + "，恢复 " + restored + " 点体力。");
        return false;
    }
}
