package cn.edu.whut.sept.zuul;

import java.util.HashMap;

/**
 * 表示玩家，保存姓名、当前所在房间、随身背包、负重上限以及体力值。
 * 负责物品的拾取/丢弃/食用，以及体力的消耗与恢复。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Player
{
    /** 玩家姓名 */
    private String name;
    /** 当前所在房间 */
    private Room currentRoom;
    /** 背包装备：物品名称到物品对象的映射 */
    private HashMap<String, Item> inventory;
    /** 负重上限 */
    private double maxWeight;
    /** 当前背包总重量 */
    private double currentWeight;
    /** 当前体力 */
    private double energy;
    /** 体力上限 */
    private double maxEnergy;

    /**
     * 构造玩家。
     * @param name 玩家姓名
     * @param startRoom 初始所在房间
     * @param maxWeight 负重上限
     * @param maxEnergy 体力上限，初始体力等于该值
     */
    public Player(String name, Room startRoom, double maxWeight, double maxEnergy)
    {
        this.name = name;
        this.currentRoom = startRoom;
        this.maxWeight = maxWeight;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.currentWeight = 0;
        this.inventory = new HashMap<>();
    }

    /**
     * 获取当前所在房间。
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置当前所在房间。
     * @param room 新的房间
     */
    public void setCurrentRoom(Room room)
    {
        this.currentRoom = room;
    }

    /**
     * 获取背包全部物品。
     * @return 物品集合
     */
    public java.util.Collection<Item> getInventory()
    {
        return inventory.values();
    }

    /**
     * 获取背包中指定名称的物品。
     * @param name 物品名称
     * @return 对应物品；不存在时返回 null
     */
    public Item getItem(String name)
    {
        return inventory.get(name);
    }

    /**
     * 获取当前背包总重量。
     * @return 当前重量
     */
    public double getCurrentWeight()
    {
        return currentWeight;
    }

    /**
     * 获取负重上限。
     * @return 负重上限
     */
    public double getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 获取当前体力。
     * @return 当前体力
     */
    public double getEnergy()
    {
        return energy;
    }

    /**
     * 获取体力上限。
     * @return 体力上限
     */
    public double getMaxEnergy()
    {
        return maxEnergy;
    }

    /**
     * 判断背包是否还能装下指定物品。
     * @param item 待判断物品
     * @return 未超过负重上限时返回 true
     */
    public boolean canCarry(Item item)
    {
        return currentWeight + item.getWeight() <= maxWeight;
    }

    /**
     * 将物品拾取进背包。
     * @param item 待拾取物品
     * @return 拾取成功返回 true；超过负重上限返回 false
     */
    public boolean pickup(Item item)
    {
        if(!canCarry(item)) {
            return false;
        }
        inventory.put(item.getName(), item);
        currentWeight += item.getWeight();
        return true;
    }

    /**
     * 从背包丢弃指定物品。
     * @param name 物品名称
     * @return 被丢弃的物品；不存在时返回 null
     */
    public Item drop(String name)
    {
        Item item = inventory.remove(name);
        if(item != null) {
            currentWeight -= item.getWeight();
        }
        return item;
    }

    /**
     * 食用食物恢复体力，恢复后不超过体力上限。
     * @param food 待食用的食物
     * @return 实际恢复的体力值
     */
    public double eat(Item food)
    {
        double restore = food.getRestoreEnergy();
        double before = energy;
        energy = Math.min(maxEnergy, energy + restore);
        return energy - before;
    }

    /**
     * 消耗体力（通常在移动时调用）。
     * @param amount 消耗的体力值
     * @return 消耗后体力仍大于 0 返回 true，否则返回 false
     */
    public boolean consumeEnergy(double amount)
    {
        energy -= amount;
        return energy > 0;
    }

    /**
     * 判断玩家是否仍有体力（未失败）。
     * @return 体力大于 0 返回 true
     */
    public boolean isAlive()
    {
        return energy > 0;
    }
}
