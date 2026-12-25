package cn.edu.whut.sept.zuul;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Room 房间类的单元测试，覆盖出口设置与物品存取。
 *
 * @author Earendelzzz
 */
public class RoomTest
{
    @Test
    public void testExitSettingAndQuery()
    {
        Room roomA = new Room("room A");
        Room roomB = new Room("room B");
        roomA.setExit("east", roomB);

        assertSame(roomB, roomA.getExit("east"));
        assertNull(roomA.getExit("west"));
    }

    @Test
    public void testItemAddRemoveQuery()
    {
        Room room = new Room("lounge");
        Item book = new Item("book", "a thick book", 3, 0);
        room.addItem(book);

        assertTrue(room.hasItems());
        assertSame(book, room.getItem("book"));

        assertSame(book, room.removeItem("book"));
        assertNull(room.getItem("book"));
        assertFalse(room.hasItems());
    }
}
