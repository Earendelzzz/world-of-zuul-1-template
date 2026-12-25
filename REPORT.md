# 软件工程实践一 报告

## 一、样例工程代码结构分析

本工程由样例文本冒险游戏 World of Zuul 扩充而来，采用 Java 实现。原版样例包含 6 个类，经过命令模式重构与功能扩充后，业务代码共 17 个类，包名为 `cn.edu.whut.sept.zuul`。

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
| Item | 物品，含名称、描述、重量与食用体力恢复值 |
| Player | 玩家，持有当前房间、背包、负重上限与体力值 |
| LookCommand | look 命令处理器，重新查看当前房间及物品 |
| TakeCommand | take 命令处理器，将房间物品拾取进背包 |
| DropCommand | drop 命令处理器，将背包物品丢弃到房间 |
| ItemsCommand | items 命令处理器，展示房间/背包物品、重量与体力 |
| EatCommand | eat 命令处理器，食用背包食物恢复体力 |

### 2. UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Player player
        -Map~String, CommandHandler~ commandHandlers
        +Game()
        -registerCommands() void
        -createRooms() void
        +play() void
        -printWelcome() void
        +getPlayer() Player
        -processCommand(Command command) boolean
        +printHelp() void
        +goRoom(Command command) void
        +quit(Command command) boolean
    }

    class Item {
        -String name
        -String description
        -double weight
        -double restoreEnergy
        +getName() String
        +getDescription() String
        +getWeight() double
        +getRestoreEnergy() double
        +isFood() boolean
        +getDetails() String
    }

    class Player {
        -String name
        -Room currentRoom
        -HashMap~String, Item~ inventory
        -double maxWeight
        -double currentWeight
        -double energy
        -double maxEnergy
        +getCurrentRoom() Room
        +setCurrentRoom(Room) void
        +getInventory() Collection
        +getItem(String) Item
        +getCurrentWeight() double
        +getMaxWeight() double
        +getEnergy() double
        +canCarry(Item) boolean
        +pickup(Item) boolean
        +drop(String) Item
        +eat(Item) double
        +consumeEnergy(double) boolean
        +isAlive() boolean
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
        -HashMap~String, Item~ items
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +addItem(Item) void
        +removeItem(String) Item
        +getItem(String) Item
        +getItems() Collection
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

    class LookCommand {
        +execute(Command command, Game game) boolean
    }

    class TakeCommand {
        +execute(Command command, Game game) boolean
    }

    class DropCommand {
        +execute(Command command, Game game) boolean
    }

    class ItemsCommand {
        +execute(Command command, Game game) boolean
    }

    class EatCommand {
        +execute(Command command, Game game) boolean
    }

    Main ..> Game : 创建并调用 play()
    Game --> Parser : 持有
    Game --> Player : 持有
    Game --> CommandHandler : 命令注册表
    Parser --> CommandWords : 持有
    Parser ..> Command : 创建
    Room --> Room : exits 映射（自关联）
    Room --> Item : 存放物品
    Player --> Room : 当前房间
    Player --> Item : 背包物品
    HelpCommand --|> CommandHandler
    GoCommand --|> CommandHandler
    QuitCommand --|> CommandHandler
    LookCommand --|> CommandHandler
    TakeCommand --|> CommandHandler
    DropCommand --|> CommandHandler
    ItemsCommand --|> CommandHandler
    EatCommand --|> CommandHandler
    Game ..> HelpCommand : 注册
    Game ..> GoCommand : 注册
    Game ..> QuitCommand : 注册
    Game ..> LookCommand : 注册
    Game ..> TakeCommand : 注册
    Game ..> DropCommand : 注册
    Game ..> ItemsCommand : 注册
    Game ..> EatCommand : 注册
```

### 3. 命令处理流程

游戏启动后，`Game.play()` 进入主循环：Parser 读取用户输入并解析为 Command 对象；`Game.processCommand()` 按命令词从命令注册表中查找对应的 CommandHandler 处理器并调用其 `execute()` 方法。例如 `go` 由 GoCommand 处理、通过当前 Room 的出口取得隔壁房间并移动，`help` 打印帮助，`quit` 结束游戏。

## 二、改进与功能扩充实现说明

### 1. 命令分派重构（命令模式）

**原设计缺陷**：重构前 `Game.processCommand()` 中使用一串 `if-else` 按命令词分派到 `printHelp`、`goRoom`、`quit` 等方法。每新增一个命令，都要在这串分支里再加一个 `else if`，方法会越来越臃肿，分派逻辑与具体命令耦合在一起，违反开闭原则。

**改进思路**：采用命令模式，将每个命令的处理逻辑封装为独立的处理器对象：

- 新增 `CommandHandler` 接口，定义统一的 `execute(Command, Game)` 方法；
- 为 `help`、`go`、`quit` 分别实现 `HelpCommand`、`GoCommand`、`QuitCommand`；
- `Game` 内部维护一个 `命令词 → 处理器` 的 `Map` 注册表，`processCommand()` 只负责查表并调用对应处理器，不再出现 `if-else` 分支。

**扩展方式**：以后新增命令时，只需①编写一个实现 `CommandHandler` 的新类；②在 `CommandWords` 命令词表中登记命令；③在 `Game.registerCommands()` 中注册一行。无需修改 `processCommand()` 的分派主干。

**重构后行为**：原有 `help`、`go`、`quit` 命令及未知命令提示均与原版一致，已通过命令序列回归测试验证（含正常移动、无出口、缺少方向等情形）。

### 2. 物品系统（Item）

新增 `Item` 物品类，每件物品包含名称、描述、重量和食用体力恢复值；恢复值大于 0 的物品视为食物。`Room` 内维护一个物品名称到物品的映射，可存放任意数量的物品，并在房间描述中列出物品详情。对应新增 `look` 命令，可重新查看当前房间及其中物品。

### 3. 玩家背包与拾取/丢弃（Player + take/drop/items）

新增独立 `Player` 玩家类，保存当前所在房间、背包（物品映射）、负重上限与当前背包重量。提供以下命令：

- `take <物品名>`：将当前房间物品拾取进背包，超过负重上限时拾取失败并提示；
- `drop <物品名>`：将背包物品丢弃到当前房间；
- `items`：列出房间物品、随身背包物品及各自重量、当前负重与体力。

### 4. 体力系统

玩家初始体力为 100（上限 100），每次成功移动消耗 8 点体力；食物可通过 `eat <食物名>` 进食恢复体力，恢复后不超过上限。当体力耗尽（≤ 0）时，游戏判定失败并结束。房间内布置了三明治、饼干等食物与钥匙、书籍、笔记本等普通物品作为探险道具。

**新增命令一览**：`look`、`take`、`drop`、`items`、`eat`，均已在 `CommandWords` 命令词表中登记，并以独立命令处理器接入命令注册表。

### 5. 单元测试

采用 JUnit 4.13.2 编写单元测试，测试源码位于 `test/` 目录，测试依赖jar包放在 `lib/` 目录。覆盖范围如下：

| 测试类 | 覆盖内容 |
|---|---|
| ItemTest | 物品属性取值、食物与普通物品的判断 |
| RoomTest | 出口设置与查询、物品添加/移除/查询 |
| PlayerTest | 拾取与丢弃、负重超限拒绝、进食恢复及上限、体力消耗与存活判定 |
| CommandWordsTest | 合法命令识别与非法/空命令判断 |

共 10 个测试用例，全部通过（`OK (10 tests)`）。测试不依赖键盘输入与界面，可直接对核心业务逻辑进行验证。
