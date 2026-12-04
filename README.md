# A2-Ziliang-Lu-25259146

PROG2004 Assessment 2 鈥?Theme Park Attraction & Visitor Management System.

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

## 濡備綍杩愯锛堜腑鏂囷級

### 1. 鐜瑕佹眰

- 瀹夎 JDK 17 鎴栨洿楂樼増鏈紙鏈」鐩湪 JDK 26 涓婇獙璇侊級銆?- 涓嶉渶瑕佷换浣曠涓夋柟搴擄紝涔熶笉闇€瑕?IDE锛涚敤鍛戒护琛屽嵆鍙€?- 妫€鏌ユ槸鍚﹀畨瑁呮垚鍔燂細

```powershell
java -version
javac -version
```

### 2. 杩涘叆椤圭洰鐩綍

```powershell
cd "A2鎻愪氦\A2-Ziliang-Lu-25259146"
```

### 3. 缂栬瘧

PowerShell锛?
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src\*.java).FullName
```

cmd锛?
```bat
javac -encoding UTF-8 -d out src\*.java
```

缂栬瘧缁撴灉浼氭斁鍦?`out\` 鐩綍锛屽嚭鐜?`out\AssignmentTwo.class` 灏辫鏄庣紪璇戞垚鍔熴€?
### 4. 杩愯鏂瑰紡涓€锛氳嚜鍔ㄦ紨绀?+ 娴嬭瘯

```powershell
java -cp out AssignmentTwo
```

绋嬪簭浼氭寜 Part 1鈥? 渚濇婕旂ず锛氫汉鍛樸€佽鏂戒笌妫€鏌ャ€佹帓闃熴€佸巻鍙层€佽窇涓€杞€佸叕鍥粺璁°€佹枃浠朵繚瀛?鎭㈠銆佸苟鍙戣繍钀ワ紱
姣忎釜 Part 缁撴潫鍚庤皟鐢ㄥ搴旂被鐨?`test()`锛屾渶鍚庤緭鍑猴細

```
Test summary: 120 passed, 0 failed.
```

### 5. 杩愯鏂瑰紡浜岋細绠＄悊鍛樹氦浜掓帶鍒跺彴

```powershell
java -cp out AssignmentTwo console
```

鍚姩鍚庝細鍑虹幇鑿滃崟锛?
```
1. List all attractions     鏌ョ湅鎵€鏈夎鏂?2. Show one attraction      鏌ョ湅鏌愪釜璁炬柦鐨勯槦鍒楀拰鍘嗗彶锛堣緭鍏ヨ鏂界紪鍙凤級
3. Show park totals         鏌ョ湅鍏ㄥ洯浜烘鍜屽幓閲嶄汉鏁?4. Run one cycle            璁╂煇涓鏂借窇涓€杞紙杈撳叆璁炬柦缂栧彿锛?5. Add a visitor to a line  寰€鏌愪釜璁炬柦鐨勯槦鍒楀姞娓稿
6. Inspect a ride           妫€鏌ヤ竴涓?Ride锛堣緭鍏ヨ鏂界紪鍙峰拰妫€鏌ョ粨鏋滐級
7. Save the park            淇濆瓨鍏洯鍒版枃浠讹紙杈撳叆鏂囦欢璺緞锛?8. Load the park            浠庢枃浠惰鍙栧叕鍥?9. Show visitor counts      鏌ョ湅鍏ㄥ洯/鍚勮鏂芥父瀹㈡暟閲?10. Remove a visitor       浠庨槦鍒楀垹闄ゆ父瀹?11. Add an attraction       澧炲姞璁炬柦
12. Remove an attraction    鍒犻櫎璁炬柦
13. Change an attraction    淇敼璁炬柦鍚嶇О/姣忚疆浜烘暟
0. Exit                     閫€鍑?```

渚嬪鎯冲厛鐪嬫墍鏈夎鏂姐€佸啀鐪嬪叏鍥粺璁°€佹渶鍚庨€€鍑猴紝渚濇杈撳叆 `1`銆乣3`銆乣0` 鍗冲彲銆?
### 6. 鐢熸垚鐨勬枃浠?
- 淇濆瓨鍏洯鏃惰緭鍏ョ殑鏂囦欢鍚嶏紙渚嬪 `park-backup.txt`锛変細鐢熸垚鍦?*褰撳墠杩愯鐩綍**銆?- 璇诲彇鏃惰緭鍏ュ悓涓€涓矾寰勫嵆鍙仮澶嶈鏂姐€佹搷浣滃憳銆侀槦鍒楀拰鍘嗗彶銆?- `park-backup.txt`銆乣park-broken.txt`銆乣test-park-*.txt` 宸插啓杩?`.gitignore`锛屼笉浼氳鎻愪氦銆?
### 7. 甯歌闂

| 鐜拌薄 | 澶勭悊 |
|---|---|
| `javac` 涓嶆槸鍐呴儴鎴栧閮ㄥ懡浠?| 娌¤ JDK 鎴栨病閰?`PATH`锛屽畨瑁?JDK 鍚庨噸寮€缁堢 |
| PowerShell 鎶?`*.java` 鏃犳晥 | 鐢ㄤ笂闈㈢殑 `(Get-ChildItem src\*.java).FullName` 鍐欐硶 |
| 涓枃杈撳嚭涔辩爜 | 鍦ㄧ粓绔墽琛?`chcp 65001`锛屾垨鎶婄粓绔紪鐮佽涓?UTF-8 |
| 淇敼浠ｇ爜鍚庣粨鏋滄病鍙?| 閲嶆柊鎵ц绗?3 姝ョ紪璇戯紝鍐嶈繍琛?|
| `Error: Could not find or load main class AssignmentTwo` | 纭鍦ㄩ」鐩牴鐩綍杩愯锛屼笖 `out\AssignmentTwo.class` 瀛樺湪 |

## Tests

Tests live inside the class they check: `Person.test()`, `Staff.test()`,
`Visitor.test()`, `Attraction.test()`, `Ride.test()`, `Show.test()`,
`Toilet.test()`, `Park.test()`, `ParkFileStore.test()` and `ParkRunner.test()`.
The main method only calls them, and `TestSupport` prints the summary, for
example `Test summary: 120 passed, 0 failed.`

