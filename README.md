# A2-Ziliang-Lu-25259146

PROG2004 Assessment 2 — Theme Park Attraction & Visitor Management System.

A console-based backbone for a theme park: staff operate rides and shows,
visitors queue for them, and the park records who has been served. There is no
user interface; `AssignmentTwo.main` runs a scripted simulation and prints
everything to the console.

## Student

- Name: Ziliang Lu
- Student ID: 25259146

## Project structure

```
A2-Ziliang-Lu-25259146/
  src/
    AssignmentTwo.java           entry point: part demos + tests
    Person.java                  abstract parent of Staff and Visitor
    Staff.java                   staff member: position, hourly rate, inspections
    Visitor.java                 visitor: ticket and height, ordered by age
    InvalidPersonException.java  unchecked error for invalid person data
    Inspectable.java             interface for anything staff can inspect
    InspectionRecord.java        inspection state shared by Ride and Toilet
    Attraction.java              abstract parent of Ride and Show
    Ride.java                    ride: needs an operator and waiting visitors
    Show.java                    show: runs with an operator, even when empty
    Toilet.java                  toilet: inspectable, but not an attraction
    Park.java                    all attractions, lookup, seats and distinct visitors
    ParkFileException.java       checked error for save and load failures
    ParkFileStore.java           save and load the park as tagged text records
    ParkServiceCounter.java      shared total and concurrency peak
    ParkRunner.java              Runnable task that runs one attraction
    ParkConsole.java             interactive manager menu
    TestSupport.java             shared assertion counter and summary
  README.md
```

All eight parts of the assessment are implemented.

## Build and run

Windows PowerShell, from the project folder:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src\*.java).FullName
java -cp out AssignmentTwo            # scripted demos and tests
java -cp out AssignmentTwo console    # interactive manager console
```

or with cmd:

```bat
javac -encoding UTF-8 -d out src\*.java
java -cp out AssignmentTwo
```

The program needs no third-party libraries (JDK 17 or newer; checked with
JDK 26).

## 如何运行（中文）

### 1. 环境要求

- 安装 JDK 17 或更高版本（本项目在 JDK 26 上验证）。
- 不需要任何第三方库，也不需要 IDE；用命令行即可。
- 检查是否安装成功：

```powershell
java -version
javac -version
```

### 2. 进入项目目录

```powershell
cd "A2提交\A2-Ziliang-Lu-25259146"
```

### 3. 编译

PowerShell：

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src\*.java).FullName
```

cmd：

```bat
javac -encoding UTF-8 -d out src\*.java
```

编译结果会放在 `out\` 目录，出现 `out\AssignmentTwo.class` 就说明编译成功。

### 4. 运行方式一：自动演示 + 测试

```powershell
java -cp out AssignmentTwo
```

程序会按 Part 1–8 依次演示：人员、设施与检查、排队、历史、跑一轮、公园统计、文件保存/恢复、并发运营；
每个 Part 结束后调用对应类的 `test()`，最后输出：

```
Test summary: 120 passed, 0 failed.
```

### 5. 运行方式二：管理员交互控制台

```powershell
java -cp out AssignmentTwo console
```

启动后会出现菜单：

```
1. List all attractions     查看所有设施
2. Show one attraction      查看某个设施的队列和历史（输入设施编号）
3. Show park totals         查看全园人次和去重人数
4. Run one cycle            让某个设施跑一轮（输入设施编号）
5. Add a visitor to a line  往某个设施的队列加游客
6. Inspect a ride           检查一个 Ride（输入设施编号和检查结果）
7. Save the park            保存公园到文件（输入文件路径）
8. Load the park            从文件读取公园
9. Show visitor counts      查看全园/各设施游客数量
10. Remove a visitor       从队列删除游客
11. Add an attraction       增加设施
12. Remove an attraction    删除设施
13. Change an attraction    修改设施名称/每轮人数
0. Exit                     退出
```

例如想先看所有设施、再看全园统计、最后退出，依次输入 `1`、`3`、`0` 即可。

### 6. 生成的文件

- 自动演示和测试会把存档、坏文件测试数据写到 **`data\`** 目录，例如 `data\park-backup.txt`、`data\test-park-roundtrip.txt`。
- 第一次写入时程序会自动创建 `data\` 目录。
- 读取时输入同一个路径即可恢复设施、操作员、队列和历史。
- `data\` 已写进 `.gitignore`，不会被提交。

### 7. 常见问题

| 现象 | 处理 |
|---|---|
| `javac` 不是内部或外部命令 | 没装 JDK 或没配 `PATH`，安装 JDK 后重开终端 |
| PowerShell 报 `*.java` 无效 | 用上面的 `(Get-ChildItem src\*.java).FullName` 写法 |
| 中文输出乱码 | 在终端执行 `chcp 65001`，或把终端编码设为 UTF-8 |
| 修改代码后结果没变 | 重新执行第 3 步编译，再运行 |
| `Error: Could not find or load main class AssignmentTwo` | 确认在项目根目录运行，且 `out\AssignmentTwo.class` 存在 |

## Tests

Tests live inside the class they check: `Person.test()`, `Staff.test()`,
`Visitor.test()`, `Attraction.test()`, `Ride.test()`, `Show.test()`,
`Toilet.test()`, `Park.test()`, `ParkFileStore.test()` and `ParkRunner.test()`.
The main method only calls them, and `TestSupport` prints the summary, for
example `Test summary: 120 passed, 0 failed.`
