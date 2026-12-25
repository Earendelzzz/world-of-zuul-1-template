package cn.edu.whut.sept.zuul;

/**
 * 表示游戏中的一件物品。物品具有名称、描述、重量，以及可选的体力恢复值；
 * 恢复值大于 0 的物品视为食物，可通过 eat 命令食用以补充体力。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Item
{
    /** 物品名称，用于在命令中指定 */
    private String name;
    /** 物品描述 */
    private String description;
    /** 物品重量，计入背包负重 */
    private double weight;
    /** 食用后恢复的体力值；普通物品为 0 */
    private double restoreEnergy;

    /**
     * 构造一件物品。
     * @param name 物品名称
     * @param description 物品描述
     * @param weight 物品重量
     * @param restoreEnergy 食用恢复的体力值，普通物品传 0
     */
    public Item(String name, String description, double weight, double restoreEnergy)
    {
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.restoreEnergy = restoreEnergy;
    }

    /**
     * 获取物品名称。
     * @return 物品名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取物品描述。
     * @return 物品描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 获取物品重量。
     * @return 物品重量
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * 获取食用恢复的体力值。
     * @return 恢复体力值，普通物品为 0
     */
    public double getRestoreEnergy()
    {
        return restoreEnergy;
    }

    /**
     * 判断该物品是否为食物。
     * @return 恢复体力值大于 0 时返回 true
     */
    public boolean isFood()
    {
        return restoreEnergy > 0;
    }

    /**
     * 生成物品的简要描述字符串，含名称、重量和是否为食物。
     * @return 物品详情字符串
     */
    public String getDetails()
    {
        String food = isFood() ? " (食物，恢复 " + restoreEnergy + " 体力)" : "";
        return name + " - " + description + "，重量 " + weight + food;
    }
}
