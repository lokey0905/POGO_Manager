[← 返回使用說明總入口](https://hackmd.io/@lokey0905/POGOManager)

# <img width="32" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/mhn_icon.png" alt="" /> Monster Hunter Now 魔物獵人輔助功能使用說明
[TOC]

---

> [!WARNING]
> 修改定位和 MHNTools、HyliMods 等注入式工具都不是遊戲官方功能，可能導致遊戲異常、帳號受限或停權。目前已有部分玩家使用 MHNTools 被封禁，擔心被封禁的話，建議不要使用。付費版一樣有風險。

| 我想要… | 看這裡 |
|---|---|
| 第一次玩，先讓遊戲正常定位 | [定位權限設定](#mhn-permissions) |
| 改定位 | [啟動搖桿](#start-joystick) |
| 切回實體位置，或改用虛擬位置 | [切換定位模式](#location-mode) |
| [定位出問題？先看這裡](#faq) | [錯誤 11](#error-11) ／ [錯誤 12](#error-12) ／ [定位跳回](#location-jumps-back) |
| 三星手機 | [桌面找不到遊戲](#samsung-game-icon) ／ [進遊戲後搖桿消失](#samsung-floating) |
| 生日選錯，找不到 Google 登入 | [重新設定生日](#login-birthday) |
| 確認 MHNTools 支援哪一版遊戲 | [版本檢查與更新](#mhn-version-check) |
| 開始用 MHNTools | [啟動 MHNTools](#start-mhntools)、[英文選項對照](#mhntools-terms) |
| 比較付費方案和價格 | [魔物獵人付費軟體購買指南](https://hackmd.io/@lokey0905/mhn_paid) |

## 建議玩法

| 我想做什麼 | 需要的軟體 | 從哪裡開始 |
|---|---|---|
| 第一次玩、確認地圖載入 | MH Now | [設定定位權限](#mhn-permissions) |
| 手動選地點或走路線 | MH Now、GPS JoyStick | [啟動搖桿](#start-joystick) |
| 查看採集或狩獵輔助選項 | MH Now、MHNTools | [檢查支援版本](#mhn-version-check)，再看[啟動步驟](#start-mhntools) |

> **每次開遊戲的順序：** 先開 GPS JoyStick，選好地點並按「開始」→ 有用 MHNTools 的話再開它（會自動打開遊戲）→ 遊戲沒自動打開，才從桌面點 MH Now。只玩原版、不改定位的話，直接開 MH Now 就好。

---

<a id="mhn-permissions"></a>
## 定位權限設定
第一次玩，先確認遊戲本身能正常定位，再開搖桿或輔助工具。

1. **開啟裝置定位。** 打開 PoGo管理器 → 下方「捷徑」→ 左邊的 **「定位設定」** → 開啟「使用位置資訊」。也可以從螢幕上方往下滑，開啟「位置」。這一步不用點右邊的「定位精確度」。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location-settings.png" alt="PoGo管理器下方點「捷徑」，再點左邊的「定位設定」" /> <img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-device-gps.png" alt="手機的「位置」設定：「使用位置資訊」已開啟" />

2. 在 PoGo管理器下方點「魔物獵人」，找到 **MH Now【魔物獵人】** 卡片，點右上角「︙」→「管理」。也可以長按桌面的「MH Now」→「應用程式資訊」。
3. 點「權限」→「位置」。若「位置」在「不允許」下方，也能直接點進去。紅米／MIUI 的「權限」叫做「應用程式權限管理」。
4. 選「僅在使用該應用程式時允許」。有「使用精確位置」開關的話，記得開啟，不要只選「大概位置」。回到遊戲，確認地圖和自己的位置都有顯示。

下圖已經允許遊戲在使用時定位，並開啟「使用精確位置」。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-info.png" alt="長按 MH Now 查看「應用程式資訊」，再點「權限」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-permissions.png" alt="MH Now 的應用程式權限清單，點「位置」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-location.png" alt="MH Now 使用時允許定位，並開啟「使用精確位置」" />

<details>
<summary>紅米／MIUI：從「應用程式權限管理」進入</summary>

**紅米 Note 13 Pro 5G（MIUI 14／Android 13）**：紅框是下一步要點的地方。最後一張還沒授權，請點「僅在使用該應用程式時允許」。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-mhn-info.svg" alt="MH Now 應用程式資訊：應用程式權限管理" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-mhn-permissions.svg" alt="MH Now 的位置權限尚未開啟，點位置文字" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-mhn-location.svg" alt="MH Now 位置權限：點僅在使用該應用程式時允許，圖中尚未授權" />

</details>

<a id="mhn-background"></a>
### 關掉遊戲後也要累積距離嗎？

> ⚠️ **修改定位時請注意：** 選「一律允許」後，即使切到背景，遊戲仍可讀取位置。切換實體與虛擬位置時，遊戲可能偵測到位置異常。只在遊戲開著時玩，選「僅在使用該應用程式時允許」即可。

需要在背景累積距離或讓隨從艾路標記魔物，再到遊戲「設定」開啟「冒險同步模式」，依提示將位置權限改成「一律允許」。

---

<a id="mhn-version-check"></a>
## 版本檢查與更新

### 確認 MHNTools 支援哪一版遊戲
1. 打開 PoGo管理器下方的「魔物獵人」頁，往下拉重新整理。
2. 先看 **MH Now【魔物獵人】** 的「目前安裝版本」，再在上方「目標 MH Now 版本」選相同版本，查看 MHNTools 正式版和測試版是否支援。只選版本不會立刻安裝。
3. 點「查看全部支援版本」可以看到完整清單。顯示「尚未確認」代表目前查不到資料，請稍後再試，不要直接更新遊戲。
4. 下圖「目標下載版本」與「目前安裝版本」相同，所以顯示「開啟 APP」。第一個框是選版本，第二個框是查清單，卡片右邊「︙」可進入「管理」。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn.png" alt="在魔物獵人頁選目標版本、查看全部支援版本，遊戲卡片右邊有「︙」" />

> 正式版和測試版的支援版本可能不同。要改用測試版，點右上角的齒輪 →「MH Now【魔物獵人】相關設定」→ 開啟「使用 MHNTools 測試版」。

### 更新或重新安裝遊戲
1. 先在「目標 MH Now 版本」選 MHNTools 支援的版本。只玩原版、不用 MHNTools 的話，選最新版本就好。
2. 點 MH Now【魔物獵人】卡片的「下載」或「更新」，跳出「即將開始下載」時按「確定」。
3. 下載完成後點開檔案安裝，畫面和寶可夢相同，可以參考[寶可夢的更新步驟](https://hackmd.io/@lokey0905/pokemongo#update-pogo)。檔名結尾是 `.apkm` 的話，要用 APKMirror Installer 安裝：在魔物獵人頁往下找「安裝 APKM 分割檔」，下載 APKMirror Installer 後打開，選剛下載的檔案。
4. 回到魔物獵人頁往下拉，確認「目前安裝版本」已經更新。**安裝或更新完成後，請把手機重新開機。**

> 選的版本比手機裡的舊時，「目前安裝版本」後面會出現「（版本過高）」，下載按鈕也無法點選。只是選錯版本的話，把目標改回手機裡的版本就好。真的要裝舊版本，要先按「移除」解除安裝；移除會清掉手機裡的遊戲資料，之後要重新登入遊戲帳號，請先確認自己記得登入方式。

### 關閉 Play 商店自動更新
有搭配 MHNTools 的話，建議關閉自動更新，避免遊戲自己更新後，MHNTools 還沒支援新版本。

1. 在 Play 商店搜尋「Monster Hunter Now」，點遊戲名稱進入詳細頁。也可從 PoGo管理器右上角齒輪 →「MH Now【魔物獵人】相關設定」→「關閉 Play 商店自動更新」→「前往 Play 商店」。
2. 在遊戲頁面點右上角的 ︙，取消勾選「啟用自動更新」。管理器的捷徑只是幫你打開 Play 商店，還是要在商店裡取消勾選。

從 PoGo管理器進入時，點「關閉 Play 商店自動更新」→「前往 Play 商店」，不用更動「使用 MHNTools 測試版」。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-preferences-mhn.png" alt="魔物獵人的「關閉 Play 商店自動更新」在 MH Now 專屬區塊" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-play-dialog.png" alt="點「前往 Play 商店」才會開啟 MH Now 的商店頁" />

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

> GPX 路徑檔以寶可夢為主，沿途不一定有魔物或採集點。

<a id="location-mode"></a>
### 切換實體位置與虛擬位置

先關閉遊戲，手機的「位置」保持開啟。

- **實體位置（跟著手機走）**：回到 GPS JoyStick 按「停止」關閉搖桿，再**開啟**「提高定位精確度」。只回到桌面或隱藏搖桿，不算停止。
- **虛擬位置（用搖桿移動）**：先**關閉**「提高定位精確度」，再回到 GPS JoyStick [選好地點或路線，按「開始」](#start-joystick)。

**在哪裡切換？** 打開 PoGo管理器 → 下方「捷徑」→ 右邊的「定位精確度」→ 切換「提高定位精確度」。下圖是關閉的狀態。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-shortcuts.png" alt="選「捷徑」後點右欄「定位精確度」，不是左邊的「定位設定」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location.png" alt="Nothing 的「提高定位精確度」開關，圖中已關閉" />

切換後，先打開地圖確認位置，再開遊戲。遊戲權限裡的「使用精確位置」是另一個開關，兩種模式都要保持開啟。

---

<a id="start-mhntools"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/mhntools_icon.png" alt="" /> 啟動 MHNTools
只想用搖桿移動的話，可以跳過這段。第一次使用前，先確認 MH Now 能正常登入並看到地圖，再把遊戲關掉。

1. 要搭配搖桿的話，先[設定位置並按「開始」](#start-joystick)。
2. 從手機桌面打開 **MHNTools**（不是 MH Now）。也可以在 PoGo管理器的「魔物獵人」頁往下滑到「輔助軟體下載」，找到 MHNTools。已安裝就點「開啟 APP」，未安裝才點「下載」。如果要求登入，再依畫面提示操作。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-tools.png" alt="上方 MH Now 是遊戲，輔助軟體下載區的 MHNTools 才是工具" />

3. 在 MHNTools 主畫面按啟動按鈕，遊戲會自動開啟。如果 MHNTools 顯示正在執行，遊戲卻沒有打開，再從桌面點「MH Now」。
4. 進入遊戲後，找標題為「MHNTools.Net」的選單，位置可參考[下一節對照圖](#mhntools-terms)的左側。如果只看到遊戲畫面，回到 MHNTools 檢查有沒有錯誤訊息，再[確認遊戲版本是否支援](#mhn-version-check)。

<a id="mhntools-terms"></a>
## MHNTools 英文選項對照
下圖是 MHNTools 官方的功能對照表（舊版畫面），下表依圖中的官方說明整理成台灣常用說法。**看得到的選項不一定能用**，能不能用要看你的方案（見下一節）。

第一次使用，建議先維持預設值或小幅調整。攻擊倍率等數值調得越高，越容易被偵測異常或閃退。各方案能用哪些功能，請看下方的方案表。

<img width="600" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/MHNtools_Manuel_page.jpg" alt="MHNTools 官方功能對照表" />

### Monster（魔物）

| 英文 | 中文說明 |
|---|---|
| Attack Multiply | 攻擊倍率 |
| Reduce Taken Damage (%) | 減少受到的傷害，100% 時受到的傷害為 0 |
| Attack And Go | 自動攻擊，打完接著攻擊下一隻魔物 |
| Dumb Monster | 魔物停止行動 |
| Attack Large Monster | 自動攻擊大型魔物 |
| Min Monster Grade | 自動攻擊大型魔物的最低星級（例如設 5，只打 5 星以上） |
| Attack Small Monster | 自動攻擊小型魔物 |
| Auto Delay | 攻擊下一隻魔物前的等待時間（毫秒） |
| Auto Battle Time | 完成戰鬥的時間（少於 20 秒為 A 級評價） |
| Map Interaction Range | 地圖上的作用範圍，越大可以攻擊越多魔物 |
| Kill Paintball Monster | 自動討伐已用染色球標記的魔物 |
| Skip Battle Intro | 略過戰鬥畫面的開場 |

### Resource（素材）

| 英文 | 中文說明 |
|---|---|
| Grab And Go | 自動採集，並移動到下一個素材 |
| Auto Discard | 自動丟棄素材 |
| Auto Grab | 自動採集素材 |
| Auto Delay | 採集下一個素材前的等待時間（毫秒） |
| Palico Range | 隨從艾路採集素材的範圍 |
| Grab Mine | 自動採集礦脈 |
| Grab Bonepile | 自動採集骨塚 |
| Grab Plant | 自動採集植物 |

### Equipment（裝備）

| 英文 | 中文說明 |
|---|---|
| Skip Animation | 略過強化動畫 |
| Skip LevelUp Weapon | 強化武器時略過 x-1～x-4；關閉時回到上次手動強化的等級。10-5 仍要手動強化 |
| Skip LevelUp Armor | 強化防具時略過 x-1～x-4（同上） |

### Quest（任務）

| 英文 | 中文說明 |
|---|---|
| Auto Claim | 自動領取任務獎勵 |
| Elemental Effective | 使用屬性有效的武器 |
| Use Special Skill | 使用特殊技能（SP 技能） |
| Use Lock On | 鎖定魔物 |
| Break Monster Part | 破壞魔物部位 |
| Perfect Dodge | 完美迴避 |

### Stats（統計）

| 英文 | 中文說明 |
|---|---|
| Enable | 開啟狩獵統計 |
| Stop By LM | 討伐大型魔物達到指定次數後停止 |
| Stop By SM | 討伐小型魔物達到指定次數後停止 |
| Stop By GP | 採集達到指定次數後停止 |
| Reset stats | 重置統計數字 |

### Location（位置）

| 英文 | 中文說明 |
|---|---|
| Tap To Teleport | 點地圖就傳送 |
| Last Location | 記錄最後一個位置 |
| Fast TTT | 快速點擊傳送 |

### Map（地圖）

| 英文 | 中文說明 |
|---|---|
| Hide Tutorial Dialog | 隱藏新帳號的教學對話 |
| Hide Entity | 隱藏地圖上的物件 |
| Hide Road | 隱藏道路 |

### Additional（其他）

| 英文 | 中文說明 |
|---|---|
| Incognito Name / Incognito Niantic Id | 變更畫面上顯示的玩家名稱和 Niantic ID |
| Save Configurations | 儲存設定（建議開啟） |
| Export / Import Configurations | 匯出／匯入設定 |
| 最下方的方案名稱（例如 Premium） | 目前啟用的方案 |

## 免費版和付費版差在哪裡
依 [MHNTools 官網](https://mhntools.net)的方案比較表整理。價格、購買方式和完整比較請看[魔物獵人付費軟體購買指南](https://hackmd.io/@lokey0905/mhn_paid)。

| 方案 | 主要內容 |
|---|---|
| Free（免費版） | 攻擊倍率 2～10 倍、減傷最多 30%、Attack And Go、自動採集、狩獵統計、素材管理 |
| Basic（基本版） | Free 的內容，加上：攻擊倍率 10～30 倍、減傷最多 50%、點擊傳送、自動討伐小型魔物、隱藏教學／地圖物件／道路 |
| Premium（進階版） | Basic 的內容，加上：攻擊倍率可自訂、減傷最多 100%、自動討伐大型魔物（可設星級和延遲）、自動領取任務報酬、依種類採集（礦脈、骨塚、植物）、使用屬性武器和特殊技能、互動範圍最大 1000、更多停止條件 |

> 官網的功能介紹卡和方案表對「互動範圍」和「達到指定次數後停止」的標示不一致，Basic 能不能用這兩項還沒確認。只為了某個功能付費前，請先向官方確認。

---

<a id="faq"></a>
## 常見問題

**先看地圖有沒有顯示。** 魔物獵人不一定會顯示錯誤代碼，這裡用寶可夢的「11、12」來區分。兩種情況都可能出現橘色的「正在取得位置資訊」，下圖是還看得到道路的例子。

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-map-pending.png" alt="MH Now 顯示「正在取得位置資訊」，提示下方仍看得到道路" />

| 你看到的畫面 | 先看這一段 |
|---|---|
| 沒地圖：先查裝置定位和「使用精確位置」 | [錯誤 11](#error-11) |
| 有地圖，開搖桿才出錯：可能偵測到模擬定位 | [錯誤 12](#error-12) |
| 地圖正常，但角色又跳回實際位置 | [定位跳回](#location-jumps-back) |

---

<a id="error-11"></a>
### 錯誤 11｜沒有地圖，遊戲抓不到位置

<img width="290" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-location-off.png" alt="MH Now 啟動時跳出「位置存取權限」，要求在裝置上啟用位置資料" />

**一進遊戲就看不到地圖**，或一直停在「正在取得位置資訊」，請依序完成以下 3 步：

1. 在 PoGo管理器點「捷徑」→ 左邊「定位設定」，確認手機的「使用位置資訊」已開啟。
2. 點「魔物獵人」→ MH Now 右上角 ︙ →「管理」→「權限」→「位置」。
3. 如下圖，選「僅在使用該應用程式時允許」，再開啟下方的 **「使用精確位置」**。回到遊戲確認地圖和自己的位置是否出現。

   <img width="251" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-permissions.png" alt="MH Now 的權限清單：點「位置」" /> <img width="251" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-location.png" alt="MH Now：選「僅在使用該應用程式時允許」，並打開下方的「使用精確位置」" />

找不到「權限」？[看完整的定位權限圖解](#mhn-permissions)。

> **已經允許定位，還是找不到位置？** 只允許「大概位置」（模糊定位）也可能造成錯誤 11。請到遊戲的「權限」→「位置」，開啟 **「使用精確位置」**。這跟手機的「Google 定位精確度」是[兩個不同的設定](https://support.google.com/android/answer/6179507?hl=zh-Hant)。

> **地圖和位置恢復正常就可以停在這裡。** 不用接著做錯誤 12 的步驟。 [↑ 回到問題選單](#faq)

---

<a id="error-12"></a>
### 錯誤 12｜有地圖，開搖桿後卻一直在取得位置

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-map-pending.png" alt="MH Now 橘色提示下方還看得到地圖和道路" />

**地圖已經出來，開搖桿後才一直顯示這條橘色提示**，可能是遊戲偵測到模擬定位（Mock Location）。手機關掉定位也可能出現同一句話；如果連地圖都沒出來，先看[錯誤 11](#error-11)。

1. 從螢幕左上角往下滑，點通知欄的 **「LSPosed 已載入」**。如果通知收在「Android 系統」裡，先點右邊的箭頭展開。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-notice.png" alt="紅米通知欄：點「LSPosed 已載入」開啟管理員" />

2. 點下方拼圖圖示 **「模組」**，再點 **「Hide Mock Location」**（藍底、戴眼鏡的圖示）。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-tab.png" alt="LSPosed 下方的拼圖圖示「模組」" /> <img width="313" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-mock.png" alt="模組清單：選 Hide Mock Location" />

3. 確認 **「啟用模組」** 已開啟。往下找到 **MH Now**，點右邊的空方框，讓它顯示勾勾。**下圖是還沒打勾的畫面**，已經打勾就不用再點。

   <img width="298" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-mocklocation-entry.png" alt="Hide Mock Location：啟用模組已開啟，右上角有三點選單" /> <img width="298" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-scope-mhn.png" alt="MH Now 這一列尚未勾選，請點最右邊的空方框" />

4. **找不到 MH Now？** 點右上角 **︙ →「隱藏」→ 取消勾選「遊戲」**。這裡的「遊戲」要留空，回到第 3 步的清單才看得到遊戲。其他選項不用改。

   <img width="194" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-hide.png" alt="右上角選單：點「隱藏」" /> <img width="190" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-show-games.png" alt="隱藏選單：「遊戲」前的勾已取消，其他項目維持原狀" />

5. 確認勾選後，將手機重新開機，再打開 MH Now，確認地圖和位置是否正常。

找不到模組，或重開機後還是無法定位，請把勾選清單和遊戲提示截圖，連同手機型號、遊戲版本傳給賣場客服。

> **錯誤 12 到這裡就好。** 下方的「定位跳回」是另一種狀況。 [↑ 回到問題選單](#faq)

---

### 地圖空白、看不到魔物或採集點
- **地圖空白或只看到海：** 先檢查網路和手機定位，再用其他地圖 App 確認能不能找到你的位置。可參考[官方地圖排錯說明](https://niantic.helpshift.com/hc/zh-hant/39-monster-hunter-now/faq/4262-why-is-my-map-empty-not-loading/)。
- **地圖正常，但看不到魔物或採集點：** 若剛開始玩、還不能採集，先確認獵人 Rank 已達 4。若原本看得到，請確認是否移動太快或位於受限區域，停下來或換個地點再試。可參考[官方採集點說明](https://niantic.helpshift.com/hc/zh-hant/39-monster-hunter-now/faq/4654-gathering-points/)。
- **開著遊戲正常，關掉後就沒有累積：** 檢查[冒險同步模式與背景定位](#mhn-background)，以及手機的省電限制。可參考[官方冒險同步排錯說明](https://niantic.helpshift.com/hc/zh-hant/39-monster-hunter-now/faq/4300-troubleshooting-for-adventure-sync/)。

> ⚠️ **修改定位時，請留意「一律允許」。** 遊戲在背景也能取得位置，可能偵測到位置異常。

---

<a id="location-jumps-back"></a>
### 定位一直跳回實際位置
依序檢查下面三項：

1. **只開一套搖桿。** 同時開了 GPS JoyStick 和輔助軟體內建的搖桿，位置會互相搶。只留一套。
2. **關閉 GPS JoyStick 的「啟用間接模擬」。** 打開 GPS JoyStick，點左上角的 ☰ →「設定」，往下滑找到「啟用間接模擬」並關閉。下圖是已經關閉的樣子。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-options.png" alt="搖桿的「啟用間接模擬」；這張圖開關已關閉" />

3. **關閉手機的「Google 定位精確度」、Wi-Fi 掃描和藍牙掃描。** 這三項任何一項開著，模擬定位都可能跳回真實位置。
   - 打開 PoGo管理器時，如果跳出「建議調整定位服務設定」，畫面會列出這三項目前是開啟還是關閉。按「前往設定」，把開啟的項目關掉。
   - 沒跳出提示時，照[切換定位模式的圖解](#location-mode)關閉「提高定位精確度」，或點 PoGo管理器右上角的齒輪 →「定位設定」→「定位精確度捷徑」。
   - Wi-Fi 掃描和藍牙掃描不在這一頁，請在手機「設定」搜尋「Wi-Fi 掃描」和「藍牙掃描」關閉。關掉這兩項，不影響平常使用 Wi-Fi 和藍牙。

> 「Google 定位精確度」是整支手機的設定；遊戲自己的「使用精確位置」權限是另一個開關。**遊戲的權限頁有「使用精確位置」的話，要保持開啟**（部分手機沒有這個開關）。

### 剛安裝或更新完遊戲，定位異常
先把手機重新開機。還是不行的話，照[定位權限設定](#mhn-permissions)重新檢查一次權限。

---

<a id="samsung-game-icon"></a>
### 三星｜遊戲已安裝，桌面卻找不到圖示

先打開 **「遊戲中心」**（Gaming Hub／Game Launcher）。如果在裡面找得到遊戲，通常只是圖示被隱藏，不用重新安裝。

1. 在「遊戲中心」點「更多」→「設定」。下圖是 Galaxy A42 的遊戲中心 6.0，點右下角的 ☰；新版則在右上角點 ︙。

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

<a id="login-birthday"></a>
### 生日選錯，找不到 Google 或其他登入方式

如果你已滿 18 歲，第一次開遊戲卻把出生年份選得太晚，遊戲可能只顯示兒童帳號的登入方式。**還沒按「確定」就直接修正生日**；已經送出才需要看下面的步驟。

> **先確認記得原本的帳號和登入方式。** 清除資料會登出遊戲，移除這支手機上的設定與下載內容。若還沒綁定帳號或不確定能不能登入，先別清除。

1. 打開 PoGo管理器，點下方「魔物獵人」頁 → **MH Now【魔物獵人】** 卡片。
2. 點卡片右上角 **︙ →「管理」**，確認畫面上是 **MH Now**。
3. 點「儲存空間和快取」→ **「清除儲存空間」**（部分手機叫「清除資料」）。確認要重設這個遊戲才按確定。只按「清除快取」不會重設生日選擇畫面。

   <img width="316" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-mhn-storage.png" alt="MH Now 儲存空間：左邊是清除儲存空間，右邊是清除快取" />

4. 重開 MH Now。如果再次出現生日畫面，填入**真實出生年月日**，再用原本的方式登入。

這只能重設手機上的遊戲資料，不能更改帳號登記的生日。登入資格依遊戲、地區和帳號類型而定。若仍無法登入，請洽遊戲客服。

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
