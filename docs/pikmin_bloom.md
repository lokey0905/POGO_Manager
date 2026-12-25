[← 返回使用說明總入口](https://hackmd.io/@lokey0905/POGOManager)

# <img width="32" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/catalog_pikmin.png" alt="" /> Pikmin Bloom 皮克敏輔助功能使用說明
[TOC]

---

> [!WARNING]
> 修改定位或使用第三方步數工具都不是遊戲官方功能，可能違反遊戲規範，導致帳號受限。

| 我想要… | 看這裡 |
|---|---|
| 第一次玩，先用手機計步 | [使用手機追蹤測量](#step-source) |
| 帶著手機走路，步數沒有增加 | [檢查「體能活動」權限](#pikmin-check-permissions) |
| 安裝與設定 [Fitness Hooks](#fitness-hooks) | [Android 14 以上](#fh-android-14) ／ [Android 13 以下](#fh-android-13) |
| 皮克敏要讀取其他 App 的步數 | [連結 Health Connect](#link-health-connect) ／ [檢查讀寫權限](#hc-permissions) |
| 已經設定好 Fitness Hooks | [手動寫入步數](#fh-manual) ／ [自動走路](#fh-walk) |
| 關掉螢幕就不種花 | [檢查背景定位權限](#pikmin-background) |
| [定位出問題？先看這裡](#faq) | [錯誤 11](#error-11) ／ [錯誤 12](#error-12) ／ [定位跳回](#location-jumps-back) |
| 三星手機 | [桌面找不到遊戲](#samsung-game-icon) ／ [進遊戲後搖桿消失](#samsung-floating) |
| 生日選錯，找不到 Google 登入 | [重新設定生日](#login-birthday) |
| 用 DeFit、Google Fit 增加步數（舊方法） | [DeFit 與 Google Fit](#Defit) |
| 改定位、在家種花 | [啟動搖桿](#start-joystick) |
| 切回實體位置，或改用虛擬位置 | [切換定位模式](#location-mode) |

---

<a id="step-source"></a>
## 第一次玩：用手機計步

**平常帶著手機走路，用「使用手機追蹤測量」就好。** 如果預設已選這項，不用更改，也不用另外安裝 App。

1. 打開 PoGo管理器 → 下方「皮克敏」→ 找到 **Pikmin Bloom**，點「開啟 APP」。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pikmin.png" alt="皮克敏頁：右上角「︙」、開啟 APP 和下方「皮克敏」分頁" />

2. 在遊戲首頁點左上角的 ☰ →「設定」→「隱私權＆步數」→「步數」，選上方的「使用手機追蹤測量」。
3. 跳出「體能活動」時點「允許」。帶著手機走一小段路，再回遊戲首頁看步數有沒有增加。

想自己輸入步數或設定自動走路，再看 [Fitness Hooks](#fitness-hooks)。

<a id="pikmin-check-permissions"></a>
### 手機沒計步？檢查「體能活動」權限

1. 在 PoGo管理器的「皮克敏」頁，點 Pikmin Bloom 卡片右上角「︙」→「管理」，或長按遊戲圖示 →「應用程式資訊」。
2. 點「權限」→「體能活動」→「允許」。即使「體能活動」列在「不允許」下方，也可以點進去。
3. 回到遊戲，確認步數來源是「使用手機追蹤測量」。下圖是 Nothing（Android 16）已經允許的畫面。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-info.png" alt="在 Pikmin Bloom 的「應用程式資訊」點「權限」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-permissions.png" alt="用手機計步要點「體能活動」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-activity.png" alt="體能活動權限已選「允許」" />

<details>
<summary>紅米／MIUI：沒有「權限」這個按鈕？</summary>

在「應用程式資訊」點「應用程式權限管理」→「體能活動」→「允許」。下圖是紅米 Note 13 Pro 5G（Android 13）**尚未授權**的畫面。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pikmin-info.svg" alt="Pikmin Bloom 應用程式資訊：應用程式權限管理" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pikmin-permissions.svg" alt="手機計步請選體能活動，不是位置" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pikmin-activity.svg" alt="體能活動權限：紅框標示要選的允許，畫面尚未授權" />

</details>

<a id="planting"></a>
### 有步數，為什麼沒有種花？
步數是用來孵盆栽背包的花苗；**種花要有花瓣、開啟種花，而且地圖上的角色要實際移動位置**。人停在原地，就算步數一直增加，原地種滿後也不會繼續種花。想在家種花，可以用 [GPS JoyStick](#gps-joystick) 設定路線讓角色沿路走。可參考[官方種花說明](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/2855-planting-flowers/)。

---

<a id="fitness-hooks"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-icon.png" alt="" /> Fitness Hooks 步數設定

Fitness Hooks 把步數寫入「健康資料同步」（Health Connect），皮克敏再從裡面讀取。這個方法不用安裝 Google Fit 或 DeFit。

在手機「設定」搜尋「Android 版本」，**只看符合你手機的那一段**：[Android 14 以上](#fh-android-14) ／ [Android 13 以下](#fh-android-13)。

請把 Fitness Hooks 和皮克敏裝在同一個空間，不要把其中一個裝在雙開或工作資料夾裡。

<a id="fh-android-14"></a>
### 安裝與第一次設定（Android 14 以上）

手機已內建 Health Connect，不用另外下載，也不用開相容模式。

1. 在 PoGo管理器點「皮克敏」→「步數增加工具」→ **Fitness Hooks**。看到「開啟 APP」就直接點；還沒安裝才點「下載」，或從 [GitHub 發布頁](https://github.com/lokey0905/Fitness-Hooks/releases)安裝。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-card.png" alt="Fitness Hooks 卡片：已安裝就點「開啟 APP」" />

2. 如果跳出「步數來源提醒」，點「知道了」。點下方「步數」→ 選「Health Connect」。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-reminder.png" alt="步數來源提醒：確認目標 App 已選 Health Connect，讀完按「知道了」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-info.png" alt="Nothing 的 Android 16 與相容檢查結果，底部選「步數」" />

3. 跳過 Android 13 的設定，直接看[第一次連結 Health Connect](#link-health-connect)。

<a id="fh-android-13"></a>
### 安裝與第一次設定（Android 13 以下）

手機已設定好 Fitness Hooks 模組的話，比 Android 14 多兩個步驟：**先安裝 Health Connect，再確認相容模式已開啟。**

1. 打開 PoGo管理器 →「皮克敏」→「健康資料」，找到 **Health Connect**。點「下載」→ 在 [Play 商店](https://play.google.com/store/apps/details?id=com.google.android.apps.healthdata)安裝「健康資料同步」。如果已經顯示「開啟 APK 版設定」，就不用再下載。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-hc.svg" alt="Android 13 獨立版健康資料同步：開啟 APK 版設定" />

2. 回到「皮克敏」頁，往上找「步數增加工具」→ **Fitness Hooks**。還沒安裝先點「下載」，安裝好點「開啟 APP」。如果跳出提醒，點「知道了」。
3. 點下方「步數」→ 選「Health Connect」，確認 **「Android 14 SDK 相容模式」** 已開啟。開關如果像右圖一樣已經開啟，就不用再點。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-fitness-home.svg" alt="Fitness Hooks 首頁：手機 Android 版本與健康資料同步的安裝狀態" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-fitness-steps.svg" alt="Android 13 的步數頁：Health Connect 與相容模式，以及下方的步數分頁" />

4. 重新開啟皮克敏，接著照[第一次連結 Health Connect](#link-health-connect)設定。

> 皮克敏[官方支援的 Health Connect 功能](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/4942-health-connect/)需要 Android 14 以上。Android 13 以下要靠 Fitness Hooks 的相容模式；若遊戲仍顯示版本不支援，先[檢查模組設定](#fitness-advanced)，或改用[手機計步](#step-source)。

<a id="link-health-connect"></a>
### <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/catalog_health_connect.png" alt="" /> 第一次連結 Health Connect

**先讓皮克敏讀取步數**

1. 在皮克敏點左上角 ☰ →「設定」→「隱私權＆步數」→「步數」。這次改選下方的 **「Health Connect」**。

   <img width="305" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/pikmin_steps.png" alt="皮克敏：打開步數設定，改選下方的 Health Connect，圖中顯示設定未完成" />

2. 如果 Health Connect 下方顯示「設定未完成」，點右邊的箭頭，再點 **「設定指南」** 下方的 **「打開設定」**。

   <img width="342" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnectSetting1.png" alt="步數頁：點 Health Connect 右邊的箭頭，再點設定指南下方的「打開設定」" />

3. 在「健康資料同步」找到 **Pikmin Bloom**。如果顯示「未連結」，點右邊的「＋」；已連結就直接點 App 名稱。

   <img width="342" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnectSetting2.png" alt="健康資料同步：點 Pikmin Bloom 右邊的加號" />

4. 在「允許讀取」下展開「活動」，開啟 **「步數」**。要讓遊戲在背景同步，再點「額外存取權」→ 開啟「在背景存取資料」。

   <img width="300" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-steps.png" alt="允許讀取步數後，點下方的「額外存取權」" /> <img width="300" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnectSetting4.png" alt="額外存取權：開啟「在背景存取資料」" />

5. 回到皮克敏的「步數」頁，看到 Health Connect 下方顯示 **「設定完成」** 就可以了。沒跳出授權畫面，或還是顯示「設定未完成」？[從 Fitness Hooks 右上角進入 Health Connect](#hc-permissions) 檢查權限。

   <img width="342" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnectSetting5.png" alt="皮克敏的步數來源選了 Health Connect，下方顯示「設定完成」" />

**再讓 Fitness Hooks 寫入步數**

回到 Fitness Hooks →「步數」→ 往下滑，點 **「授權寫入步數」**，允許寫入「步數」。如果按鈕已顯示「寫入步數」，就不用重複授權。

下圖是尚未授權的畫面。「步數」和「走路」兩頁都能授權，選一邊就好。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-fitness-write.png" alt="步數頁往下滑可找到「授權寫入步數」與「開啟 Health Connect 設定」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-fitness-walk.svg" alt="走路頁：先選模式，尚未授權時按鈕是「授權寫入步數」" />

設定好後，選一種用法：

| 你想怎麼加步數？ | 怎麼做 |
|---|---|
| 自己填這一小時的步數 | [手動寫入](#fh-manual)：「步數」頁輸入數字 → 按「寫入步數」 |
| 讓步數自動慢慢增加 | [自動走路](#fh-walk)：「走路」頁選模式和速度 → 按「開始」 |

<a id="fh-manual"></a>
### 手動寫入步數
1. 在 Fitness Hooks 的「步數」頁，步數模式選「Health Connect」。
2. 在「目前小時的手動步數」輸入**這一小時的總步數**，往下滑過「回退步數」，按「寫入步數」。如果按鈕還寫著「授權寫入步數」，先完成授權，回來再按一次「寫入步數」。
3. 點[右上角的愛心圖示](#hc-permissions)或下方「開啟 Health Connect 設定」，查看這個時段的步數紀錄。

左圖是輸入欄，右圖是往下滑後顯示的按鈕。**只填數字或只授權，還沒有寫入步數。**

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-steps.png" alt="步數頁選 Health Connect，在「目前小時的手動步數」輸入總數" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-write.png" alt="已授權時顯示「寫入步數」，下方可開啟 Health Connect 設定" />

**同一小時填的是總數，不是再加上去的數字。** 例如 14:10 寫入 1,000 步，14:30 想再加 200 步，要把數字改成 1,200 再寫入；到 15:00 後再寫入，才會建立下一小時的紀錄。寫入 0 會刪除 Fitness Hooks 這一小時的紀錄（包含自動走路加的步數），其他 App 的紀錄不受影響。

> 寫入成功只代表 Health Connect 裡有紀錄。皮克敏要有自己的讀取權限，也會依自己的時間同步，不一定馬上更新。可以重新打開皮克敏讓它讀取最新的步數。

<a id="fh-walk"></a>
### 自動走路
1. 先在「步數」頁選「Health Connect」，再切到「走路」頁。
2. 選模式：「持續增步」會一直走到你停止；「定量任務」走到指定的步數或距離後自動停止。
3. 用拉桿調整速度（每小時 2～8 公里），按「開始」。若先看到「授權寫入步數」，完成授權後回來按「開始」，看「走路狀態」有沒有開始計時。

下圖已經授權，還沒開始走路。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-walk.png" alt="走路頁：選持續增步或定量任務，調好速度再按開始" />

- 走路期間每分鐘會把步數加到這一小時的紀錄裡。已允許通知時，可從通知列查看、暫停、繼續或停止；沒看到通知就回「走路」頁操作。
- 螢幕關閉也會繼續寫入，所以會多耗一些電。
- 走路中或暫停時，步數模式和「步數」頁的輸入都會鎖住；要手動修改，請先按停止。
- 自動走路只會增加步數，**不會移動 GPS 位置，也不會自動種花**。

<a id="hc-permissions"></a>
### 找不到授權畫面，或遊戲沒讀到步數

打開 **Fitness Hooks**，點右上角齒輪左邊的 **愛心圖示（HC）**，就能進入「健康資料同步」（Health Connect）設定。若跳出兩個版本，選標示「使用中」的那個。

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-fitness-hc-entry.png" alt="Fitness Hooks 右上角：點齒輪左邊的愛心，開啟 Health Connect 設定" />

先看 Health Connect 裡有沒有這個時段的步數。**有紀錄**，檢查 Pikmin Bloom 能不能「讀取」；**沒有紀錄**，檢查 Fitness Hooks 能不能「寫入」。

**Android 13 以下**：先點「應用程式權限」，找出這兩個 App。

**Android 14 以上**：

1. 在「健康資料同步」的「你的健康應用程式」找 Pikmin Bloom。沒看到就點「查看更多健康應用程式」，從清單點進去。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-start.png" alt="健康資料同步首頁：清單沒列出皮克敏時，點「查看更多健康應用程式」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-list.png" alt="應用程式權限：在清單裡點 Pikmin Bloom" />

2. **Pikmin Bloom：** 點「允許讀取」下方「活動」左邊的小箭頭，確認「步數」已開啟。需要背景同步時，再到「額外存取權」確認「在背景存取資料」。

   <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-pikmin.png" alt="點「活動」左邊的箭頭，不用切換右邊的開關" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-steps.png" alt="確認「步數」已允許，再點「額外存取權」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnectSetting4.png" alt="額外存取權中的「在背景存取資料」，圖中已開啟" />

3. **Fitness Hooks：** 在同一份清單點「Fitness Hooks」，展開「允許寫入」下的「活動」，確認「步數」已開啟。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc-fitness-steps.png" alt="Fitness Hooks 要看「允許寫入」下的「步數」，不是皮克敏的讀取權限" />

<details>
<summary>另一種查法：從皮克敏圖示檢查讀取權限</summary>

長按 Pikmin Bloom →「應用程式資訊」→「權限」→「健康、健身和保健」。在「健身和保健」展開「允許讀取」→「活動」，確認「步數」已開啟。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-health-entry.png" alt="從遊戲的權限清單點「健康、健身和保健」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-steps.png" alt="展開「允許讀取」下的「活動」，確認「步數」開關已開啟" />

</details>

**找不到愛心圖示？** 也可以打開 PoGo管理器 →「皮克敏」→「健康資料」→ **Health Connect**：

- **Android 13 以下**：點「開啟 APK 版設定」。
- **Android 14 以上**：點「系統元件設定」。如果兩個按鈕都有，請點最下面這一排。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-hc.png" alt="健康資料整合：要進入 Android 內建版，點整列「系統元件設定」" />

<details>
<summary>不用管理器：從手機的「設定」進入</summary>

點「安全性與隱私權」→ 往下找「隱私權控制項」→「健康資料同步」。其他品牌可以在設定裡搜尋「健康資料同步」或「Health Connect」。[Android 版本差異說明](https://developer.android.com/health-and-fitness/health-connect/get-started)

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-privacy-scrolled.png" alt="Nothing：安全性與隱私權頁往下滑，點「隱私權控制項」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-privacy-controls.png" alt="在「隱私權控制項」找到「健康資料同步」" />

</details>

<a id="fitness-advanced"></a>
### 進階設定：從通知欄打開 LSPosed

**Android 13 以下選不到 Health Connect，或 Fitness Hooks 提示模組未啟用**，再檢查這裡。只用手機計步，或 Android 14 以上用內建的 Health Connect，都可以跳過。

1. 從螢幕**左上角往下滑**，拉出通知欄，點 **「LSPosed 已載入」** 開啟管理員。如果通知合併在「Android 系統」裡，先點右邊的箭頭展開。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-notice.png" alt="紅米通知欄：點「LSPosed 已載入」開啟管理員" />

2. 點下方的拼圖圖示 **「模組」**，再點 **Fitness Hooks**。如果已經看到「啟用模組」開關，直接看第 3 步。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-tab.png" alt="LSPosed 下方的拼圖圖示「模組」" />

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-modules.png" alt="模組清單中點 Fitness Hooks" />

3. 確認 **「啟用模組」已開啟**，並勾選 **Pikmin Bloom**。如果清單裡也有 **Fitness Hooks**，一併勾選。一般設定不用勾選「Health Connect」。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-scope.png" alt="Fitness Hooks 已啟用，Pikmin Bloom 已勾選，Health Connect 未勾選" />

4. 若剛調整過設定，長按桌面的 Fitness Hooks 圖示 →「應用程式資訊」→「強制停止」（紅米叫「結束執行」）。按鈕是灰色就略過。Pikmin Bloom 也做一次。
5. 重新打開 Fitness Hooks →「步數」，確認「Android 14 SDK 相容模式」已開啟，再打開皮克敏，照[第一次連結 Health Connect](#link-health-connect)設定。

<details>
<summary>改寫皮克敏讀到的手機計步（Recording API）</summary>

先依上方的 LSPosed 設定啟用模組，再照以下步驟操作：

1. 在皮克敏的步數設定選「使用手機追蹤測量」，依提示允許「體能活動」。
2. 在 Fitness Hooks 的「步數」頁選「Recording API」，開啟「覆寫手機測量步數」。
3. 輸入步數，按「儲存步數」。

皮克敏讀到的會是這一小時的總步數，重複讀取不會一直累加；步數不會寫入 Health Connect 或 Google Fit。要恢復手機實際計步，關閉「覆寫手機測量步數」即可。

</details>

<details>
<summary>Android 14 以上改用獨立版 Health Connect（實驗性）</summary>

一般使用請維持系統內建的版本。要測試獨立版的話：

1. 在 Fitness Hooks 右上角的「設定」開啟「啟用實驗性功能」，再到「步數」頁開啟「使用獨立版 Health Connect（實驗性）」。
2. 在 LSPosed 的作用域另外勾選 Health Connect 和 Google Fit。
3. 強制停止並重新打開 Health Connect、Google Fit 和 Pikmin Bloom。
4. 系統版的紀錄和權限不會自動轉過去，請在獨立版重新授權；要求「使用情況存取權」時，請在手機設定中允許 Health Connect。

詳細說明請看[獨立版設定與限制](https://github.com/lokey0905/Fitness-Hooks/blob/v2.3.0/docs/STANDALONE_HEALTH_CONNECT.md)（英文）。

</details>

---

<a id="Defit"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/defit_icon.png" alt="DeFit 圖示" /> DeFit 與 <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/catalog_google_fit.png" alt="" /> Google Fit（舊方法）

> [!WARNING]
> **這是舊方法，目前還能用，但可能不穩定。** [皮克敏官方](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/4942-health-connect/)已宣布會結束 Google Fit 連動，正式停止的時間還不確定，停止後這個方法就不能用了。想穩定增加步數，推薦改用 [Fitness Hooks](#fitness-hooks)。

<details>
<summary>展開 DeFit 與 Google Fit 教學</summary>

可以在背景增加走路步數。DeFit 會把步數寫入 Google Fit，再由 Google Fit 同步到 Health Connect，皮克敏從 Health Connect 讀取。

> Android 13 以下請先確認已安裝 Health Connect，並依 [Android 13 的首次設定](#fh-android-13)開啟相容模式。

**初始設定**

1. 到 Play 商店下載 Google Fit，並登入 Google 帳號。也可以從 PoGo管理器皮克敏頁的「健康資料」→ Google Fit 下載。

   <img width="374" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit.png" />

2. Android 13 以下的手機，要另外下載 Health Connect。

   <img width="374" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/HealthConnect.png" />

3. 打開 Google Fit，登入 Google 帳號，並記住登入的是哪一個帳號。
4. 到 Google Fit 個人資料頁的設定，找到「讓 Fit 與『健康資料同步』平台保持同步」並開啟。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit_settings1.png" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit_settings2.png" />

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit_settings3.png" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit_settings4.png" />

5. 打開 DeFit，登入和 Google Fit 相同的 Google 帳號，並允許 DeFit 存取 Google Fit 的資料。
6. 勾選「同步模式」，約 5～15 分鐘後，步數會同步到 Google Fit。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/defit.png" />

7. 在皮克敏的步數設定選「Health Connect」，依[連結步驟](#link-health-connect)允許 Pikmin Bloom 讀取「步數」。這個方法由 Google Fit 提供步數，不用再授權 Fitness Hooks 寫入。
8. 回到皮克敏，確認顯示設定完成。

**同步模式與隱蔽模式**

| 項目 | 同步模式 | 隱蔽模式 |
|---|---|---|
| 使用方式 | 開啟後在背景持續同步 | 設定這次的距離和速度，等倒數完成 |
| 適合情境 | 開著慢慢累積步數 | 一次指定一段距離 |
| 什麼時候更新 | 不是即時，約 5～15 分鐘同步一次 | 倒數完成後才同步 |
| 使用時注意 | 不用一直停在 DeFit 畫面 | 倒數期間保持網路穩定，不要移動手機，也不要反覆切換 App |

**速度設定**

速度會影響每段時間增加多少距離：速度越低，越接近一般走路；速度越高，越接近快走或慢跑。設定過高時，遊戲可能不採計，資料也看起來不自然，建議用接近正常走路或慢跑的速度。

**使用建議與查詢步數**

1. 先在 Google Fit 首頁確認步數和距離有增加。

   <img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/fit_steps.png" alt="Google Fit 首頁：圓圈裡的藍色數字是步數，下方的公里數是距離" />

2. 再打開皮克敏確認有沒有讀到。遊戲沒有馬上更新的話，等一段時間後重新打開遊戲。
3. 步數一直沒更新，可以在 DeFit 關閉再開啟同步模式強制同步；長時間無法同步的話，重新登入 Google Fit 和 DeFit。
4. 確認 DeFit 和 Google Fit 登入的是同一個 Google 帳號，而且 Google Fit 已開啟和 Health Connect 同步。

> DeFit 只負責把步數寫進 Google Fit。Google Fit 有步數後，還要同步到 Health Connect，皮克敏才讀得到。

</details>

---

<a id="gps-joystick"></a>
## <img width="24" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/app/src/main/res/drawable-nodpi/gps_icon.png" alt="GPS JoyStick 圖示" /> GPS JoyStick 搖桿改定位
可以用搖桿移動手機的定位，也可以設定單一地點或沿著路線移動，並調整移動速度。

<a id="start-joystick"></a>
### 啟動搖桿
在桌面點「搖桿改定位」。找不到圖示時，打開 PoGo管理器，點下方「寶可夢」，往下找到 **GPS JoyStick** →「開啟 APP」。三款遊戲用的是同一個搖桿。

打開後會看到地圖或清單：

- **地圖畫面**：左上角有「設置位置」和「設置路線」。點右上角的清單圖示，可以切換到清單畫面（「選擇一個選項開始」）。
- **清單畫面**：直接選位置或路線。點右上角的地圖圖示，可以切回地圖畫面。

<img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-entry.png" alt="在寶可夢頁往下找 GPS JoyStick，點「開啟 APP」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-map.png" alt="地圖左上「設置位置」、右上清單圖示和下方藍色「開始」" /> <img width="210" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-list.png" alt="清單模式可選「設置位置」或「設置路線」，右上地圖圖示切回地圖" />

**選好地點或路線後，一定要按下方藍色的「開始」，搖桿才會啟動。**

**移動到單一地點**

1. 在地圖畫面點「設置位置」，再點地圖上想去的地方，紅色圖釘會移到那裡。
2. 已經複製好座標的話，切到清單畫面選「設置位置」，在「緯度，經度」欄位按「貼上」。也可以點藍字「點擊這裡打開地圖」選地點。
3. 按「開始」。

<img width="284" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-set.png" alt="清單選「設置位置」後，可打開地圖或貼上座標，最後按下方「開始」" />

**沿著路線移動**

1. **用存好的路線**：在清單畫面選「設置路線」，從下拉選單選一條。還沒有路線的話，先[匯入 GPX](#import-gpx)，或照下一步自己畫。
2. **自己畫路線**：在地圖畫面點「設置路線」→「生成路線」，依序點選路線經過的地方，完成後儲存。要載入存好的路線，點「加載路徑」。
3. 在「路徑模式」選擇走完之後要做什麼：「在終點結束」走到終點就停；想一直重複走，選「循環至起點」或「反轉」。
4. 按「開始」。

左圖是地圖上的「路線選項」。如果清單顯示「沒有路線！」，像右圖一樣「開始」是灰色的，請先匯入 GPX 或自己畫一條路線。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-route.png" alt="「路線選項」的路徑模式、生成路線和加載路徑" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-joy-list-route.png" alt="沒有路線時，下拉清單顯示「沒有路線！」，開始按鈕是灰色" />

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

6. 要把整份檔案匯入，點清單右下角綠色的下載圖示，再選「添加所有路由」。

   <img width="255" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-records.png" alt="路線清單：右下角綠色的下載圖示是整批匯入，右側的加號則是單一路線" /> <img width="313" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-gpx-choice.png" alt="要匯入整份檔案，點「添加所有路由」；不是「從全部創建路線」" />

7. 匯入完成後，點左上角的 ☰ →「路徑」，可以看到剛匯入的路線。
8. 照[啟動搖桿](#start-joystick)的「沿著路線移動」，選剛匯入的路線，按「開始」。

> GPX 路徑檔以寶可夢為主，沿途不一定有花苗、大花或蘑菇。

<a id="location-mode"></a>
### 切換實體位置與虛擬位置

先關閉遊戲，手機的「位置」保持開啟。

- **實體位置（跟著手機走）**：回到 GPS JoyStick 按「停止」關閉搖桿，再**開啟**「提高定位精確度」。只回到桌面或隱藏搖桿，不算停止。
- **虛擬位置（用搖桿移動）**：先**關閉**「提高定位精確度」，再回到 GPS JoyStick [選好地點或路線，按「開始」](#start-joystick)。

**在哪裡切換？** 打開 PoGo管理器 → 下方「捷徑」→ 右邊的「定位精確度」→ 切換「提高定位精確度」。下圖是關閉的狀態。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-shortcuts.png" alt="選「捷徑」後點右欄「定位精確度」，不是左邊的「定位設定」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location.png" alt="Nothing 的「提高定位精確度」開關，圖中已關閉" />

切換後，先打開地圖確認位置，再開遊戲。遊戲權限裡的「使用精確位置」是另一個開關，兩種模式都要保持開啟。

---

<a id="faq"></a>
## 常見問題

**先看地圖有沒有顯示。** 這裡用寶可夢的「11、12」區分兩種定位問題，皮克敏不一定會顯示數字。

| 你看到的畫面 | 先看這一段 |
|---|---|
| 沒地圖：先查裝置定位和「使用精確位置」 | [錯誤 11](#error-11) |
| 有地圖，開搖桿才出錯：可能偵測到模擬定位 | [錯誤 12](#error-12) |
| 地圖正常，但角色又跳回實際位置 | [定位跳回](#location-jumps-back) |
| 開著遊戲正常，關掉螢幕就不種花 | [背景定位](#pikmin-background) |

---

<a id="error-11"></a>
<a id="pikmin-location"></a>
### 錯誤 11｜沒有地圖，一直顯示「正在尋找GPS位置資訊」

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-searching.png" alt="皮克敏紅色提示：正在尋找GPS位置資訊……" />

如果首頁步數上方只剩藍底和一個圓點，看不到道路，先檢查定位。下圖的重點是**地圖沒出來**，不是步數顯示 0。

<img width="290" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-blank-map.png" alt="皮克敏首頁沒有載入地圖，步數上方只有藍底和圓點" />

1. **開啟裝置定位。** 打開 PoGo管理器 → 下方「捷徑」→ 左邊的 **「定位設定」** → 開啟「使用位置資訊」。也可以從螢幕上方往下滑，開啟「位置」。這一步不用點右邊的「定位精確度」。

   <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-location-settings.png" alt="PoGo管理器下方點「捷徑」，再點左邊的「定位設定」" /> <img width="310" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-device-gps.png" alt="手機的「位置」設定：「使用位置資訊」已開啟" />

2. 在 PoGo管理器點「皮克敏」→ Pikmin Bloom 右上角 ︙ →「管理」→「權限」。照[權限檢查圖解](#pikmin-check-permissions)找到清單後，這次要點「位置」，不是「體能活動」。
3. 選「僅在使用該應用程式時允許」。有「使用精確位置」開關的話，把它打開。回遊戲確認是否已經顯示地圖和位置。更新遊戲後仍有問題，可以重開機再試。

> **已經允許定位，還是找不到位置？** 只允許「大概位置」（模糊定位）也可能造成錯誤 11。請到遊戲的「權限」→「位置」，開啟 **「使用精確位置」**。這跟手機的「Google 定位精確度」是[兩個不同的設定](https://support.google.com/android/answer/6179507?hl=zh-Hant)。

Nothing（Android 16）的位置權限範例。只在遊戲開著時使用定位，照下圖確認「位置」與「使用精確位置」即可。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-location-entry.png" alt="檢查地圖或種花定位時，點「位置」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-location.png" alt="Nothing 的皮克敏位置權限：使用時允許、使用精確位置已開啟" />

<details>
<summary>紅米／MIUI 的位置權限畫面</summary>

紅米的「位置」在清單上方。下圖還沒授權，紅框標的是先讓遊戲在開啟時使用位置。

<img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pikmin-location-entry.svg" alt="種花與地圖定位：在皮克敏的權限清單點「位置」" /> <img width="264" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-pikmin-location.svg" alt="皮克敏位置權限：先選僅在使用該應用程式時允許" />

</details>

> **地圖和位置恢復正常就可以停在這裡。** 不用接著做錯誤 12 的步驟。 [↑ 回到問題選單](#faq)

---

<a id="error-12"></a>
### 錯誤 12｜有地圖，開搖桿後才無法定位

**看得到地圖，但一開搖桿就無法定位**，可能是遊戲偵測到模擬定位（Mock Location）。即使畫面沒有顯示錯誤代碼，也可以依照下方步驟檢查。若看到「背景執行時的位置資訊」，請改看[背景定位](#pikmin-background)。

1. 從螢幕左上角往下滑，點通知欄的 **「LSPosed 已載入」**。如果通知收在「Android 系統」裡，先點右邊的箭頭展開。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-notice.png" alt="紅米通知欄：點「LSPosed 已載入」開啟管理員" />

2. 點下方拼圖圖示 **「模組」**，再點 **「Hide Mock Location」**（藍底、戴眼鏡的圖示）。

   <img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-tab.png" alt="LSPosed 下方的拼圖圖示「模組」" /> <img width="313" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-mock.png" alt="模組清單：選 Hide Mock Location" />

3. 確認 **「啟用模組」** 已開啟。往下找到 **Pikmin Bloom**，點右邊的空方框，讓它顯示勾勾。**下圖是還沒打勾的畫面**，已經打勾就不用再點。

   <img width="298" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-mocklocation-entry.png" alt="Hide Mock Location：啟用模組已開啟，右上角有三點選單" /> <img width="298" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-scope-pikmin.png" alt="Pikmin Bloom 這一列尚未勾選，請點最右邊的空方框" />

4. **找不到 Pikmin Bloom？** 點右上角 **︙ →「隱藏」→ 取消勾選「遊戲」**。這裡的「遊戲」要留空，回到第 3 步的清單才看得到遊戲。其他選項不用改。

   <img width="194" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-hide.png" alt="右上角選單：點「隱藏」" /> <img width="190" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/redmi-lsposed-show-games.png" alt="隱藏選單：「遊戲」前的勾已取消，其他項目維持原狀" />

5. 確認勾選後，將手機重新開機，再打開 Pikmin Bloom，確認地圖和位置是否正常。

找不到模組，或重開機後還是無法定位，請把勾選清單和遊戲提示截圖，連同手機型號、遊戲版本傳給賣場客服。

> **錯誤 12 到這裡就好。** 下方的「定位跳回」是另一種狀況。 [↑ 回到問題選單](#faq)

---

<a id="pikmin-background"></a>
### 關掉螢幕就不種花，或出現背景定位提醒

<img width="350" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-background-location.png" alt="皮克敏提醒：沒有允許存取背景執行時的位置資訊" />

**這是背景定位權限提醒，不是錯誤 12。** 如果只在關掉螢幕後才停止種花，請檢查遊戲的背景定位，不必更改 Health Connect 的步數權限。

> ⚠️ **修改定位時請注意：** 選「一律允許」後，即使切到背景，遊戲仍可讀取位置。切換實體與虛擬位置時，遊戲可能偵測到位置異常。只在遊戲開著時玩，選「僅在使用該應用程式時允許」即可。

確定需要在背景種花，再回到[皮克敏的「位置」權限](#pikmin-location)，依遊戲提示選「一律允許」，並檢查手機的省電限制。詳見[遊戲需要的權限](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/4189-required-permissions-to-play-pikmin-bloom/)。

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

1. 打開 PoGo管理器，點下方「皮克敏」頁 → **Pikmin Bloom** 卡片。
2. 點卡片右上角 **︙ →「管理」**，確認畫面上是 **Pikmin Bloom**。
3. 點「儲存空間和快取」→ **「清除儲存空間」**（部分手機叫「清除資料」）。確認要重設這個遊戲才按確定。只按「清除快取」不會重設生日選擇畫面。

   <img width="316" src="https://raw.githubusercontent.com/lokey0905/POGO_Manager/master/docs/images/nothing-pik-storage.png" alt="Pikmin Bloom 儲存空間：左邊是清除儲存空間，右邊是清除快取" />

4. 重開 Pikmin Bloom。如果再次出現生日畫面，填入**真實出生年月日**，再用原本的方式登入。

這只能重設手機上的遊戲資料，不能更改帳號登記的生日。登入資格依遊戲、地區和帳號類型而定。如果是兒童帳號或 Nintendo Account 的年齡不同，請看[皮克敏官方登入說明](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/2360-help-with-sign-in-issues/)。

---

### 步數沒有反映在盆栽背包的花苗上
盆栽背包的花苗每天最多採計 50,000 步，超過後要等隔天才會繼續累積，不代表手機停止計步。可參考[官方說明](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/faq/3343-faq-about-seedlings/)。

### 其他皮克敏問題
可參考[官方疑難排解](https://niantic.helpshift.com/hc/zh-hant/23-pikmin-bloom/section/258-troubleshooting/)。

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
