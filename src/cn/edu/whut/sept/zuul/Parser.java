package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 命令解析器：从标准输入读取用户输入的一行文本，拆分为命令词和第二个词，
 * 校验命令是否合法后封装为 Command 对象返回给游戏主控。
 *
 * @author Earendelzzz
 * @version 1.0
 */
public class Parser
{
    /** 合法命令词表 */
    private CommandWords commands;
    /** 读取标准输入的扫描器 */
    private Scanner reader;

    /**
     * 创建解析器，初始化命令词表和输入扫描器。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 读取并解析一条用户命令。
     * @return 解析得到的 Command 对象；若命令词无法识别，则命令词为 null
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        // 读取整行输入
        inputLine = reader.nextLine();

        // 将整行按空格切分为单词，最多取前两个词
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        // 命令词合法才保留，否则标记为未知命令
        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印所有合法命令词，供帮助信息使用。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
