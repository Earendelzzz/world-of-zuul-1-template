package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 表示迷宫中的一个房间，保存房间描述以及各方向出口对应的相邻房间。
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

    /**
     * 创建一个指定描述的房间，出口映射初始化为空。
     * @param description 房间描述文字
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
     * 获取房间的简短描述。
     * @return 房间描述文字
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 获取房间的完整描述，包含描述文字和所有可用出口方向。
     * @return 房间完整描述
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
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
     * 获取指定方向出口对应的相邻房间。
     * @param direction 目标方向
     * @return 该方向上的相邻房间；方向不存在时返回 null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
