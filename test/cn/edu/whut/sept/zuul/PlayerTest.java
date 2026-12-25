package cn.edu.whut.sept.zuul;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Player 玩家类的单元测试，覆盖拾取/丢弃、负重上限、进食恢复与体力消耗。
 *
 * @author Earendelzzz
 */
public class PlayerTest
{
    @Test
    public void testPickupAndDrop()
    {
        Room room = new Room("start");
        Player player = new Player("Tester", room, 20, 100);

        Item book = new Item("book", "a thick book", 3, 0);
        assertTrue(player.pickup(book));
        assertEquals(3, player.getCurrentWeight(), 0.001);
        assertSame(book, player.getItem("book"));

        assertSame(book, player.drop("book"));
        assertEquals(0, player.getCurrentWeight(), 0.001);
        assertNull(player.getItem("book"));
    }

    @Test
    public void testOverweightItemRejected()
    {
        Room room = new Room("start");
        Player player = new Player("Tester", room, 5, 100);

        Item laptop = new Item("laptop", "a laptop", 9, 0);
        assertFalse(player.pickup(laptop));
        assertEquals(0, player.getCurrentWeight(), 0.001);
        assertNull(player.getItem("laptop"));
    }

    @Test
    public void testEatRestoreCappedByMaxEnergy()
    {
        Room room = new Room("start");
        Player player = new Player("Tester", room, 20, 100);

        player.consumeEnergy(20);
        assertEquals(80, player.getEnergy(), 0.001);

        Item sandwich = new Item("sandwich", "a sandwich", 2, 30);
        double restored = player.eat(sandwich);
        assertEquals(20, restored, 0.001);
        assertEquals(100, player.getEnergy(), 0.001);
    }

    @Test
    public void testConsumeEnergyAndAlive()
    {
        Room room = new Room("start");
        Player player = new Player("Tester", room, 20, 100);

        assertTrue(player.isAlive());
        assertFalse(player.consumeEnergy(100));
        assertFalse(player.isAlive());
    }
}
