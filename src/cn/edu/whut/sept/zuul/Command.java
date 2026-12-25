package cn.edu.whut.sept.zuul;

/**
 * 封装一条用户命令，保存命令词和可选的第二个词。
 * 由 Parser 解析用户输入后构造，再交给 Game 进行命令分派。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Command
{
    private String commandWord;
    private String secondWord;

    /**
     * 构造一条命令。
     * @param firstWord 命令词（如 go、help、quit），无法识别时为 null
     * @param secondWord 命令的第二个词（如移动方向），没有时为 null
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 获取命令词。
     * @return 命令词，无法识别命令时为 null
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 获取命令的第二个词。
     * @return 第二个词，不存在时为 null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断该命令是否为未知命令。
     * @return 命令词为 null（命令无法识别）时返回 true
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断命令是否带有第二个词。
     * @return 存在第二个词时返回 true
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}
