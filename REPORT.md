# 软件工程实践一 报告

## 一、样例工程代码结构分析

本工程是一个文本冒险游戏 World of Zuul，采用 Java 实现，共包含 6 个类，包名为 `cn.edu.whut.sept.zuul`。

### 1. 类及职责

| 类 | 职责 |
|---|---|
| Main | 程序入口，创建 Game 对象并启动游戏 |
| Game | 游戏主控，创建房间地图、读取并分派命令 |
| Parser | 读取键盘输入，将一行文本拆分为命令词与参数，封装为 Command |
| CommandWords | 维护合法命令集合，判断输入命令是否合法 |
| Command | 封装一条命令（命令词 + 第二个词） |
| Room | 表示一个房间，保存描述与各方向出口 |

### 2. UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Room currentRoom
        +Game()
        -createRooms() void
        +play() void
        -printWelcome() void
        -processCommand(Command command) boolean
        -printHelp() void
        -goRoom(Command command) void
        -quit(Command command) boolean
    }

    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser()
        +getCommand() Command
        +showCommands() void
    }

    class CommandWords {
        -String[] validCommands$
        +CommandWords()
        +isCommand(String aString) boolean
        +showAll() void
    }

    class Command {
        -String commandWord
        -String secondWord
        +Command(String firstWord, String secondWord)
        +getCommandWord() String
        +getSecondWord() String
        +isUnknown() boolean
        +hasSecondWord() boolean
    }

    class Room {
        -String description
        -HashMap~String, Room~ exits
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +getShortDescription() String
        +getLongDescription() String
        -getExitString() String
        +getExit(String direction) Room
    }

    Main ..> Game : 创建并调用 play()
    Game --> Parser : 持有
    Game --> Room : currentRoom
    Game ..> Command : 处理
    Parser --> CommandWords : 持有
    Parser ..> Command : 创建
    Room --> Room : exits 映射（自关联）
```

### 3. 命令处理流程

游戏启动后，`Game.play()` 进入主循环：Parser 读取用户输入并解析为 Command 对象，Game.processCommand() 根据命令词分派到对应命令处理方法；`go` 命令通过当前 Room 的出口取得隔壁房间并移动，`help` 打印帮助，`quit` 结束游戏。

## 二、改进与功能扩充实现说明

> 后续完成的重构与功能扩充在此补充。
