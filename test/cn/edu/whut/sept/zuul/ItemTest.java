package cn.edu.whut.sept.zuul;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Item 物品类的单元测试。
 *
 * @author Earendelzzz
 */
public class ItemTest
{
    @Test
    public void testFoodItem()
    {
        Item cookie = new Item("cookie", "a cookie", 1, 15);
        assertEquals("cookie", cookie.getName());
        assertEquals(1, cookie.getWeight(), 0.001);
        assertTrue(cookie.isFood());
        assertEquals(15, cookie.getRestoreEnergy(), 0.001);
        assertEquals("a cookie", cookie.getDescription());
    }

    @Test
    public void testNormalItemNotFood()
    {
        Item keys = new Item("keys", "an old key", 1, 0);
        assertFalse(keys.isFood());
        assertEquals(0, keys.getRestoreEnergy(), 0.001);
    }
}
