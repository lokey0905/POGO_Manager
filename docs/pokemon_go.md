[← 返回使用說明總入口](https://hackmd.io/@lokey0905/POGOManager)

# <img width="32" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/poke_icon.png" alt="" /> Pokémon GO 寶可夢輔助功能使用說明
[TOC]

---

| 我想要… | 看這裡 |
|---|---|
| 第一次玩，先把定位設定好 | [錯誤 11 與定位權限](#error-11)、[啟動搖桿](#start-joystick) |
| 切回實體位置，或改用虛擬位置 | [切換定位模式](#location-mode) |
| 搭配 GPS JoyStick 使用 Pokemod | [關閉 Pokemod 的原生搖桿](#pokemod-joystick) |
| 安裝或更新寶可夢 | [版本檢查與更新](#update-pogo) ／ [下載後怎麼改檔名？](#pogo-rename) |
| 不讓 Play 商店自動更新寶可夢 | [關閉自動更新](#disable-auto-update) |
| 選擇玩法（只飛人、看 IV、自動抓） | [建議玩法](#play-styles) |
| 查冷卻時間，或突然抓不到、轉不到 | [冷卻計算](#cooldown) ／ [捕捉和轉補給站的限制](#soft-lock) |
| 想了解寶可夢與好友玩法 | [看 IV](#wild-iv) ／ [VIP 邀請函](#ex-raids) ／ [交換與送禮](#trades) ／ [亮晶晶好朋友](#lucky-friends) ／ [道館寶可幣](#gym-coins) |
| [定位出問題？先看這裡](#faq) | [錯誤 11](#error-11) ／ [錯誤 12](#error-12) ／ [定位跳回](#location-jumps-back) |
| 三星手機 | [桌面找不到遊戲](#samsung-game-icon) ／ [進遊戲後搖桿消失](#samsung-floating) ／ [一直閃全螢幕提示](#samsung-fullscreen-hint) |
| 兩個寶可夢要怎麼同時顯示？ | [雙開與分割畫面](#split-screen) |
| 登入遇到問題 | [Error 15／白畫面](#login-15) ／ [生日選錯，找不到 Google 登入](#login-birthday) |
| 團體戰無法加入 | [進不去大廳（error_max_lobbies_reached）](#raid-lobbies) |
| PGTools 使用與排錯 | [第一次設定](#pgtools) ／ [功能異常](#pgtools-not-working) ／ [解除 ART 更新](#pgtools-art) ／ [捕捉上限](#pgtools-limit) |
| 比較付費軟體的方案與價格 | [寶可夢付費軟體購買指南](https://hackmd.io/@lokey0905/pokemon_paid) |

> [!WARNING]
> 修改定位、注入式輔助軟體和自動化功能都不是遊戲官方功能，可能導致警告、暫時停權或永久封號。PoGo管理器顯示「支援」只代表輔助軟體支援該遊戲版本，不代表安全。

<img width="375" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon_intro.png" alt="PoGo管理器圖示" />

---

## 寶可夢優化設定
想讓畫面更順，和想讓手機少發熱，設定方式不一樣。

1. 點遊戲地圖下方的精靈球 → 右上角「設定」→「進階設定」。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pokemon_settings.png" alt="寶可夢優化設定步驟1" />

2. 先關閉「增強圖形」和「反應性運動」，再依需要調整「最高更新頻率」：
   - **想讓畫面更順：** 可以像下圖一樣開啟「最高更新頻率」。
   - **手機容易發熱或耗電快：** 先關閉「最高更新頻率」。[較高的更新頻率會增加耗電和發熱](https://developer.android.com/games/optimize/display-refresh-rate-change)。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pokemon_advancedSettings.png" alt="流暢度優先的範例：關閉增強圖形和反應性運動，開啟最高更新頻率" />

---

<a id="manager-intro"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="" /> PoGo管理器功能說明

| 畫面上的位置 | 用途 |
|---|---|
| 首頁「檢測定位與裝置」 | 檢查目前定位、Root 狀態和裝置環境 |
| 首頁「記憶體大小」「軟體支援」 | 看手機能不能雙開，以及這支手機能不能用 Pokemod、PGTools 和魔物獵人工具。遊戲版本是否支援，請看寶可夢頁 |
| 寶可夢頁「目標 Pokémon GO 版本」 | 選一個遊戲版本，查看 PGTools、Pokemod 等輔助軟體是否支援 |
| 「查看全部支援版本」 | 查看遊戲最低可登入版本，以及各輔助軟體支援的版本 |
| 每張 App 卡片 | 遊戲卡片的「目前安裝版本」是手機裡的版本，「目標下載版本」是按下載或更新時會裝的版本；工具卡片顯示的是「APP 最新版本」 |
| 卡片的按鈕 | 「下載」：還沒安裝；「更新」：版本比目標舊；「開啟 APP」：已是目標版本；「移除」：解除安裝 |
| 卡片右上角的 ︙ | 開啟 APP、官方網站、管理（打開系統的應用程式資訊頁，可檢查權限） |
| 下方「捷徑」 | 定位精確度、定位設定、冷卻計算機、雷達、GPX 路徑檔、應用雙開 |
| 右上角的齒輪 | 設定，例如允許下載三星版本、關閉 Play 商店自動更新 |

---

<a id="play-styles"></a>
## 建議玩法

| 玩法 | 需要的軟體 | 適合情況 |
|---|---|---|
| [外出時自動抓寶、轉補給站](#explorer-gadget) | 遊戲內建「出遊捕捉器」 | 20 等以上，想先試遊戲內建功能 |
| [單純飛人](#play-basic) | GPS JoyStick | 手動移動位置 |
| [雙開飛人](#play-dual) | GPS JoyStick、另一個版本或分身 | 同一支手機使用兩個遊戲畫面 |
| [看 IV（個體值）](#play-iv) | Pokemod | 進入捕捉畫面後查看個體值 |
| [自動捕捉](#play-auto) | PGTools PaC | 自動抓寶可夢、轉補給站 |
| [狙擊 100 IV 與色違](#play-snipe-pgtools) | PGTools PaS（需贊助） | 依設定的條件自動找目標並捕捉 |
| [色違通知](#play-snipe-pokemod) | Pokemod Pro（需贊助） | 通知附近的色違，再自己傳送過去抓 |

> **搭配搖桿時的啟動順序：** 先開 GPS JoyStick，選好地點並按「開始」→ 需要時再開一套輔助軟體 → 最後開遊戲。輔助軟體已經自動打開遊戲的話，就不用再點一次。用輔助軟體內建的搖桿時，跳過 GPS JoyStick 這一步。

<a id="explorer-gadget"></a>
### 遊戲內建的「出遊捕捉器」

如果只是想在外出時自動抓寶、轉補給站，可以先試這個功能，不用另外裝輔助軟體。

1. 訓練家滿 20 等後，點地圖右上角的「出遊捕捉器」，或到「包包」→「重要物品」找它。
2. 點 **「使用」**。地圖上出現粉色精靈球圖示，表示正在嘗試捕捉或轉補給站。再點「出遊捕捉器」就能查看紀錄或暫停。
3. 突然停了？先檢查精靈球有沒有用完、寶可夢盒或包包有沒有滿，再看是否達到當天的使用上限。這個上限會隨訓練家等級而變。

它只用一般精靈球，不會自動抓尚未登錄圖鑑的寶可夢，也不能和 Pokémon GO Plus + 同時啟用。[官方操作說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1250-what-is-the-explorer-gadget/?p=web) ／ [可捕捉的對象與限制](https://www.pokemongo.com/zh-Hant/news/pgo-explorer-gadget-2026-update)

<a id="play-basic"></a>
### 單純飛人
- **適合：** 新手，或只想手動移動、不用其他工具的玩家。
- **優點：** 風險最低。
- **注意：** 仍要遵守[冷卻時間](#cooldown)。

1. 打開[搖桿](#gps-joystick)，[設定位置並啟動](#start-joystick)。
2. 搭配報寶貝、[WeCatch](#wecatch) 或 [PokeList](#pokelist) 等雷達找寶可夢的座標，再用搖桿傳送過去。
3. 開始遊玩。

<a id="play-dual"></a>
### 雙開飛人
- **適合：** 想同時操作兩個帳號的玩家。
- **優點：** 可以同時管理兩個帳號。
- **注意：** 手機記憶體建議 5GB 以上，可在 PoGo管理器首頁的「記憶體大小」確認是否支援雙開。兩個遊戲要分別設定[定位權限](#error-11)。

1. 打開[搖桿](#gps-joystick)，[選地點按「開始」](#start-joystick)。再分別開啟兩個版本的寶可夢，讓它們都出現在「最近使用的應用程式」。還沒裝第二個版本？先看[三星雙開版本](#install-samsung)或[小米應用雙開](#install-xiaomi)。
2. 依下方說明開啟分割畫面。上下兩個畫面都能操作後，再依需要搭配雷達找寶可夢。

<a id="split-screen"></a>
### 同時顯示兩個寶可夢（分割畫面）

先把兩個寶可夢都打開過，再照自己的手機操作。每個牌子都有「三個按鍵」和「手勢操作」兩支影片，看影片最上面的黃字就能分辨。**紅色圓圈**是手指按的位置。

[小米／紅米／POCO](#split-xiaomi)｜[三星](#split-samsung)｜[Nothing／Google Pixel](#split-pixel)｜[下面的遊戲被按鍵擋住](#split-navbar)

**在遊戲裡看不到下方按鍵？** 遊戲會先把按鍵藏起來，從螢幕底部往上滑就會出現。

<a id="split-xiaomi"></a>
**小米／紅米／POCO**

<video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-3key.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-3key.mp4"></video> <video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-gesture.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-gesture.mp4"></video>

影片沒出現？直接打開：[三個按鍵](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-3key.mp4)｜[手勢操作](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-xiaomi-gesture.mp4)

1. 打開最近使用的應用程式：
   - **三個按鍵：** 從螢幕底部往上滑，叫出按鍵，再點 **方形鍵**。
   - **手勢操作：** 從螢幕底部往上滑一次，**再滑第二次**，停一下再放開。
2. 找到兩張「Pokémon GO」卡片，**長按其中一張的遊戲畫面**，再點旁邊「上下兩個方框」的圖示。

   <img width="274" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pgo-split-recent.png" alt="最近使用的應用程式：長按其中一張 Pokémon GO 卡片" /> <img width="213" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pgo-split-option.png" alt="分割畫面：點鎖頭下方、上下兩個方框的圖示" />

3. 第一個寶可夢會固定在上方。從下方清單點**另一張 Pokémon GO**，兩個遊戲就會上下排列。

   <img width="152" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pgo-split-second.png" alt="上方已固定第一個遊戲，點下方另一張 Pokémon GO 卡片" /> <img width="248" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pgo-split-both.png" alt="兩個版本上下排列；紅框是中間的分隔線" />

4. **退出分割畫面：** 按住中間的分隔線，往螢幕最上方或最下方拖，另一個畫面就會放大。

<a id="split-samsung"></a>
**三星（One UI）**

<video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-3key.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-3key.mp4"></video> <video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-gesture.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-gesture.mp4"></video>

影片沒出現？直接打開：[三個按鍵](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-3key.mp4)｜[手勢操作](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-samsung-gesture.mp4)

1. 打開最近使用的應用程式：
   - **三個按鍵：** 從螢幕底部往上滑，叫出按鍵，再點 **三條線的按鍵**。
   - **手勢操作：** 從螢幕底部往上滑，停一下再放開。
2. 找到 Pokémon GO，**點卡片正上方的精靈球圖示**，再點「以分割畫面檢視開啟」。
3. 第一個寶可夢會固定在上方。在下方「最近使用的應用程式」點**另一個 Pokémon GO**。
4. **退出分割畫面：** 把中間的分隔線拖到螢幕最上方或最下方。

<a id="split-pixel"></a>
**Nothing／Google Pixel（類原生 Android 系統）**

影片用 Nothing 手機示範，Google Pixel 的操作方式相同。

<video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-3key.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-3key.mp4"></video> <video controls width="270" preload="metadata" poster="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-gesture.jpg" src="https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-gesture.mp4"></video>

影片沒出現？直接打開：[三個按鍵](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-3key.mp4)｜[手勢操作](https://cdn.jsdelivr.net/gh/lokey0905/POGO_Manager@master/docs/videos/split-nothing-gesture.mp4)

1. 打開最近使用的應用程式：
   - **三個按鍵：** 從螢幕底部往上滑，叫出按鍵，再點 **方形鍵**。
   - **手勢操作：** 從螢幕底部往上滑，停一下再放開。
2. 找到 Pokémon GO，**點卡片正上方的精靈球圖示**，再點「分割畫面」。這裡不用長按遊戲畫面，也不要選「小視窗」。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pgo-split.png" alt="Nothing：先點上方的精靈球圖示，再選「應用程式資訊」下方的「分割畫面」" />

3. 看到「選擇要在分割畫面中使用的另一個應用程式」時，點**另一張 Pokémon GO 卡片**。
4. **退出分割畫面：** 把中間的分隔線拖到螢幕最上方或最下方。

其他 Android 手機可能叫「分割螢幕」。找不到另一張卡片時，先確認兩個版本都開過。若選單沒有分割選項，可能是機型或系統不支援，可參考 [Google 分割畫面圖解](https://support.google.com/pixelphone/answer/7444033?hl=zh-Hant)。

<a id="split-navbar"></a>
#### 下面的遊戲被按鍵擋住怎麼辦？

使用三個按鍵時，分割畫面下方的精靈球可能會被按鍵蓋住。把手機改成手勢操作就能改善：

| 手機 | 設定位置 |
|---|---|
| 小米／紅米／POCO | 設定 → 桌面 → 系統導航方式 → 選「全螢幕手勢」，再開啟「隱藏手勢提醒線」 |
| 三星 | 設定 → 顯示螢幕 → 導覽列 → 選「滑動手勢」 |
| Nothing／Google Pixel | 在手機「設定」搜尋「操作模式」→ 選「手勢操作」 |

切換後遊戲可能會重新載入，建議先改好再開分割畫面。想繼續用三個按鍵，就把常操作的帳號放在**上面**的畫面。

<a id="play-iv"></a>
### 飛人 + 看 IV（Pokemod）
- **適合：** 想快速篩選好個體的玩家。
- **優點：** 可以在捕捉畫面直接看 IV 等資訊。
- **注意：** 注入式輔助軟體的風險比只用搖桿高。

1. 打開[搖桿](#gps-joystick)，[設定位置並啟動](#start-joystick)。
2. 打開 [Pokemod](#pokemod)，登入後點「啟動服務」（START）。
3. 搭配雷達找寶可夢的座標。
4. 開始遊玩。

> 新版 Pokemod 預設會開啟原生搖桿。已經在用 GPS JoyStick 的話，請先[關閉 Pokemod 的原生搖桿](#pokemod-joystick)。

<a id="play-auto"></a>
### 自動捕捉（PGTools PaC）
- **適合：** 想減少手動操作的玩家。
- **優點：** 自動抓寶可夢、轉補給站。
- **注意：** 屬於自動化和注入式輔助軟體，風險較高。

1. 打開搖桿，[選地點或設定路線，按「開始」](#start-joystick)。
2. 打開 [PGTools](#pgtools)，點上方的「PAC」。只用免費版的話，建議勾選「隱藏所有贊助功能」。請先檢查「傳送選項」和「道具背包選項」，避免傳送掉想留的寶可夢或丟掉想留的道具。
3. 按畫面下方藍色的「開始」，開始掛機。

<a id="play-snipe-pgtools"></a>
<details id="狙擊-100-iv-與色違pgtools-pas需贊助">
<summary>狙擊 100 IV 與色違（PGTools PaS，需贊助）</summary>

- **適合：** 想抓特定寶可夢的玩家。
- **優點：** 可以設定條件，自動捕捉符合條件的寶可夢。
- **注意：** 屬於自動化和注入式輔助軟體，風險較高。

1. 打開 [PGTools](#pgtools)，切換到 PaS 模式。
2. 在「Last caught location / time」確認上次捕捉的地點與時間，「Delays」是等待時間。
3. 在「Pokémon Filter List」設定想找的寶可夢，「Exclude list」則是要排除的清單。
4. 啟動後觀察通知和捕捉結果，再依狀況調整延遲和篩選條件。

</details>

<a id="play-snipe-pokemod"></a>
### 色違通知（Pokemod Pro，需贊助）
- **適合：** 想抓特定寶可夢的玩家。
- **優點：** 主動掃描附近的色違並通知。
- **注意：** 屬於注入式輔助軟體，風險較高。

1. 想同時看 100 IV 清單的話，打開 [PokeList](#pokelist)，點左上角的「啟動服務」（Start Service）。只用色違通知可以跳過這一步。
2. 打開 [Pokemod](#pokemod) 並啟動，在 Pokemod 設定中開啟「Shiny Scanner」的通知。
3. 收到通知後傳送過去，進入捕捉畫面確認是不是色違。

---

<a id="gps-joystick"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/gps_icon.png" alt="GPS JoyStick 圖示" /> GPS JoyStick 搖桿改定位
可以用搖桿移動手機的定位，也可以設定單一地點或沿著路線移動，並調整移動速度。

<a id="start-joystick"></a>
### 啟動搖桿
在桌面點「搖桿改定位」。找不到圖示時，打開 PoGo管理器，點下方「寶可夢」，往下找到 **GPS JoyStick** →「開啟 APP」。三款遊戲用的是同一個搖桿。

以下用 Nothing（Android 16）上的老 K 版 GPS JoyStick 5.3.3 示範。打開後會看到地圖或清單：

- **地圖畫面**：左上角有「設置位置」和「設置路線」。點右上角的清單圖示，可以切換到清單畫面（「選擇一個選項開始」）。
- **清單畫面**：直接選位置或路線。點右上角的地圖圖示，可以切回地圖畫面。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-entry.png" alt="在寶可夢頁往下找 GPS JoyStick，點「開啟 APP」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-map.png" alt="地圖左上「設置位置」、右上清單圖示和下方藍色「開始」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-list.png" alt="清單模式可選「設置位置」或「設置路線」，右上地圖圖示切回地圖" />

**選好地點或路線後，一定要按下方藍色的「開始」，搖桿才會啟動。**

**移動到單一地點**

1. 在地圖畫面點「設置位置」，再點地圖上想去的地方，紅色圖釘會移到那裡。
2. 已經複製好座標的話，切到清單畫面選「設置位置」，在「緯度，經度」欄位按「貼上」。也可以點藍字「點擊這裡打開地圖」選地點。
3. 按「開始」。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-set.png" alt="清單選「設置位置」後，可打開地圖或貼上座標，最後按下方「開始」" />

<details>
<summary>舊版畫面對照：選擇單一地點</summary>

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/JoystickStart1-1.jpg" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/JoystickStart1-2.jpg" />

</details>

**沿著路線移動**

1. **用存好的路線**：在清單畫面選「設置路線」，從下拉選單選一條。還沒有路線的話，先[匯入 GPX](#import-gpx)，或照下一步自己畫。
2. **自己畫路線**：在地圖畫面點「設置路線」→「生成路線」，依序點選路線經過的地方，完成後儲存。要載入存好的路線，點「加載路徑」。
3. 在「路徑模式」選擇走完之後要做什麼：「在終點結束」走到終點就停；想一直重複走，選「循環至起點」或「反轉」。
4. 按「開始」。

左圖是地圖上的「路線選項」。如果清單顯示「沒有路線！」，像右圖一樣「開始」是灰色的，請先匯入 GPX 或自己畫一條路線。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-route.png" alt="「路線選項」的路徑模式、生成路線和加載路徑" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-list-route.png" alt="沒有路線時，下拉清單顯示「沒有路線！」，開始按鈕是灰色" />

<details>
<summary>舊版畫面對照：選擇路線</summary>

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/JoystickStart2-1.jpg" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/JoystickStart2-2.jpg" />

</details>

**怎麼確認搖桿已經開了？** 回到手機桌面，畫面上會浮著一個圓形搖桿。沒看到的話，回清單畫面看「開始」下方的「隱藏 操作桿」有沒有打勾。有勾的話，先停止搖桿、取消勾選，再按一次「開始」。

### 搖桿快捷鍵功能介紹

<img width="520" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/Joystick.png" />

### 其他搖桿設定
點 GPS JoyStick 左上角的 ☰ → 下方齒輪旁的「設定」（不是「設定和幫助」）。進入「設置」後，往下滑到「操作桿」，可以調整：

- JoyStick 類型（搖桿外觀）
- 操作桿大小、操作桿透明度
- 行走、慢跑、奔跑三種速度
- 備份：儲存資料庫、還原資料庫

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-menu.png" alt="搖桿選單：點下方齒輪旁的「設定」，不是「設定和幫助」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-style.png" alt="捲到「操作桿」，這裡有類型、大小、透明度及速度設定" />

<a id="joystick-cooldown"></a>
### 冷卻時間
- 傳送前，GPS JoyStick 畫面下方會顯示「距離」和「冷卻時間」；也可以用[冷卻計算器](https://cool.android.ovh/)估算。
- **冷卻時間結束前，不要在新位置做遊戲裡的有效動作**（例如抓寶可夢、轉補給站、狩獵魔物、採集），否則可能被系統判定異常。
- 跨國移動，或忘記上次的位置時，直接等 2 小時再操作。

<a id="import-gpx"></a>
### 匯入 GPX 路徑檔案
GPX 是預先畫好的路線檔。匯入後，搖桿可以自動沿著路線走，不必一直推搖桿。只想固定在一個地點的話，可以跳過這段。

如果「路徑」頁顯示「這什麼都沒有…」，表示還沒存入路線。點左上角返回，再照下面的步驟匯入。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-empty.png" alt="「路徑」還是空的時候，先按左上角返回，再匯入 GPX" />

1. 打開 PoGo管理器，點下方的「捷徑」，往下滑到「寶可夢相關捷徑」→「全球 AI 整合 GPX 路徑檔」。跳出「即將開始下載」時點「確定」，等下載完成。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx.png" alt="在管理器「捷徑」往下滑，點左欄「全球 AI 整合 GPX 路徑檔」" />

2. 打開 GPS JoyStick，點左上角的 ☰ →「GPX匯入/匯出」→「匯入」。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-menu.png" alt="搖桿選單：「GPX匯入/匯出」用來匯入，完成後到「路徑」查看" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-import.png" alt="選「匯入」，不是「匯出」" />

3. 如果已經在「下載項目」，直接找檔案。看到「最近」或其他資料夾時，點左上角的 ☰ →「下載項目」。

   <img width="238" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-drawer.png" alt="在「選擇檔案開啟位置」點「下載項目」" />

4. 點剛才下載、檔名結尾為 `.gpx` 的路徑檔。

   <img width="380" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-target.png" alt="點剛才下載、檔名結尾為 `.gpx` 的路徑檔" />

5. 回到「GPX匯入」，點「路徑」那一列。右邊的數字是檔案裡的路徑數量，會隨檔案版本改變。**這時還沒有匯入。**

   <img width="354" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-preview.png" alt="GPX 匯入預覽：點「路徑」這一列，右邊的數字是檔案裡的路徑數量" />

6. 要把整份檔案匯入，點清單右下角綠色的下載圖示，再選「添加所有路由」。不要點每條路線右邊的「＋」。

   <img width="255" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-records.png" alt="路線清單：右下角綠色的下載圖示是整批匯入，右側的加號則是單一路線" /> <img width="313" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-choice.png" alt="要匯入整份檔案，點「添加所有路由」；不是「從全部創建路線」" />

7. 匯入完成後，點左上角的 ☰ →「路徑」，可以看到剛匯入的路線。
8. 照[啟動搖桿](#start-joystick)的「沿著路線移動」，選剛匯入的路線，按「開始」。

> 寶可夢哪些動作要等冷卻、哪些不用，請看下方的[冷卻計算](#cooldown)。

<a id="location-mode"></a>
### 切換實體位置與虛擬位置

先關閉遊戲，手機的「位置」保持開啟。

- **實體位置（跟著手機走）**：回到 GPS JoyStick 按「停止」關閉搖桿，再**開啟**「提高定位精確度」。只回到桌面或隱藏搖桿，不算停止。
- **虛擬位置（用搖桿移動）**：先**關閉**「提高定位精確度」，再回到 GPS JoyStick [選好地點或路線，按「開始」](#start-joystick)。

**在哪裡切換？** 打開 PoGo管理器 → 下方「捷徑」→ 右邊的「定位精確度」→ 切換「提高定位精確度」。下圖是關閉的狀態。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-shortcuts.png" alt="選「捷徑」後點右欄「定位精確度」，不是左邊的「定位設定」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location.png" alt="Nothing 的「提高定位精確度」開關，圖中已關閉" />

切換後，先打開地圖確認位置，再開遊戲。遊戲權限裡的「使用精確位置」是另一個開關，兩種模式都要保持開啟。

---

<a id="pokemod"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/pokemod_icon.png" alt="Pokemod 圖示" /> Pokemod
可以顯示寶可夢的 IV（個體值），讓捕捉、投球、送禮更方便。

- **Pokemod 屬於注入式輔助軟體，使用可能有風險，請自行評估。**
- 建議先完成遊戲的新手教學，再開啟各項功能。

### 使用
1. 第一次打開 Pokemod 會先自動下載更新，接著出現「歡迎」畫面。已經有帳號點「登入」，第一次使用點「註冊」。用免費版（Lite）不用點「獲取專業版」。

   下圖是紅米第一次打開 Pokemod 時的畫面。已經登入的手機不會看到這一頁。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pokemod.png" alt="Pokemod 歡迎頁：紅框內是「登入」與「註冊」，下方另有「獲取專業版」" />

2. 登入後，點畫面下方綠色的 **「啟動服務」**（START），等 Pokémon GO 自動開啟。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/mi11-pokemod-start.png" alt="Pokemod 登入後，點下方綠色的「啟動服務」" />

<a id="pokemod-joystick"></a>
### 使用 GPS JoyStick 時，先關閉 Pokemod 的原生搖桿

新版 Pokemod 預設會開啟原生搖桿。兩套搖桿同時開著，可能會互相干擾，讓定位跳來跳去。**只用 Pokemod 內建搖桿的話，可以跳過這段。**

1. 在寶可夢地圖點下方正中間的 **精靈球**，再點選單右上角的 **「POKEMOD」**。

   <img width="146" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/mi11-pokemod-ball.png" alt="遊戲地圖下方正中間的精靈球" /> <img width="266" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/mi11-pokemod-menu.png" alt="寶可夢選單右上角：點「POKEMOD」開啟設定" />

2. 往下滑到 **「搖桿」**，下方寫著「在地圖上顯示原生步行搖桿」。下圖的開關是綠色，表示還開著。點一下右邊的開關，**變成灰色就關好了**。如果本來就是灰色，不用再點。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/mi11-pokemod-joystick.png" alt="圖中「搖桿」仍是開啟狀態；點紅框內的綠色開關即可關閉" />

3. 點下方的「×」關閉設定，回到地圖後用 GPS JoyStick 移動。

### 免費版（Lite）功能

| 功能名稱 | 說明 |
| --- | --- |
| Built-in Joystick（原生搖桿） | 可匯入 GPX 路線。和 GPS JoyStick 擇一使用 |
| Encounter Stats | 在捕捉畫面顯示寶可夢的 IV |
| Show IVs in Inventory | 在寶可夢列表的名稱旁顯示 IV |
| Perfect Throw | 隨機投出 Excellent 曲球、取回投失的球，並防止寶可夢攻擊或跳動 |
| Headshot | 每一球都打中寶可夢中心，不必瞄準 |
| Encounter Tweaks | 略過進入捕捉畫面和捕捉成功的動畫 |
| Instant Catch | 捕捉成功後直接回到地圖 |
| Block Non-Shiny Encounters | 點選野生寶可夢時，略過不是色違的寶可夢。只會在點選時判斷，不會主動找色違 |
| First Aid Kit | 略過部分對話和獎勵畫面，並可把更新頻率提高到 144 FPS |
| Inventory Tweaks | 批次傳送寶可夢。批次進化、淨化等進階操作要 Pro |
| Remove Buddy | 一鍵讓夥伴回到背包 |
| Swift Gift | 一鍵送禮、開禮，略過動畫 |
| Spawn Booster | 擴大寶可夢出現的範圍 |

### 付費版功能

<details id="進階版pro多出的功能">
<summary>進階版（Pro）：比免費版多了哪些功能？</summary>

| 功能名稱 | 說明 |
| --- | --- |
| Shiny Scanner | 在地圖上顯示附近的色違、高 IV 等目標並通知，可傳送或複製座標 |
| Live Feed | 地圖上的即時寶可夢清單，可篩選並一鍵傳送 |
| vPGP Tweaks | 虛擬 GO Plus：自動抓寶可夢、自動轉補給站、自動補球 |
| Tap On Map | 在地圖上點一下就抓寶可夢或轉補給站 |
| Tap to Teleport | 在地圖上點一下就傳送 |
| Cooldown Tracker | 記錄冷卻時間，冷卻中防止誤丟球 |
| Raid Pack | 團體戰自動攻擊、閃避，並略過部分動畫 |
| Eggspresso | 用無限孵化器自動孵蛋 |
| Auto Quests、Quest Tweaks | 自動領取調查課題獎勵，顯示隱藏獎勵 |
| Transfer on Catch | 抓到後依 IV 或 PvP 排名自動傳送 |
| Magic Bag | 設定每種道具的保留數量，多的自動丟掉 |
| Mass Gift | 一次對多位好友送禮、開禮 |
| Tamagotchi | 自動照顧夥伴（餵食、拍照等） |
| Berry Master | 捕捉時自動餵指定的樹果 |
| Enhanced Radar Positioning | 在火箭隊雷達地圖上顯示幹部、手下類型和變隱龍的位置 |
| PvP Metrics | 顯示 PvP 排名資料 |
| Instant Loading、Performance Mode | 加快地圖載入；降低畫質以減少卡頓和發熱 |
| Incognito Mode | 在多數畫面隱藏你的訓練家名稱 |

</details>

<details id="旗艦版ultimate再多出的功能">
<summary>旗艦版（Ultimate）：比 Pro 多了哪些功能？</summary>

| 功能名稱 | 說明 |
| --- | --- |
| Auto-Grunt Battler | 自動尋找並打敗火箭隊手下 |
| Encounter Saver | 保留上一次的捕捉機會，之後再抓 |
| Cloud Backup | 把 Pokemod 設定備份到雲端 |
| Rootless Beta Access | 免 Root 測試版（仍在測試中） |

</details>

> 免費版也看得到部分 Pro 功能的開關，但要購買對應方案才能使用。各方案的完整功能請看 [Pokemod 功能表](https://pokemod.dev/features)，價格請看[寶可夢付費軟體購買指南](https://hackmd.io/@lokey0905/pokemon_paid)。

---

<a id="pgtools"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/pgtools_icon.png" alt="PGTools 圖示" /> PGTools 自動抓
可以自動掛機抓寶可夢，也可以自動轉補給站。

**PGTools 不適用：雙開版本（小米應用雙開、Island）和三星版本寶可夢。請使用一般版 Pokémon GO。**

**風險提醒（使用前請先評估）**
- 使用 PGTools 可能收到警告信（俗稱黑函），或被停權 7 天、30 天甚至永久封號，之後也可能被追溯處分。
- 寶可夢這幾年持續增加限制和上限，請先確認能接受風險，再決定是否使用和贊助。

### 使用

1. 打開 PGTools。如果跳出「有新介面」，點右下角藍色的 **「OK」**，等更新完成。沒有跳出提示就直接看下一步。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-update.svg" alt="「有新介面」提示：點右下角藍色的 OK" />

2. 要切換成繁體中文，點右下角「More」→「Language」→ 選台灣國旗 🇹🇼。已經是繁體中文就不用改。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-home.svg" alt="PGTools 6.1.8：左上角選 PAC，勾選「隱藏所有贊助功能」，下方是「開始」，右下角是 More" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-language.png" alt="點 More 選單裡的 Language，右側是目前語言" />

3. 點左上角的 **「PAC」**。只用免費版的話，建議勾選 **「隱藏所有贊助功能」**。上圖紅框裡的小圓圈還是空的，點一下就能勾選。之後想看贊助功能，再取消勾選即可。
4. 在「Start mode」選「捕捉和旋轉」。先檢查「傳送選項」和「道具背包選項」，確認想留的寶可夢和道具不會被自動送走或丟掉。
5. 按下方藍色的 **「開始」**。如果遊戲沒有自動開啟，再從桌面點一般版 Pokémon GO。功能沒反應時，請看 [PGTools 排錯](#pgtools-not-working)。

### 模式與贊助

- **PaC 的基本自動捕捉和轉補給站可以免費使用。** 看到黃色的「You need a PAC license」，只代表那一項需要贊助。
- 標示 <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" /> 的選項**限贊助者（Sponsor）使用**。
- 其他模式需要贊助，請展開下方的[贊助模式說明](#pgtools-paid)查看。
- 贊助方式請看官方 Discord 的 support-us 頻道，各方案價格請看[寶可夢付費軟體購買指南](https://hackmd.io/@lokey0905/pokemon_paid)。

### PaC（自動捕捉）完整功能
不確定怎麼設定的話，先用預設值。建議先檢查「傳送選項」和「道具背包選項」，避免傳送掉想留的寶可夢或丟掉想留的道具。這裡的「傳送」是把寶可夢傳送給博士，不是移動位置。

#### Catch Options / Pokéstop Spinning（捕捉選項／轉補給站）
- Silent Spin：點補給站時不進入轉牌畫面，直接轉補給站

#### Catching Mode（捕捉模式）
- Normal Mode：正常進入捕捉畫面後捕捉
- Fast Mode <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />：短暫進入捕捉畫面後快速捕捉
- Ultimate Mode <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />：不進入捕捉畫面，直接捕捉

#### Pokéball Options（球種設定）
- PokéBall Priority：設定使用球種的優先順序（預設為紅球）
- PokéBall Settings：設定球數的下限（Min）和上限（Max）
- 官方建議新帳號設為 Min 5／Max 350

#### Transfer Options（傳送設定）
- Transfer Filters：符合條件時自動傳送
- Evolve Before Transfer <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />：傳送前先進化（需要有足夠進化的糖果）

#### Pokémon Inventory Options（寶可夢背包設定）
- Mass Transfer：批次傳送，可設定是否包含色違、傳說、幻之寶可夢
- Show IV Instead of Name：用等級和 IV 取代寶可夢名稱

#### Item Inventory Options（道具背包設定）
- Items Management：保留指定數量，多的自動丟棄
- Items Warrior：保留指定數量，多的自動使用
- 數量設為 1000 就等於不限制（官方說明）

#### Egg Features（孵蛋）<img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />
- Enable Auto Hatch：自動孵蛋
- Hatch Settings：依蛋的種類設定要用哪種孵化器

#### Buddy Features（夥伴）<img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />
- Enable Buddy Feature：自動餵食、互動和照顧夥伴
- Feeding Type：選擇餵夥伴的食物

#### Quest Features（調查課題）
- Automatically Claim Quest Rewards <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" />：自動領取調查課題獎勵，並移除無法完成的課題
- Automatically Catch Pokémon in Quest：自動捕捉調查課題的獎勵寶可夢，避免堆到上限

#### Additional Options（其他設定）
- Discord Notify：達到上限時發送 Discord 通知（要先在 App 連結 Discord）
- Performance Enhancement：減少畫面渲染，降低卡頓和發熱
- Touch N' Go：丟球或轉補給站後快速回到地圖（Ultimate Mode 不受影響）
- Screen Options：Keep Screen On（螢幕常亮）、PGTools Feature（省電遮罩）、Proximity Sensor（遮住感應器時關螢幕）
- Delay Injection Time：啟動前的延遲時間（毫秒）
- Automatically Stop PaC：到達設定時間後自動停止（分鐘）

<a id="pgtools-paid"></a>
### 其他模式（需贊助）

只用 PaC 的話，可以略過這一段。想看其他模式的設定，點下面的名稱展開。

<details id="pag火箭隊需贊助">
<summary>PaG｜火箭隊</summary>

PGTools 在 6.1.7 版重新開放 PaG（官方 Discord 2026 年 12 月 8 日公告）。PaG 會實際和火箭隊對戰，會消耗傷藥和活力碎片。限時活動和價格請看官方公告與[付費軟體購買指南](https://hackmd.io/@lokey0905/pokemon_paid)。

**Attack / Catch Options（對戰／捕捉設定）**

- Decoy Scan：用坂木雷達找假手下（要先在遊戲內手動開啟）
- Grunt Catch Wait Time：捕捉前的等待時間（可以減少寶可夢逃跑）
- Grunt Attack Wait Time：打下一場火箭隊前的等待時間
- Skip Catch Screen：略過捕捉畫面，加快速度
- Catch Location：傳送到指定座標捕捉
- Catch by IV：符合指定 IV 才捕捉

**Base Scan Coordinates（掃描基準座標）**

- Default Scan：在兩組城市座標之間輪流掃描
- Preset Coordinates：內建的預設座標
- Base Switcher：依排程和時區切換座標

**Transfer / Inventory / Utility（傳送／背包／工具）**

- Purify Before Transfer：傳送前先淨化（色違、100 IV、傳說、幻之寶可夢預設不淨化）
- Mass Transfer：批次傳送
- Items Management／Items Warrior：道具保留和自動處理
- Egg Features：自動孵蛋和孵化器設定
- Buddy Features：自動照顧夥伴
- New Injector：改用新版注入器，可能減少閃退
- Performance Enhancement：減少畫面渲染
- Delay Injection Time：啟動前的延遲時間（毫秒）
- Tap to Teleport：在地圖上點一下就傳送
- Built-in Location：改用 PGTools 內建的定位（不使用外部搖桿）
- Automatically Stop PaG：到達設定時間後自動停止（分鐘）
- Screen Options：Keep Screen On、PGTools Feature、Proximity Sensor

</details>

<details id="pas狙擊需贊助">
<summary>PaS｜狙擊 100 IV 與色違</summary>

**Catch Options（捕捉選項）**

- Last caught location：啟動前 2 小時內玩過的話，建議手動輸入最後一次捕捉的座標
- Last caught time：配合上一項估算下一次可以捕捉的時間
- Delays：檢查下一隻和執行捕捉的延遲時間（毫秒）

**Filter / Catch Settings（篩選／捕捉設定）**

- Pokémon Filter List：最多可以設定 100 組 IV 條件
- Exclude list：不檢查的寶可夢
- Throw & Catch modifiers：調整投球和捕捉參數
- Pokéball priority：球種優先順序（官方建議高級球優先）

**Additional Options（其他設定）**

- Performance Enhancement：減少道路、補給站和特效的渲染
- Incognito Mode：隱藏訓練家名稱，以及截圖中的捕捉地點資訊
- Friend Tweaks：批次送禮和開禮
- Delay Injection Time：啟動前的延遲時間（毫秒）
- Built-in Location：改用 PGTools 內建的定位
- Automatically Stop PaS：到達設定時間後自動停止（分鐘）
- Screen Options：Keep Screen On、PGTools Feature、Proximity Sensor

</details>

<details>
<summary>PaR、PaH、PaK｜團體戰、孵蛋、搜尋變隱龍</summary>

- **PaR**：自動打團體戰。
- **PaH**：自動孵蛋。
- **PaK**：搜尋變隱龍。

</details>

### 補充
- 部分功能會受遊戲版本、伺服器機制和帳號狀態影響，實際能不能用以 PGTools 官方公告為準。

---

<a id="pokelist"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/pokelist_icon.png" alt="PokeList 圖示" /> PokeList 寶可夢列表
可以查詢滿 IV 寶可夢和火箭隊的座標。清單上有色違標記，也不代表你的帳號一定會遇到色違。[如何確認 IV 和色違？](#wild-iv)

### 傳送方式

| 選項 | 點選寶可夢後會做什麼 |
| --- | --- |
| Tele | 直接傳送 |
| Tele & Copy | 傳送並複製座標 |
| Only Copy | 只複製座標，不會移動 |

- 只用 [GPS JoyStick](#gps-joystick) 改定位：選「Tele」。
- 使用 [Pokemod](#pokemod) 的定位：選「Only Copy」，複製座標後再貼到 Pokemod 傳送。
- 其他模擬定位的傳送設定：點右上角的 ︙ →「模擬 GPS 定位設定」。

### 使用
- 點清單中的寶可夢，會依上面選的傳送方式傳送或複製座標。
- 想在遊戲畫面上使用：點左上角的「啟動服務」（Start Service），再點清單中的寶可夢。

### 顯示冷卻時間
點快捷列中的房子按鈕，會記住目前位置並計算冷卻時間，顯示在畫面上方。

沒有顯示的話，長按房子按鈕清除記住的位置，再點一次就會重新顯示。

### 自動狙擊
1. 點右上角的 ︙ →「自動狙擊設定」，開啟自動狙擊。
2. 依提示允許通知存取權。
3. 啟動服務，點「開始」，就會自動狙擊附近的寶可夢。

可以自行調整等待時間和偵測提示。自動點擊只有少數手機能用（可以自己試試），建議手動傳送。

---

<a id="wecatch"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/wecatch_icon.png" alt="WeCatch 圖示" /> WeCatch 寶可夢地圖
可以找附近的寶可夢、補給站和道館。

### 找寶可夢的步驟
1. 把地圖移到想找的區域並**放大**（地圖縮太小不會顯示寶可夢）。
2. 點下方的「神奇寶貝」，載入這個區域的野生寶可夢。
3. 點寶可夢圖示，複製座標，再貼到搖桿傳送過去。跨區移動前，請先確認[冷卻時間](#cooldown)。

### 功能介紹
畫面分成「上排快捷鍵」和「下排五個主功能按鈕」。

#### 上排快捷鍵（由左到右）
1. 收藏／關注清單：查看收藏的目標（需要先登入）
2. 帳號登入：登入後可以使用收藏清單和追蹤功能，並在不同裝置間同步
3. 過濾團戰：篩選道館和團體戰頭目
4. 過濾：篩選要顯示的寶可夢（可以依圖鑑分頁勾選）
5. S2：在地圖上顯示格線，把地圖分成一格一格的區域（S2 Cell），方便對照公園和道館的位置
6. 圖層開關：切換地圖上的範圍圈
7. 更多選單（︙）：展開或收起上排快捷鍵

> 想看公園附近的道館，可以開啟「搜尋 S2 Cell 與公園」，搭配「過濾團戰」和道館圖層。以前有玩家用格線推算 [VIP 團體戰](#ex-raids)的地點，現在不用為了等邀請函特地去打這些道館。

#### 下排五個主功能（由左到右）
1. 追蹤：追蹤特定 IV 和團體戰頭目
2. 天氣：顯示天氣圖層
3. 補給站：顯示補給站
4. 道館：顯示道館和相關資訊
5. 神奇寶貝：顯示寶可夢（可以搭配上方的過濾條件）

---

<a id="basics"></a>
## 飛人基本常識

<a id="wild-iv"></a>
### 雷達顯示 100 IV，為什麼我抓到的不同？

**100 IV（滿 IV）** 是指攻擊、防禦、HP 三項個體值都是 15。CP 是戰鬥力，光看 CP 高低，不能判斷是不是滿 IV。

- **帳號建議 30 等以上，再照雷達的 IV 狙擊。** 30 等以上的訓練家遇到同一隻野生寶可夢，IV、CP 和招式通常一致。未滿 30 等的話，看到的 IV、CP、招式和身高體重都可能和雷達不同。
- **色違要自己確認。** 就算朋友遇到色違，你點同一隻也可能是一般顏色。IV 和色違是兩回事。

**抓到後怎麼看？** 打開寶可夢的詳細資料，點右下角的選單，再點「調查寶可夢」。想一次找出所有滿 IV 的寶可夢，在寶可夢盒的搜尋欄輸入 `4*` 即可。[官方調查說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1120-appraising-your-pokemon/) ／ [搜尋條件](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1126-searching-filtering-your-pokemon-inventory/)

<a id="cooldown"></a>
## 冷卻計算

> 冷卻計算和卡怪技巧整理自飛人社群的經驗（資料來源：[飛人基本常識](https://www.facebook.com/groups/110722022999876/permalink/600848313987242/)），不是遊戲官方公布的規則。

**有效動作**是會讓遊戲記下你位置的操作，例如抓寶可夢（丟球後寶可夢逃跑也算）、轉補給站、打道館。做了有效動作後，要等冷卻時間到了，才能到遠處做下一個有效動作。

### 需要重新計算冷卻時間的動作（有效動作）
1. 捕捉寶可夢（包含暗影寶可夢）
2. 攻打道館
3. 讓寶可夢進駐道館
4. 轉道館或補給站的轉盤
5. 人在道館現場，幫道館內的寶可夢補血
6. 團體戰打完後進入捕捉畫面，丟球或捕捉頭目

### 不需要重新計算冷卻時間的動作
1. 只傳送，沒有做任何有效動作
2. 點開野生寶可夢（例如看是不是色違），但沒有丟球也沒有捕捉
3. 只走路孵蛋（或蛋孵化）
4. 強化、進化寶可夢，或使用道具
5. 領取調查課題獎勵（包含捕捉獎勵的寶可夢）
6. 送禮或拆禮物
7. 購買寶可幣或商店的禮包
8. 和其他玩家交換寶可夢
9. 進行 GO 對戰聯盟（包含領取獎勵和捕捉獎勵寶可夢）
10. 遠端餵食自己在道館的寶可夢
11. 捕捉每日驚喜的寶可夢（寶可夢周圍是實線圓圈）
12. 放誘餌模組（俗稱灑櫻花）。放完不要轉那個補給站
13. 捕捉快拍時亂入的驚喜寶可夢（例如圖圖犬）
14. 領取贊助商（白色）氣球的獎勵
15. 為了彩粉蝶的收藏家獎牌，連續捕捉粉蝶蟲
16. 捕捉變隱龍（沒有轉補給站的情況下）
17. 參加寶可夢補給站選秀會
18. 點擊獲得基格爾德・細胞（路上沒有抓寶可夢或轉補給站）

### 冷卻時間快速查詢
[冷卻計算器](https://cool.android.ovh/)，也可以在 PoGo管理器的「捷徑」→「工具與捷徑」→「位置冷卻計算機」打開。

#### 使用教學
1. 在「座標 1」輸入最後一次做**有效動作**的位置（最後抓寶可夢、轉補給站、打道館的地方）。
2. 在「座標 2」輸入接下來要去的位置。
3. 不知道座標的話，可以從地圖 App 複製經緯度，或按「取得裝置位置」帶入目前位置。
4. 距離欄會自動算出公里數，也可以手動修改後按「計算」。
5. 看結果中的「遊戲冷卻」時間，**倒數結束前不要做任何有效動作**。

#### 怎麼看結果
- **「遊戲冷卻」**：需要等待的時間，飛人最重要的數字。
- **「真實移動」**：一般交通工具的參考時間，不是遊戲判定的時間。
- 接近或超過 2 小時的話，直接等滿 2 小時最保險。

#### 注意事項（必看）

- 跨國移動直接等滿 2 小時。同一個國家內距離也可能很遠，不確定時先用冷卻計算器算一下。
- 冷卻時間從**這個帳號**冒險筆記裡最後一筆有效動作開始算。
- **攻打、佔領道館不會記在冒險筆記裡。** 有多個帳號的話，建議關遊戲前轉一下補給站或抓一隻路邊的寶可夢，讓冒險筆記記下最後的位置。
- **冷卻中不小心做了有效動作，冷卻時間不用重新算。** 但這種情況次數一多，很可能收到警告信，或被暫時鎖帳。

**無國界打團體戰：** 從進場挑戰頭目到打完，前後都不做任何有效動作。打贏並領完獎勵後，如果頭目不是想抓的，一顆球都不要丟，直接離開捕捉畫面，就可以馬上飛往下一座道館。

## 卡怪技巧

帳號還在冷卻時，遇到想抓的野生 100 IV 寶可夢，可以用「卡怪」把寶可夢留在捕捉畫面，等冷卻時間到了再抓。

### 操作方式
1. 點選想抓的寶可夢，進入捕捉畫面。
2. 關閉網路或開啟飛航模式，之後不要再碰遊戲畫面。
3. 等冷卻時間到了，再打開網路或關閉飛航模式。
4. 等捕捉畫面左上角偵測 GPS 的圈圈不再一直出現，就可以開始捕捉。

卡住捕捉畫面後，寶可夢還是可能逃跑；重新連線後如果直接回到地圖，這次卡怪就失敗了。卡怪很考驗手機的穩定度，第一次用可以先拿普通寶可夢試幾次。

<a id="ex-raids"></a>
## VIP 團體戰邀請函（EX，舊制）

**現在不用每週等 VIP 邀請函。** 以前在指定道館打贏團體戰，才有機會收到下一場 VIP 團體戰的邀請。官方在 2020 年 3 月[宣布暫停發送新邀請函](https://pokemongo-get.com/pokego01147/)，目前沒有恢復每週發放。

朋友傳來的[一般團體戰邀請](#raid-lobbies)不受這項變動影響。其他活動請看遊戲票券和官方公告標示的日期與時區。手機的日期、時間和時區建議設為自動，不要為了配合活動手動改時區。

<a id="soft-lock"></a>
## 抓不到寶可夢、轉補給站沒道具，就是軟鎖嗎？

**不一定。** 玩家常把遊戲暫時限制操作的情況叫作「軟鎖」。偶爾有一隻寶可夢逃跑，或轉一次補給站沒拿到道具，不能直接判定帳號被鎖。

1. **手動操作也沒反應：** 先看遊戲畫面上的提示。確認網路、定位是否正常，寶可夢盒和道具包包還有沒有空間，補給站是不是剛轉過。
2. **只有「出遊捕捉器」停了：** 點地圖上的圖示，查看[出遊捕捉器](#explorer-gadget)的進度和每日上限。
3. **只有 PGTools 顯示達到上限：** 先看[「統計選項」的捕捉數量設定](#pgtools-limit)。這和遊戲本身的限制是兩回事。

<details>
<summary>飛人社群紀錄：捕捉與轉補給站的上限和建議用量</summary>

| 項目 | 每日 | 每週 |
|---|---:|---:|
| 捕捉寶可夢 | 4,800 隻 | 14,000 隻 |
| 轉補給站 | 1,200 次 | 7,000 次 |

達到上限會被軟鎖，從最後一次達到上限的時間起算，約 24 小時解除。可以看冒險筆記最後一筆捕捉或轉補給站的時間。

**建議用量：**
1. **每天掛機的玩家：** 每天抓 800～900 隻，補給站轉到球數足夠就好。
2. **不常掛機的玩家：** 每天抓 1,000 隻，補給站 1,200 轉以內。

上限數字是飛人社群早期測得的，2026 年也有[玩家回報](https://www.reddit.com/r/TheSilphRoad/comments/1t8x39x/daily_4800_catch_cap_seems_to_be_broken_or_changed/)實際狀況和這張表不同。

</details>

## 夥伴、好友與道館獎勵

### 🍬 夥伴糖果

點地圖左下角的夥伴頭像，看還差幾公里能拿到下一顆糖果。每種寶可夢需要走的距離不同，夥伴進入「欣喜若狂」時，所需距離會縮短。[官方夥伴說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1131-buddy-adventure/)

> ⚠️ **目前不建議大量刷糖。** 先前已有大量帳號因為刷糖被封鎖的案例。用搖桿或路徑檔走路累積糖果、用輔助軟體自動抓怪時，都不要長時間大量刷，捕捉量請參考[軟鎖段落](#soft-lock)展開後的「建議用量」。

<a id="trades"></a>
### 🔁 一般交換、特殊交換和遠距交換

- **面對面交換：** 兩人要在附近。平常一天約可交換 100 次，特殊交換通常一天 1 次，活動期間可能增加。[交換次數整理](https://bulbapedia.bulbagarden.net/wiki/Trade_%28GO%29)
- **特殊交換：** 傳說、色違、對方圖鑑還沒登錄的寶可夢等，都可能算特殊交換。按「確認」前，先看畫面提示和要花多少星塵。[官方交換說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1143-trading-pokemon/)
- **遠距交換：** 和同一位朋友累積 180 點朋友點數，成為「正港好朋友＋」後，可以遠距交換 1 次。用完後要再和這位朋友累積 90 點，才有下一次機會。每位訓練家每天最多進行 1 次遠距交換，不占特殊交換次數。[官方遠距交換說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/861-trading-remotely/)

### 🎁 友情禮物

- **送不出去？** 每天只能送同一位朋友 1 份。昨天送的那份如果對方還沒拆，今天也不能再送。[官方送禮說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1139-sending-receiving-gifts/)
- **還有禮物卻不能拆？** 平常每天可開啟 [30 份](https://bulbapedia.bulbagarden.net/wiki/Gift_%28GO%29)。活動或 GO Pass 獎勵可能提高上限。轉補給站拿到幾份、能送幾份、能拆幾份是分開計算的。

<a id="lucky-friends"></a>
### 🌟 怎麼變成亮晶晶好朋友？

**和每位正港好朋友每天各有一次機會。**

1. 先和對方累積 [90 點朋友點數](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1138-friend-list-friendship-levels/)，成為「正港好朋友」。
2. 每天第一次和這位朋友互動，例如打開對方的禮物或一起打團體戰，就有機會變成「亮晶晶好朋友」。今天已經拆過他的禮物，再一起打團體戰不會多一次機會。換另一位正港好朋友，則另外計算。[每日互動說明](https://pokemongo.com/zh-Hant/news/marchupdate2019?hl=zh_hant)
3. 成功時雙方都會收到通知。下一次你們交換寶可夢，兩隻都會變成亮晶晶寶可夢。交換後亮晶晶狀態就會解除，之後還有機會再次觸發。[官方亮晶晶好朋友說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1142-lucky-friends/)

訓練家達到 [70 等](https://pokemongo.com/zh-Hant/news/pgo-leveling-update-details-2025)會提高機率，不用等到 70 等才能觸發。「正港好朋友＋」也能成為亮晶晶好朋友，遠距交換同樣適用。

<a id="gym-coins"></a>
### 🏦 道館寶可幣

**看寶可夢回來的那一天，所有道館合計最多 50 枚。** 同一隻守了好幾天，也不會按天數補發。[官方防禦獎勵說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1173-why-didn-t-i-receive-the-50-coin-defender-bonus/)

- 同一個帳號最多同時防守 20 座道館。每守滿 10 分鐘可累積 1 枚，守滿 8 小時 20 分鐘可累積 50 枚，等寶可夢回來才會收到。[道館計算方式](https://db.pokemongohub.net/items/poke-coin)
- 例如今天第一隻回來拿了 30 枚，第二隻就算守了整天，今天也只能再拿 20 枚。

---

<a id="faq"></a>
## 常見問題

**先看地圖有沒有顯示。** 如果紅色提示有寫（11）或（12），直接照數字選。

<img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-go-11-empty-map.png" alt="錯誤 11：無法取得 GPS 訊號，下方沒有道路" /> <img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-go-12-visible-map.png" alt="錯誤 12：無法偵測目前位置，下方還看得到道路輪廓" />

| 你看到的畫面 | 先看這一段 |
|---|---|
| 沒地圖：先查裝置定位和「使用精確位置」 | [錯誤 11](#error-11) |
| 有地圖，開搖桿才出錯：可能偵測到模擬定位 | [錯誤 12](#error-12) |
| 地圖正常，但角色又跳回實際位置 | [定位跳回](#location-jumps-back) |

---

<a id="error-11"></a>
### 錯誤 11｜無法取得 GPS 訊號（11）

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-go-11-empty-map.png" alt="錯誤 11：紅色提示下方一片空白，沒有道路" />

**沒有地圖，或上方出現（11）**，先檢查手機定位和寶可夢的位置權限。第一次設定也從這裡開始。

> **已經允許定位，還是找不到位置？** 只允許「大概位置」（模糊定位）也可能造成錯誤 11。請到遊戲的「權限」→「位置」，開啟 **「使用精確位置」**。這跟手機的「Google 定位精確度」是[兩個不同的設定](https://support.google.com/android/answer/6179507?hl=zh-Hant)。

1. **開啟裝置定位。** 打開 PoGo管理器 → 下方「捷徑」→ 左邊的 **「定位設定」** → 開啟「使用位置資訊」。也可以從螢幕上方往下滑，開啟「位置」。這一步不用點右邊的「定位精確度」。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location-settings.png" alt="PoGo管理器下方點「捷徑」，再點左邊的「定位設定」" /> <img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-device-gps.png" alt="手機的「位置」設定：「使用位置資訊」已開啟" />

2. 在 PoGo管理器下方點「寶可夢」，找到要玩的那張卡片，點右上角的 ︙ →「管理」。也可以長按桌面的遊戲圖示 →「應用程式資訊」。**一般版、三星版和小米分身要分別設定。**

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-menu.png" alt="點 Pokémon GO 卡片右邊的「︙」，再選「管理」" />

3. 點「權限」（紅米叫「應用程式權限管理」）→「位置」，選「僅在使用該應用程式時允許」。還沒授權時，「位置」會列在「不允許」下面，點「位置」這兩個字就好，不是右邊的 ⓘ。

   <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-info.png" alt="在 Pokémon GO 的「應用程式資訊」點「權限」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-permissions.png" alt="點「位置」文字，不要點右邊的資訊圖示" />

4. 有「使用精確位置」開關的話，把它打開。回到遊戲，確認地圖有載入並顯示你的位置。

   <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-location.png" alt="Pokémon GO 使用時允許定位並開啟「使用精確位置」" />

> ⚠️ **修改定位時請注意：** 選「一律允許」後，即使切到背景，遊戲仍可讀取位置。切換實體與虛擬位置時，遊戲可能偵測到位置異常。只在遊戲開著時玩，選「僅在使用該應用程式時允許」即可。

<details>
<summary>紅米／MIUI：從「應用程式權限管理」進入</summary>

下圖是紅米 Note 13 Pro 5G（MIUI 14／Android 13），紅框是要點的地方，最後一張是還沒授權的畫面。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pogo-info.svg" alt="Pokémon GO 應用程式資訊：應用程式權限管理" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pogo-permissions.svg" alt="權限清單：點不允許下面的位置" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pogo-location.svg" alt="位置權限：選僅在使用該應用程式時允許" />

</details>

**開啟定位、設好權限後，還是顯示（11）？** 每做完一步就回遊戲確認，恢復正常就可以停了。

1. 重新開機。
2. 如果有用搖桿，確認選好地點後有按「開始」。搖桿已啟動的話，先按「停止」，再重新啟動。
3. 仍然顯示（11）的話，先確認自己還記得遊戲的登入方式，再[重新安裝寶可夢](#update-pogo)並重新開機。

> **錯誤 11 到這裡就好。** 如果還是（11），請截圖給賣場客服，不用接著做錯誤 12 的步驟。 [↑ 回到問題選單](#faq)

---

<a id="error-12"></a>
### 錯誤 12｜無法偵測目前位置（12）

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-go-12-visible-map.png" alt="錯誤 12：上方顯示無法偵測目前位置，下方仍可見街道輪廓" />

**有地圖，卻跳出（12）**，在這套搖桿環境下，代表遊戲偵測到模擬定位（Mock Location）。先檢查下面的遊戲清單，不用重做錯誤 11 的步驟。

1. 從螢幕左上角往下滑，點通知欄的 **「LSPosed 已載入」**。如果通知收在「Android 系統」裡，先點右邊的箭頭展開。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-notice.png" alt="紅米通知欄：點「LSPosed 已載入」開啟管理員" />

2. 點下方拼圖圖示 **「模組」**，再點 **「Hide Mock Location」**（藍底、戴眼鏡的圖示）。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-tab.png" alt="LSPosed 下方的拼圖圖示「模組」" /> <img width="313" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-mock.png" alt="模組清單：選 Hide Mock Location" />

3. 確認 **「啟用模組」** 已開啟。往下找 **Pokémon GO**，右邊的方框要打勾。**有雙開就要勾兩個**，下圖是兩個都勾好的樣子。

   <img width="306" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-pogo-both.png" alt="Hide Mock Location：啟用模組已開啟，一般版和三星版 Pokémon GO 都已打勾；右上角是更多選單" />

4. **找不到寶可夢，或雙開卻只看到一個？** 點右上角 **︙ →「隱藏」→ 取消勾選「遊戲」**。這裡的「遊戲」要留空，回到第 3 步的清單才看得到遊戲。其他選項不用改。

   <img width="194" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-hide.png" alt="右上角選單：點「隱藏」" /> <img width="190" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-show-games.png" alt="隱藏選單：「遊戲」前的勾已取消，其他項目維持原狀" />

5. 確認勾選後，將手機重新開機，再打開寶可夢。雙開的話，兩個版本都要分別打開，確認不再顯示（12）。

找不到模組、仍少一個分身，或重開機後還是出現（12），請把模組或勾選清單的畫面截圖，連同手機型號和遊戲版本傳給賣場客服。

> **錯誤 12 到這裡就好。** 下方的「定位跳回」是另一種狀況。 [↑ 回到問題選單](#faq)

---

<a id="location-jumps-back"></a>
### 定位跳回｜沒有錯誤代碼，角色卻跳回實際位置

地圖載入正常，角色也到了搖桿設定的地點，卻又跑回手機所在的位置。請依序檢查下面三項：

1. **只開一套搖桿。** 同時開了 GPS JoyStick 和輔助軟體內建的搖桿，位置會互相搶。只留一套。
2. **關閉 GPS JoyStick 的「啟用間接模擬」。** 打開 GPS JoyStick，點左上角的 ☰ →「設定」，往下滑找到「啟用間接模擬」並關閉。下圖是已經關閉的樣子。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-options.png" alt="搖桿的「啟用間接模擬」；這張圖開關已關閉" />

3. **關閉手機的「Google 定位精確度」、Wi-Fi 掃描和藍牙掃描。** 這三項任何一項開著，模擬定位都可能跳回真實位置。
   - 打開 PoGo管理器時，如果跳出「建議調整定位服務設定」，畫面會列出這三項目前是開啟還是關閉。按「前往設定」，把開啟的項目關掉。
   - 沒跳出提示時，照[切換定位模式的圖解](#location-mode)關閉「提高定位精確度」，或點 PoGo管理器右上角的齒輪 →「定位設定」→「定位精確度捷徑」。
   - Wi-Fi 掃描和藍牙掃描不在這一頁，請在手機「設定」搜尋「Wi-Fi 掃描」和「藍牙掃描」關閉。關掉這兩項，不影響平常使用 Wi-Fi 和藍牙。

> 「Google 定位精確度」是整支手機的設定；遊戲自己的「使用精確位置」權限是另一個開關。**遊戲的權限頁有「使用精確位置」的話，要保持開啟**（部分手機沒有這個開關）。

**定位跳回的檢查到這裡結束。** [↑ 回到問題選單](#faq)

---

<a id="samsung-game-icon"></a>
### 三星｜遊戲已安裝，桌面卻找不到圖示

先打開 **「遊戲中心」**（Gaming Hub／Game Launcher）。如果在裡面找得到遊戲，通常只是圖示被隱藏，不用重新安裝。

1. 在「遊戲中心」點「更多」→「設定」。下圖是遊戲中心 6.0，點右下角的 ☰；新版則在右上角點 ︙。

   <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-game-settings.png" alt="三星遊戲中心：先點右下角的三條線，再點齒輪「設定」" />

2. 點「顯示遊戲應用程式」→ **「遊戲中心與主螢幕及應用程式螢幕」**。下圖是更改前的畫面，請選上方紅框那一項，不是已勾選的「僅遊戲中心」。

   <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-game-icons.png" alt="三星：點「顯示遊戲應用程式」，選上方的「遊戲中心與主螢幕及應用程式螢幕」" />

3. 回到主螢幕往上滑，找到遊戲圖示。若桌面還沒有捷徑，長按圖示 →「新增至主螢幕」。

找不到「顯示遊戲應用程式」？使用其他桌面程式時可能沒有這個選項。可對照[三星的圖示設定教學](https://www.samsung.com/tw/support/apps-services/what-to-do-if-installed-game-icons-do-not-appear-on-the-home-and-apps-screen/)。

---

<a id="samsung-floating"></a>
### 三星｜一進遊戲，搖桿或其他懸浮視窗就消失

**在桌面看得到，進遊戲才消失**，先檢查「優先模式」。它可能會關閉其他 App。以下選一種方式，確認已開啟才關閉：

- **還沒進遊戲：** 打開「遊戲中心」，在首頁「我的遊戲」下方找「優先模式」，就在「遊戲音效」右邊。

  <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-priority-home.png" alt="三星遊戲中心首頁：右邊是「優先模式」，左邊是「遊戲音效」" />

- **已經在遊戲裡：** 從螢幕頂端往下滑，點通知欄的「遊戲加速器」（Game Booster）。使用三鍵導覽時，也可以從底部往上滑，點左下角的遊戲手把圖示。打開後，看左側的「優先模式」。

  <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-priority-game.png" alt="三星遊戲加速器：左側有電源符號的大按鈕是「優先模式」" />

回到 GPS JoyStick，確認搖桿已啟動，再進遊戲看搖桿是否還在。**如果桌面上也看不到搖桿**，先確認有按[「開始」](#start-joystick)，再到手機「設定」→「應用程式」→ 右上角 ︙ →「特殊存取權」，檢查搖桿能否顯示在其他 App 上層。

找不到「優先模式」？部分新版三星已把遊戲模式移至「設定」→「模式與日常行程」。可對照[遊戲加速器入口](https://www.samsung.com/tw/support/apps-services/know-more-about-the-game-booster-app/)與[新版遊戲模式](https://www.samsung.com/tw/support/apps-services/updates-to-game-booster-settings-and-features-on-the-samsung-galaxy-devices/)。

---

<a id="samsung-fullscreen-hint"></a>
### 三星｜進遊戲後，一直閃「此應用程式正在使用全螢幕」

這是三星的全螢幕操作說明。在遊戲裡閃太快，會按不到「確定」，改用 YouTube 按一次就好：

1. 打開 YouTube，隨便播放一部影片，點影片右下角的「全螢幕」。
2. 出現下圖的說明後，從手機充電孔那一側的螢幕邊緣往內滑（手機直拿時，就是從最下面往上滑）。

   <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-fullscreen-swipe.png" alt="三星全螢幕說明：從螢幕最下面往上滑" />

3. 出現「確定」後，點 **「確定」**。只有滑動、沒點「確定」的話，回到遊戲還會繼續閃。

   <img width="320" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/samsung-fullscreen-confirm.png" alt="三星全螢幕說明：滑動後會出現「確定」，點下去才算完成" />

4. 回到寶可夢，確認提示不再出現。

**另一個方法：** 手機「設定」→「顯示螢幕」→「導覽列」→ 選「滑動手勢」，再重新打開遊戲。之後改回三個按鍵可能會再閃，到時再照上面的步驟按一次「確定」。

---

<a id="login-15"></a>
### 登入跳出 Error 15，或登入頁一片空白

登入 Pokémon GO 時，如果 Chrome 跳出 **Error 15** 或登入頁一片空白，請直接**清除 Chrome 的所有資料**，再重新登入。只清除快取和清除所有資料是不同的操作。

> ⚠️ **先確認要清除的是 Chrome，不是 Pokémon GO。** 這會清除這支手機上 Chrome 的本機資料，其他網站也可能需要重新登入。請先備份要保留的資料，確認自己記得登入方式。[清除儲存空間的影響](https://support.google.com/android/answer/7431795?hl=zh-Hant)

1. 打開手機「設定」→「應用程式」→「Chrome」。找不到時，先點「查看所有應用程式」。
2. 點「儲存空間」→「管理儲存空間」。如果畫面跟下圖一樣，點「儲存空間和快取」→ 左邊的 **「清除儲存空間」**，不是右邊的「清除快取」。

   <img width="250" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-chrome-info.png" alt="Chrome 應用程式資訊：點「儲存空間和快取」" /> <img width="289" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-chrome-storage.png" alt="Chrome 儲存空間：點左邊的「清除儲存空間」" />

3. 在 Chrome 的管理畫面點 **「清除所有資料」**，跳出確認視窗後按「確定」。
4. 重新開啟 Pokémon GO，選原本的登入方式再試一次。

若仍然無法登入，請先暫停重試，稍後再依[官方登入排錯](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1275-help-with-sign-in-issues/)檢查。

---

<a id="login-birthday"></a>
### 生日選錯，找不到 Google 或其他登入方式

如果你已滿 18 歲，第一次開遊戲卻把出生年份選得太晚，遊戲可能只顯示兒童帳號的登入方式。**還沒按「確定」就直接修正生日**；已經送出才需要看下面的步驟。

<img width="315" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pgo-birthday.png" alt="填入自己的出生年月日，按確定前先核對年份" />

> **先確認記得原本的帳號和登入方式。** 清除資料會登出遊戲，移除這支手機上的設定與下載內容。若還沒綁定帳號或不確定能不能登入，先別清除。

1. 打開 PoGo管理器，點下方「寶可夢」頁 → 正在使用的 **Pokémon GO** 卡片（一般版或三星雙開版本）。
2. 點卡片右上角 **︙ →「管理」**，確認畫面上是 **Pokémon GO**。有雙開的話，只處理選錯生日的那個版本。
3. 點「儲存空間和快取」→ **「清除儲存空間」**（部分手機叫「清除資料」）。確認要重設這個遊戲才按確定。只按「清除快取」不會重設生日選擇畫面。

   <img width="316" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-go-storage.png" alt="Pokémon GO 儲存空間：左邊是清除儲存空間，右邊是清除快取" />

4. 重開 Pokémon GO。如果再次出現生日畫面，填入**真實出生年月日**，再用原本的方式登入。

---

<a id="raid-lobbies"></a>
### 團體戰進不去：`error_max_lobbies_reached`

**這個訊息不等於你今天打太多場。** 依[玩家回報](https://www.reddit.com/r/TheSilphRoad/comments/1q91c6s/blackwhite_kyurem_raid_day_error_max_lobbies/)，熱門道館人多時，可能暫時沒有可加入的大廳。

1. 回到地圖，確認團體戰還沒結束，稍等一下再點同一道館。
2. 如果是朋友邀請，先問對方那一組是不是已經額滿或開打了。若邀請人是大廳裡唯一的人，且在其他人加入前就離開，原本的[邀請](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1177-inviting-friends-to-raid-battles/)就不能再用。
3. 若畫面明確寫著「已達每日遠距團體戰上限」，才是當天的遠距次數用完。平常每天最多 10 場，特殊活動期間可能調整。[官方遠距團體戰說明](https://scopelyexplore.helpshift.com/hc/zh-hant/5-pokemon-go/faq/1176-joining-battles-remotely/)

如果入場券被扣卻沒能參戰，請保留錯誤截圖和發生時間，聯絡遊戲客服。

---

<a id="pgtools-not-working"></a>
### PGTools 沒有功能，或部分功能異常

下圖是紅米上的 PGTools 6.1.8。照下面的順序檢查，**每做完一項就重新啟動 PGTools 和寶可夢測試**，恢復正常就不用再往下做。要改 PGTools 的設定前，先截圖記下原本的設定。

#### 1. 先做基本檢查

PGTools 官方建議，就算是老玩家，沒反應時也先把這 5 項做一次：

1. **關閉三個 App 的電池限制：** Pokémon GO、PGTools、GPS JoyStick 都要設定。長按 App 圖示 →「應用程式資訊」→「省電策略」或「電池」→ 選「無限制」或「不受限制」。
2. **關閉遊戲加速（Game Turbo）：** 小米、紅米、POCO 在「設定」上方搜尋「遊戲加速」，把它關閉，也不要讓它留在背景。
3. <a id="pgtools-art"></a>**解除 ART 更新：** ART 會在背景自動更新，更新後 PGTools 可能完全沒反應。
   - 先儲存手邊的工作，手機可能會自動重新開機。
   - 打開 PGTools → 選 **PAC** → 滑到最下面，展開 **APP OPTIONS**（應用程式選項）。
   - 找到 **「解除安裝 ART 更新」**，點右邊藍色的 **「卸載」**。手機自動重開機的話，等回到桌面再測試。

   <img width="319" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-art-update.png" alt="APP OPTIONS：最下面的「解除安裝 ART 更新」右邊是「卸載」" />

   如果按了沒有反應，就代表不是 ART 更新的問題，繼續下一項。

4. **清除背景程式：** 打開多工畫面（最近使用的應用程式），把所有 App 都關掉。
5. **重新開機一次。**

#### 2. 確認版本和贊助功能

1. 確認 PGTools 支援目前安裝的寶可夢版本（看[版本檢查與更新](#update-pogo)），正式版和測試版的支援版本可能不同。
2. 只有部分功能不能用的話，看那個選項旁邊有沒有 <img width="16" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/icon/coin-icon.png" alt="贊助圖示" /> 金幣圖示。有金幣圖示的功能，要贊助後才能使用。

#### 3. 有贊助授權：照這個順序啟動

1. **先準備定位：**
   - PaS、PaR、PaK 和 Data Hub：先開 GPS JoyStick，[選好地點按「開始」](#start-joystick)。
   - PaC：先在搖桿[載入 GPX 路徑檔](#import-gpx)。
2. 打開 Pokémon GO 並登入，等角色在地圖上站穩。
3. 到 PGTools 的授權頁按一次「切換遊戲帳號」，再回主頁按「開始」。按鈕已經是灰色的話，直接回主頁按「開始」。

> **授權使用限制：** 同一個授權，同一時間只能在一支手機上使用。PGTools 帳號可以在多支手機登入，但授權不能同時用。每天最多切換遊戲帳號 3 次，台灣時間隔天早上 8 點重設。

#### 4. 調整注入設定

打開 PGTools → 上方 **PAC** → 滑到接近底部，點 **ADDITIONAL OPTIONS**（其他選項）最右邊的箭頭。不是上面的「額外功能」，也不是最下面的「APP OPTIONS」。

<img width="318" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-panels.png" alt="PAC 下方兩個不同的選單：ADDITIONAL OPTIONS 調整功能，APP OPTIONS 才有 ART" />

- **一直閃退：** PGTools 目前還沒完全支援 Android 14 以上。往下滑到「Game log」下面，**勾選「新注入器」**，再把「注入前的延遲時間（毫秒）」依序改成 2000、3000、4000、5000 測試。手機是用 SmaliPatcher 隱藏模擬定位的話，也可以在 PGTools 主頁關閉「Hide Mock Location」再試。
- **沒有閃退，只是沒反應：** 「視覺偽裝」有打勾的話先取消。沒有閃退的手機和低階手機不用開「新注入器」，有打勾就取消。還是沒反應，把延遲時間改成 500～5000 之間試試看，沒改善就改回原來的數值。

<img width="317" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-additional.png" alt="ADDITIONAL OPTIONS：上方的視覺偽裝與下方的注入前的延遲時間" /> <img width="307" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-new-injector.png" alt="再往下滑，「新注入器」在「禁用遊戲日誌」下方，圖中是已勾選的狀態" />

#### 5. 昨天能用，今天突然不能用

1. 先關閉 GPS JoyStick，解除安裝 Pokémon GO 和 PGTools，再重新安裝。重新安裝前先確認帳號能重新登入，寶可夢的安裝方式看[重新安裝與更新](#update-pogo)。
2. 還是不行，用 VPN 連到日本、新加坡或香港再試。
3. 仍有問題，請附上手機型號、PGTools 和寶可夢的版本及錯誤截圖，聯絡 PGTools 官方。

---

<a id="pgtools-limit"></a>
### PGTools 一直顯示捕捉達到上限

1. 打開 PGTools → 上方 **PAC** → 展開 **「統計選項」**。先看「最高捕捉數量」是不是自己設的上限。上面還有「最高遭遇寶可夢數量」，兩者不同。
2. 想查看紀錄，往下滑到這一區最下面，點藍色 **Statistics page**（統計頁），或直接點主畫面左下角的 **「寶可夢資料」**。

   <img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-statistics.png" alt="展開統計選項，中間紅框是最高捕捉數量，最下方的藍色 Statistics page 可查看紀錄" />

3. 看「全紀錄」後面的數字。下圖是 **0**，所以 **Delete all**（全部刪除）是灰色的，不用再按。**有紀錄且確定不需要保留時**，才點 Delete all 清除。這個版本不用找「重置統計資料」按鈕。

   <img width="312" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pg-data.png" alt="寶可夢資料：全紀錄為 0，Delete all 呈灰色" />

> 這只會刪除 PGTools 的本機紀錄，不能解除[遊戲本身的限制](#soft-lock)。如果紀錄已經是 0，請保留提示截圖，不要反覆清除。

---

## 安裝與更新 Pokémon GO

<a id="update-pogo"></a>
### 版本檢查與一般更新
打開 PoGo管理器下方的「寶可夢」頁（寶可夢 APP 列表），往下拉可以重新整理。

1. 在上方的「目標 Pokémon GO 版本」選一個版本，下方會列出 PGTools、PGTools 測試版、Pokemod、PGSharp Root 是否支援這個版本。選好你要用的輔助軟體支援的版本（只選版本不會馬上更新遊戲）。
2. 點「查看全部支援版本」，可以看到遊戲最低可登入的版本和各輔助軟體的支援清單。
3. 看 Pokémon GO【寶可夢】卡片：「目前安裝版本」比「目標下載版本」舊時，按鈕會顯示「更新」，照下面的步驟更新。兩個版本一樣時，按鈕是「開啟 APP」，不用更新。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo.png" alt="Nothing 寶可夢頁：對照「目標 Pokémon GO 版本」和一般版的「目前安裝版本」" />

<a id="pogo-rename"></a>
**一般版更新：先把 `.apkm` 改成 `.apk`，再開啟安裝檔**

以下使用 PoGo管理器預設的 **PGTools 下載來源**。如果你開了「從 APKMirror 下載寶可夢」，請看[其他下載來源](#pogo-apkmirror)，不要照這裡改名。

1. 點 Pokémon GO【寶可夢】卡片的「更新」，跳出「即將開始下載」時按「確定」。
2. 網頁會自動下載更新檔。先看下圖紅框裡的檔名，已經是 `.apk` 就直接跳到第 4 步。若是 `.apkm`，先別點檔名，請點同一列最右邊的 **︙ →「重新命名」**。

   沒有「重新命名」？打開手機的「檔案」或「檔案管理」→「下載」，長按剛下載的檔案 →「重新命名」。

   <img width="392" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPage.png" alt="下載清單：找到剛下載的 arm64.apkm，點同一列最右邊的三個點" />

3. **只刪掉檔名最後一個 `m`**，讓結尾從 `.apkm` 變成 `.apk`，再按「確定」或「儲存」。如果跳出變更副檔名的提示，確認檔名正確後再同意。

   以上圖為例：`0.397.1-arm64.apkm` → `0.397.1-arm64.apk`。保留你下載的版本號，不用改成圖中的數字。

4. 點開改好檔名的 `.apk`。第一次出現「選擇開啟工具」時，選 **「Shizuku 安裝器」** →「一律採用」。如果直接出現更新畫面，繼續下一步。

   <img width="355" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPageChoose.png" alt="選擇 Shizuku 安裝器，再點「一律採用」" />

5. 確認畫面上是 Pokémon GO，勾選「設定安裝來源」，再點右下角的 **「更新」**。

   <img width="375" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPageInstall.png" alt="確認是 Pokémon GO，勾選「設定安裝來源」並點「更新」" />

6. 看到「已安裝應用程式」後，點 **「完成」**。回到 PoGo管理器的「寶可夢」頁往下拉，確認「目前安裝版本」已經是新版本。

   <img width="384" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPageInstallDone.png" alt="Pokémon GO 更新完成" />

7. **重新安裝或更新完成後，請把手機重新開機。** 若遊戲顯示（12），請看[錯誤 12：檢查 LSPosed 的勾選清單](#error-12)。

> **改名後還是打不開？** 先確認檔名最後只有一個 `.apk`，不是 `.apkm.apk`。如果仍無法安裝，請保留檔案，將檔名和錯誤畫面截圖給賣場客服。

<a id="pogo-apkmirror"></a>
**其他下載來源：APKMirror 的分割安裝檔不用改名**

如果已在 PoGo管理器右上角齒輪 →「Pokémon GO【寶可夢】相關設定」開啟「從 APKMirror 下載寶可夢」，下載到的 `.apkm` 請保留原檔名。到「寶可夢」頁最下方的「其他檔案下載」→「安裝 APKM 分割檔」，下載 [APKMirror Installer](https://www.apkmirror.com/apk/apkmirror/apkmirror-installer-official/apkmirror-installer-official/)，打開後選剛下載的 `.apkm` 安裝。

[舊版更新影片](https://www.facebook.com/share/v/EbXiibEdwAvraCRn/)（2024 年 11 月 19 日錄製）：檔名處理請以上方圖文步驟為準。

---

<a id="update-samsung"></a>
### 三星雙開版本寶可夢更新
1. 在寶可夢頁往下找到 **Pokémon GO【三星雙開版本】** 卡片。一般版和三星版是兩張不同的卡片，不要點錯。還沒有這張卡片的話，先看[初次安裝三星雙開版本](#install-samsung)。如果顯示「開啟 APP」，先核對版本，不必重新下載。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-samsung.png" alt="Nothing 上已安裝一般版與三星雙開版本，右側選單各自獨立" />

2. 需要更新時，在三星雙開版本的卡片點「更新」。跳出「即將開始下載」時，點視窗右下角的「確定」。視窗中間橘色的「DOWNLOAD APK」只是示意圖，不用點。下圖用紅米示範更新前的畫面。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-samsung.png" alt="三星雙開版本卡片顯示更新" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-samsung-confirm.png" alt="即將開始下載：點視窗右下角的確定" />

3. 進入網頁後往下滑，點「DOWNLOAD APK」或「下載 APK」按鈕。

   <img width="300" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPage_pokemonAres.png" alt="同一頁的上下兩段：上方核對 Pokémon GO（Samsung Galaxy Store），往下滑找 DOWNLOAD APK" />

4. 跳出廣告的話，點右上角或左上角的 X 關閉。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/apkmirror_AD.jpg" />

5. 下載更新檔。出現「檔案可能有害」時，確認檔名是寶可夢，再點「仍要下載」。

   <img width="386" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPageDialog.png" />

6. 下載完成後點開檔案，點「更新」。

   <img width="375" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPageInstall.png" />

7. 回到寶可夢頁往下拉，確認**三星版卡片**的「目前安裝版本」已經是新版本。
8. **更新完成後，請把手機重新開機。** 重開機後仍顯示錯誤 12，請看[無法偵測目前位置（12）](#error-12)。

> 一般版和三星版在手機設定裡都叫「Pokémon GO」。要檢查三星版的權限，請從三星版卡片點 ︙ →「管理」。下圖是紅米更新前三星版的應用程式資訊頁。兩個版本的版號可能相同，請看管理器的卡片名稱來分辨。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-samsung-info.svg" alt="三星版的應用程式資訊頁：核對版本並進入權限管理" />

---

### 小米雙開版本更新
- 想雙開的話，建議**優先使用三星雙開版本**。小米應用雙開會在系統建立一個新使用者，可能造成部分軟體不相容，或影響手機效能。
- 只適用小米、紅米、POCO 且使用 MIUI 或 HyperOS 的手機。
- 一般情況下，照[一般更新](#update-pogo)更新原本的寶可夢，雙開的寶可夢會跟著更新。

---

<a id="downgrade"></a>
### 寶可夢降版本
1. 在「目標 Pokémon GO 版本」選要安裝的版本。先點「查看全部支援版本」，確認這個版本不低於遊戲最低可登入版本，太舊的版本裝了也無法登入。

   <img width="388" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pogoManager_pokemonNewerVersion.png" />

2. 如果選的版本比手機裡的舊，「目前安裝版本」後面會出現「（版本過高）」，下載按鈕也會變灰無法點選。這時要先按「移除」把寶可夢解除安裝，才能安裝舊版本。

   <img width="338" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pogoManager_pokemonNeedDowngrade.png" />

3. 移除後，照[一般更新](#update-pogo)的步驟下載安裝選好的版本。

> - 移除寶可夢會清掉手機裡的遊戲資料，重新安裝後要再登入一次遊戲帳號，請先確認自己記得登入方式。
> - 只是不小心選錯版本的話，把「目標 Pokémon GO 版本」改回手機裡的版本就好，不用移除。

---

<a id="disable-auto-update"></a>
### 寶可夢版本過高與關閉自動更新
寶可夢的版本突然變得比輔助軟體支援的還新，通常是被 Play 商店自動更新了。關閉方法：

1. 點 PoGo管理器右上角的齒輪 →「Pokémon GO【寶可夢】相關設定」→「關閉 Play 商店自動更新」，再點「前往 Play 商店」。也可以自己打開 Play 商店，搜尋寶可夢，進入遊戲頁面。
2. 在遊戲頁面點右上角的 ︙。
3. 取消勾選「啟用自動更新」。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-preferences.png" alt="在「Pokémon GO【寶可夢】相關設定」中點「關閉 Play 商店自動更新」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-play-dialog.png" alt="選「前往 Play 商店」後，仍要在商店頁取消自動更新" />

進入 Play 商店後，確認「啟用自動更新」旁邊的方框沒有打勾。

<img width="345" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/playStoreDisableAutoUpdate.png" alt="Play 商店右上角選單：「啟用自動更新」未勾選" />

- 沒看到「啟用自動更新」的話，重新開機後再找一次。
- Play 商店顯示「未安裝」，或已經關閉自動更新，請照[寶可夢降版本](#downgrade)操作。

---

<a id="force-update"></a>
### 寶可夢版本強制更新
- 在寶可夢頁點「查看全部支援版本」，可以看到遊戲最低可登入的版本，以及各輔助軟體支援的版本。
- 如果輔助軟體支援的版本**低於**遊戲最低可登入版本，就要等輔助軟體團隊支援新版本，才能繼續使用輔助軟體。

  <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-versions.png" alt="展開支援版本清單後，先看 Pokémon GO 最低版本，再看各工具支援版本" />

- 下載更新檔失敗的話，可以先到 Play 商店更新寶可夢，再等輔助軟體支援。

---

<a id="install-samsung"></a>
### 初次安裝三星雙開版本
1. 非三星手機預設不能下載三星版本寶可夢。點 PoGo管理器右上角的齒輪 →「Pokémon GO【寶可夢】相關設定」，開啟「允許下載三星版本寶可夢」（下圖右邊是已開啟的樣子）。記憶體 4GB 以下的手機，也要開啟這個設定才會出現三星版的卡片。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-manager.png" alt="PoGo管理器「寶可夢」頁：下方切換分頁，右上角是設定齒輪" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-preferences-samsung.png" alt="「允許下載三星版本寶可夢」圖中已開啟，不用再按" />

2. 回到寶可夢頁，點三星雙開版本卡片的「下載」。還沒安裝三星應用商店的話，會提示要先下載；已經裝好的話，直接跳到第 6 步。
3. 進入網頁後往下滑，點「DOWNLOAD APK」或「下載 APK」按鈕。

   <img width="300" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/downloadPage_samsungStore.png" alt="同一頁的上下兩段：上方核對 Samsung Galaxy Store，往下滑找 DOWNLOAD APK" />

4. 跳出廣告的話，點右上角或左上角的 X 關閉。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/apkmirror_AD.jpg" />

5. 下載並安裝三星應用商店。
6. 回到寶可夢頁，照[三星雙開版本寶可夢更新](#update-samsung)的步驟下載安裝三星版寶可夢。

---

<a id="install-xiaomi"></a>
### 初次安裝小米雙開版本
- 想雙開的話，建議**優先使用三星雙開版本**。小米應用雙開會在系統建立一個新使用者，可能造成部分軟體不相容，或影響手機效能。
- 只適用小米、紅米、POCO 且使用 MIUI 或 HyperOS 的手機。

<details>
<summary>展開安裝步驟</summary>

1. 點 PoGo管理器右下角「捷徑」，往下滑，點「MIUI／HyperOS 應用雙開」。
2. 第一次進入會看到「應用程式雙開」介紹頁，點下方的「開啟雙開應用程式」。已經看到 App 清單的話，直接做下一步。

   <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-manager.svg" alt="首頁：右上角的設定齒輪與下方五個分頁" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-dual.svg" alt="在捷徑頁往下滑，找到 MIUI／HyperOS 應用雙開" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-dual-entry.svg" alt="首次進入 MIUI 應用程式雙開的介紹頁" />

3. 在清單找到 Pokémon GO，打開旁邊的開關。已經打開的不要關掉，關掉會刪除分身裡的遊戲資料。

   <img width="354" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pogoManager_shortCutsMIXSpaceSwitch.png" />

4. **安裝完成後，請把手機重新開機。** 重開機後仍顯示錯誤 12，請看[無法偵測目前位置（12）](#error-12)。

</details>

---

## 免責聲明

本免責聲明適用於本應用程式與其相關文件（以下合稱「本應用程式」）。使用本應用程式即表示你理解並同意以下條款。

### 中文
1. 關聯與標示
- 本應用程式與寶可夢、魔物獵人、皮克敏及其任何官方品牌、版權持有者或相關公司（如 Game Freak、The Pokémon Company、任天堂、CAPCOM、Niantic 等）均無關聯。

2. 版權與商標
- 本應用程式不包含任何官方遊戲資源，亦不主張擁有任何第三方商標或版權。任何未經授權的使用或侵權行為應由使用者自行負責。

3. 無保證
- 本應用程式以「現狀」與「可用為基礎」提供，不提供任何明示或默示保證，包括但不限於適售性、特定目的適用性與不侵權。

4. 責任限制
- 在任何情況下，本應用程式之提供者不對任何直接、間接、附帶、特殊或衍生性損害負責，包含但不限於資料遺失、商譽損失或服務中斷。

5. 外部連結
- 本應用程式可能包含第三方網站或資源連結。該等內容由第三方負責，本應用程式不保證其正確性、合法性或可用性，亦不負任何責任。

6. 使用者責任與法規遵循
- 使用者應自行確保使用本應用程式符合所在地之法律與相關規範，並自行承擔使用風險與後果。

7. 更新與變更
- 本應用程式可能不定期更新或變更內容，亦可能停止部分功能或全部服務，恕不另行通知。

8. 商業與第三方平台聲明
- 本應用程式內可能出現公司名稱、品牌識別或對外連結（如蝦皮賣場、Facebook 粉絲專頁、Discord 社群）僅作為開發者/營運者識別與資訊提供用途，不代表與任何遊戲官方或平台方存在授權、背書或合作關係。
- 交易、付款、退款、平台規則、帳號處分與內容審核等事項，依各第三方平台之條款與機制辦理；使用者應自行閱讀並遵循相關規範。

### English
1. Affiliation and Branding
- This application is not affiliated with Pokemon, Monster Hunter, Pikmin, or any official brand owners or related companies (e.g., Game Freak, The Pokemon Company, Nintendo, CAPCOM, Niantic).

2. Copyrights and Trademarks
- This application does not include any official game assets and does not claim ownership of any third-party trademarks or copyrights. Any unauthorized use or infringement is the user's sole responsibility.

3. No Warranty
- This application is provided "as is" and "as available" without any warranties, express or implied, including but not limited to merchantability, fitness for a particular purpose, or non-infringement.

4. Limitation of Liability
- Under no circumstances shall the provider of this application be liable for any direct, indirect, incidental, special, or consequential damages, including but not limited to data loss, loss of goodwill, or service interruption.

5. External Links
- This application may contain links to third-party websites or resources. Such content is provided by third parties, and this application does not guarantee its accuracy, legality, or availability, nor assume any responsibility.

6. User Responsibility and Legal Compliance
- Users are responsible for ensuring compliance with local laws and regulations and for all risks and consequences arising from use.

7. Updates and Changes
- This application may be updated or modified from time to time, and features or services may be changed or discontinued without notice.

8. Commercial and Third-Party Platform Statement
- Company names, brand identifiers, and external links in this application (such as Shopee stores, Facebook pages, and Discord communities) are provided only for developer/operator identification and informational purposes, and do not imply authorization, endorsement, or partnership with any official game publisher or platform.
- Transactions, payments, refunds, platform rules, account actions, and content moderation are governed by each third-party platform's own terms and mechanisms; users are responsible for reviewing and complying with those rules.
