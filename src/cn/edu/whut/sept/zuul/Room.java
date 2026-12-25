package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 表示迷宫中的一个房间，保存房间描述、各方向出口对应的相邻房间，以及房间内的物品。
 * 房间之间通过出口映射互相引用，构成游戏地图。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述 */
    private String description;
    /** 方向到相邻房间的映射，例如 "east" -> 东侧房间 */
    private HashMap<String, Room> exits;
    /** 物品名称到物品对象的映射 */
    private HashMap<String, Item> items;

    /**
     * 创建一个指定描述的房间，出口和物品映射初始化为空。
     * @param description 房间描述文字
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
        items = new HashMap<>();
    }

    /**
     * 为当前房间在指定方向上设置出口，连接到相邻房间。
     * @param direction 出口方向，如 north、south、east、west
     * @param neighbor 该方向上相邻的房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 向房间内添加一件物品。
     * @param item 要放置的物品
     */
    public void addItem(Item item)
    {
        items.put(item.getName(), item);
    }

    /**
     * 从房间内移除指定名称的物品。
     * @param name 物品名称
     * @return 被移除的物品；不存在时返回 null
     */
    public Item removeItem(String name)
    {
        return items.remove(name);
    }

    /**
     * 获取房间内指定名称的物品。
     * @param name 物品名称
     * @return 对应物品；不存在时返回 null
     */
    public Item getItem(String name)
    {
        return items.get(name);
    }

    /**
     * 获取房间内的全部物品。
     * @return 物品集合
     */
    public java.util.Collection<Item> getItems()
    {
        return items.values();
    }

    /**
     * 判断房间内是否还有物品。
     * @return 有物品时返回 true
     */
    public boolean hasItems()
    {
        return !items.isEmpty();
    }

    /**
     * 获取房间的简短描述。
     * @return 房间描述文字
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 获取房间的完整描述，包含描述文字、可用出口方向以及房间内物品。
     * @return 房间完整描述
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString() + "\n" + getItemString();
    }

    /**
     * 拼接出所有出口方向的字符串，供完整描述使用。
     * @return 形如 "Exits: east west" 的出口字符串
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 拼接出房间内物品的描述字符串。
     * @return 物品列表字符串；无物品时给出提示
     */
    private String getItemString()
    {
        if(!hasItems()) {
            return "房间里没有物品。";
        }
        StringBuilder sb = new StringBuilder("房间物品：");
        for(Item item : items.values()) {
            sb.append("\n  - ").append(item.getDetails());
        }
        return sb.toString();
    }

    /**
     * 获取指定方向出口对应的相邻房间。
     * @param direction 目标方向
     * @return 该方向上的相邻房间；方向不存在时返回 null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
