package cn.edu.whut.sept.zuul;

/**
 * 维护游戏中所有合法的命令词集合，用于判断用户输入的命令是否被程序支持。
 * 被 Parser 调用，以校验解析出的命令词。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class CommandWords
{
    /** 合法命令词表，静态常量，程序运行期不修改 */
    private static final String[] validCommands = {
            "go", "quit", "help", "look", "take", "drop", "items", "eat"
    };

    /**
     * 构造命令词表对象，当前无需额外初始化。
     */
    public CommandWords()
    {
        // nothing to do at the moment...
    }

    /**
     * 判断给定字符串是否为合法命令词。
     * @param aString 待判断的命令词
     * @return 在命令词表中存在时返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 在控制台打印所有合法命令词，供帮助信息展示使用。
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
