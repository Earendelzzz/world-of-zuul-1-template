package cn.edu.whut.sept.zuul;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * CommandWords 命令词表的单元测试，覆盖合法与非法命令识别。
 *
 * @author Earendelzzz
 */
public class CommandWordsTest
{
    @Test
    public void testKnownCommands()
    {
        CommandWords commands = new CommandWords();
        assertTrue(commands.isCommand("go"));
        assertTrue(commands.isCommand("quit"));
        assertTrue(commands.isCommand("help"));
        assertTrue(commands.isCommand("take"));
        assertTrue(commands.isCommand("drop"));
        assertTrue(commands.isCommand("items"));
        assertTrue(commands.isCommand("eat"));
        assertTrue(commands.isCommand("look"));
    }

    @Test
    public void testUnknownCommand()
    {
        CommandWords commands = new CommandWords();
        assertFalse(commands.isCommand("fly"));
        assertFalse(commands.isCommand(""));
        assertFalse(commands.isCommand(null));
    }
}
