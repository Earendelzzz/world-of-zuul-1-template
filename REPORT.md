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
| CommandHandler | 命令处理器接口（命令模式），约定统一的命令执行入口 |
| HelpCommand | help 命令处理器，打印帮助信息 |
| GoCommand | go 命令处理器，按方向移动房间 |
| QuitCommand | quit 命令处理器，请求退出游戏 |

### 2. UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Room currentRoom
        -Map~String, CommandHandler~ commandHandlers
        +Game()
        -registerCommands() void
        -createRooms() void
        +play() void
        -printWelcome() void
        -processCommand(Command command) boolean
        +printHelp() void
        +goRoom(Command command) void
        +quit(Command command) boolean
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

    class CommandHandler {
        <<interface>>
        +execute(Command command, Game game) boolean
    }

    class HelpCommand {
        +execute(Command command, Game game) boolean
    }

    class GoCommand {
        +execute(Command command, Game game) boolean
    }

    class QuitCommand {
        +execute(Command command, Game game) boolean
    }

    Main ..> Game : 创建并调用 play()
    Game --> Parser : 持有
    Game --> Room : currentRoom
    Game --> CommandHandler : 命令注册表
    Parser --> CommandWords : 持有
    Parser ..> Command : 创建
    Room --> Room : exits 映射（自关联）
    HelpCommand --|> CommandHandler
    GoCommand --|> CommandHandler
    QuitCommand --|> CommandHandler
    Game ..> HelpCommand : 注册
    Game ..> GoCommand : 注册
    Game ..> QuitCommand : 注册
```

### 3. 命令处理流程

游戏启动后，`Game.play()` 进入主循环：Parser 读取用户输入并解析为 Command 对象，Game.processCommand() 根据命令词分派到对应命令处理方法；`go` 命令通过当前 Room 的出口取得隔壁房间并移动，`help` 打印帮助，`quit` 结束游戏。

## 二、改进与功能扩充实现说明

### 1. 命令分派重构（命令模式）

**原设计缺陷**：重构前 `Game.processCommand()` 中使用一串 `if-else` 按命令词分派到 `printHelp`、`goRoom`、`quit` 等方法。每新增一个命令，都要在这串分支里再加一个 `else if`，方法会越来越臃肿，分派逻辑与具体命令耦合在一起，违反开闭原则。

**改进思路**：采用命令模式，将每个命令的处理逻辑封装为独立的处理器对象：

- 新增 `CommandHandler` 接口，定义统一的 `execute(Command, Game)` 方法；
- 为 `help`、`go`、`quit` 分别实现 `HelpCommand`、`GoCommand`、`QuitCommand`；
- `Game` 内部维护一个 `命令词 → 处理器` 的 `Map` 注册表，`processCommand()` 只负责查表并调用对应处理器，不再出现 `if-else` 分支。

**扩展方式**：以后新增命令时，只需①编写一个实现 `CommandHandler` 的新类；②在 `CommandWords` 命令词表中登记命令；③在 `Game.registerCommands()` 中注册一行。无需修改 `processCommand()` 的分派主干。

**重构后行为**：原有 `help`、`go`、`quit` 命令及未知命令提示均与原版一致，已通过命令序列回归测试验证（含正常移动、无出口、缺少方向等情形）。
