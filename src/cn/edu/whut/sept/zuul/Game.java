/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
package cn.edu.whut.sept.zuul;

import java.util.HashMap;
import java.util.Map;

public class Game
{
    /** 背包负重上限 */
    private static final double MAX_WEIGHT = 20.0;
    /** 体力上限，初始体力等于该值 */
    private static final double MAX_ENERGY = 100.0;
    /** 每次成功移动消耗的体力 */
    private static final double ENERGY_PER_MOVE = 8.0;
    /** 玩家姓名 */
    private static final String PLAYER_NAME = "Adventurer";

    private Parser parser;
    private Player player;
    /** 命令词到对应处理器的注册表，命令模式的分派核心 */
    private Map<String, CommandHandler> commandHandlers;

    /**
     * 创建游戏并初始化内部数据、解析器和命令注册表.
     */
    public Game()
    {
        createRooms();
        parser = new Parser();
        registerCommands();
    }

    /**
     * 注册所有可用命令及其处理器。新增命令时，只需在这里登记新的处理器，
     * 无需修改 processCommand 中的分派逻辑。
     */
    private void registerCommands()
    {
        commandHandlers = new HashMap<>();
        commandHandlers.put("help", new HelpCommand());
        commandHandlers.put("go", new GoCommand());
        commandHandlers.put("quit", new QuitCommand());
        commandHandlers.put("look", new LookCommand());
        commandHandlers.put("take", new TakeCommand());
        commandHandlers.put("drop", new DropCommand());
        commandHandlers.put("items", new ItemsCommand());
        commandHandlers.put("eat", new EatCommand());
    }

    /**
     * 创建所有房间对象、布置物品并连接出口，最后创建玩家.
     */
    private void createRooms()
    {
        Room outside, theater, pub, lab, office;

        // create the rooms
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // initialise room exits
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // 布置房间内的物品（最后一个参数为食用恢复体力值，普通物品为 0）
        outside.addItem(new Item("keys", "一把旧钥匙", 1, 0));
        theater.addItem(new Item("book", "一本厚书", 3, 0));
        pub.addItem(new Item("sandwich", "一份三明治", 2, 30));
        lab.addItem(new Item("cookie", "一块饼干", 1, 15));
        office.addItem(new Item("laptop", "一台笔记本电脑", 5, 0));

        // 创建玩家，初始位于 outside
        player = new Player(PLAYER_NAME, outside, MAX_WEIGHT, MAX_ENERGY);
    }

    /**
     *  游戏主控循环，直到用户输入退出命令或体力耗尽后结束整个程序.
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.

        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);

            // 体力耗尽则游戏失败，结束循环
            if(!player.isAlive()) {
                System.out.println("你体力耗尽，无法继续冒险，游戏失败。");
                finished = true;
            }
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(player.getCurrentRoom().getLongDescription());
    }

    /**
     * 获取当前玩家对象，供命令处理器访问背包、房间与体力状态。
     * @return 当前玩家
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 执行用户输入的游戏指令。
     * 依据命令词从命令注册表中查找对应处理器并调用，找不到则提示未知命令。
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成.
     * @return 如果执行的是游戏结束指令，则返回true，否则返回false.
     */
    private boolean processCommand(Command command)
    {
        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        CommandHandler handler = commandHandlers.get(command.getCommandWord());
        if(handler == null) {
            System.out.println("I don't know what you mean...");
            return false;
        }
        return handler.execute(command, this);
    }

    // implementations of user commands:

    /**
     * 执行help指令，在终端打印游戏帮助信息.
     * 此处会输出游戏中用户可以输入的命令列表
     */
    public void printHelp()
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        parser.showCommands();
    }

    /**
     * 执行go指令，向房间的指定方向出口移动，如果该出口连接了另一个房间，则会进入该房间，
     * 否则打印输出错误提示信息。每次成功移动后消耗体力。
     */
    public void goRoom(Command command)
    {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();

        // Try to leave current room.
        Room currentRoom = player.getCurrentRoom();
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            player.setCurrentRoom(nextRoom);
            System.out.println(player.getCurrentRoom().getLongDescription());
            // 移动消耗体力，体力耗尽由主循环判定结束
            player.consumeEnergy(ENERGY_PER_MOVE);
        }
    }

    /**
     * 执行Quit指令，用户退出游戏。如果用户在命令中输入了其他参数，则进一步询问用户是否真的退出.
     * @return 如果游戏需要退出则返回true，否则返回false.
     */
    public boolean quit(Command command)
    {
        if(command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        else {
            return true;  // signal that we want to quit
        }
    }
}
