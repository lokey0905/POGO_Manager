[← 返回使用說明總入口](https://hackmd.io/@lokey0905/POGOManager)

# 單純修改定位功能使用說明
[TOC]

---

> **使用順序：** 手機的「位置」保持開啟，先[關閉「提高定位精確度」](#location-mode)。打開 GPS JoyStick，選好地點或路線後按「開始」。看到浮動搖桿，再打開要改定位的遊戲或地圖 App。

| 我想要… | 看這裡 |
|---|---|
| 選一個地點或沿著路線移動 | [啟動搖桿](#start-joystick) |
| 下載並匯入路線 | [匯入 GPX](#import-gpx) |
| 切回實體位置，或改用虛擬位置 | [切換定位模式](#location-mode) |
| 定位跳回原地，或地圖一片空白 | [定位跳回](#location-jumps-back) ／ [地圖空白](#map-blank) |
| 三星手機進遊戲後搖桿消失 | [檢查優先模式](#samsung-floating) |

<a id="gps-joystick"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/gps_icon.png" alt="GPS JoyStick 圖示" /> GPS JoyStick 搖桿改定位
可以用搖桿移動手機的定位，也可以設定單一地點或沿著路線移動，並調整移動速度。

<a id="start-joystick"></a>
### 啟動搖桿
在桌面點「搖桿改定位」。找不到圖示時，打開 PoGo管理器，點下方「寶可夢」，往下找到 **GPS JoyStick** →「開啟 APP」。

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

<a id="location-mode"></a>
### 切換實體位置與虛擬位置

先關閉要改定位的 App，手機的「位置」保持開啟。

- **實體位置（跟著手機走）**：回到 GPS JoyStick 按「停止」關閉搖桿，再**開啟**「提高定位精確度」。只回到桌面或隱藏搖桿，不算停止。
- **虛擬位置（用搖桿移動）**：先**關閉**「提高定位精確度」，再回到 GPS JoyStick [選好地點或路線，按「開始」](#start-joystick)。

**在哪裡切換？** 打開 PoGo管理器 → 下方「捷徑」→ 右邊的「定位精確度」→ 切換「提高定位精確度」。下圖是關閉的狀態。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-shortcuts.png" alt="選「捷徑」後點右欄「定位精確度」，不是左邊的「定位設定」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location.png" alt="Nothing 的「提高定位精確度」開關，圖中已關閉" />

切換後，先打開地圖確認位置，再開啟要用的 App。App 權限裡的「使用精確位置」是另一個開關，兩種模式都要保持開啟。

---

## 常見問題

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

<a id="map-blank"></a>

### 地圖一片空白，或看不到自己的位置
1. **連道路都沒出現：** 先確認手機能上網，切換 Wi-Fi 或行動網路後重開 App。可以打開另一個地圖 App 比較看看。
2. **有道路，但找不到自己的位置：** 從螢幕上方往下滑，確認「位置」已開啟。再長按出問題的 App 圖示 →「應用程式資訊」→「權限」→「位置」，選「僅在使用該應用程式時允許」，並開啟「使用精確位置」。

   下圖以 Pokémon GO 為例。請選你實際要用的 App，確認兩個紅框內的設定。

   <img width="267" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pogo-location.png" alt="以 Pokémon GO 為例，僅在使用時允許定位，並開啟使用精確位置" />

3. **剛更新過 App 或搖桿：** 先重新開機再試一次。

> ⚠️ **修改定位時請注意：** 選「一律允許」後，即使切到背景，遊戲仍可讀取位置。切換實體與虛擬位置時，遊戲可能偵測到位置異常。只在遊戲開著時玩，選「僅在使用該應用程式時允許」即可。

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
