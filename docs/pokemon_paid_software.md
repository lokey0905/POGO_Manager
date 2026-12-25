[← 返回使用說明總入口](https://hackmd.io/@lokey0905/POGOManager)｜[寶可夢使用教學](https://hackmd.io/@lokey0905/pokemongo)

# 寶可夢付費軟體購買指南

> [!WARNING]
> 本頁介紹的輔助軟體會修改遊戲、攔截遊戲功能（Hook）或注入程式碼，並非遊戲官方功能。使用時可能被偵測，導致警告、暫時停權或永久封號，也可能造成遊戲閃退、資料異常或手機不穩定。付費版、進階版或官方宣稱的防偵測功能都不代表安全，也不保證帳號不會受罰；是否使用及相關損失須由使用者自行承擔。

> **最後查核：** 2026 年 12 月 17 日補查 PGTools 授權與 PaG 公告、Pokemod 方案、Shungo 月費及 PolygonX 續訂規則；其餘資料沿用 2026 年 7 月 24 日的紀錄。
> 軟體方案、點數與售價可能隨時調整，付款前請再次確認官方頁面顯示的方案、幣別、稅金與有效天數。
>
> **新台幣概算基準：** 依 2026 年 7 月 23 日臺灣銀行即期賣出牌價，`US$1 約 NT$32.3`、`€1 約 NT$37.06`。下列新台幣金額只供快速估算，不包含國外交易手續費、匯差、VAT（加值型營業稅）或其他稅金。

[TOC]

## 購買前說明

- 本頁只提供第三方軟體的方案比較與購買指引，是否購買由你自行決定。
- 本賣場以免費軟體為主，**不提供代購、代收或代付**，也不會代為聯絡軟體官方、傳送 Discord 訊息或處理付款。文中的官網、Discord 和訂閱平台連結，都不是本賣場的交易或收款管道。
- 需要贊助（進階）版本，請自行透過軟體官方管道購買。不要向來路不明的賣家購買帳號、金鑰或破解版本。
- **Discord 防詐騙：** 官方管理員和授權客服**不會主動私訊（DM）問你要不要買**。剛加入 Discord 時，常有冒用客服頭像和名字的帳號主動私訊收款，請一律忽略並封鎖。要購買時，自己從官方公告頻道（例如 PGTools 的 `・support-us`）的名單點進對方帳號再發起對話，而且**絕對不要提供任何密碼**。
- **注意自動續訂：** Patreon（Pokemod、PolygonX）和 Shungo 都是**每月自動續訂**。只想用一個月的話，付款並確認開通後，記得在下次扣款日前到該網站取消續訂（取消後，當期權益通常可以用到到期日）。
- **看不到 Discord 公告？** 先登入 Discord，用下方各軟體「官方入口」的邀請連結加入伺服器，再打開頻道或公告連結。還是看不到的話，可能需要特定身分組，請改看官網或 App 內的方案說明。
- 有免費版就先在自己的手機測試，能正常運作再購買。沒有免費版的，先確認支援的遊戲版本、手機限制和取消續訂的方式。
- 為了方便對照軟體介面，本頁保留官方英文功能名稱，括號內是台灣玩家容易理解的說法，不是逐字翻譯。本頁沿用台灣玩家常說的「色違」與「星塵」。

## 快速比較

| 軟體 | 免費方案 | 主要付費方案 | 官方購買入口 |
|---|---|---|---|
| PGTools | PaC（自動捕捉）可用普通模式自動捕捉及轉補給站 | 依功能購買 Coins（授權點數），1 Coin＝US$1；各功能分開授權，天數依方案而定 | [PGTools 官方 Discord](https://discord.gg/pgtools) |
| Pokemod | Lite（免費版）：內建搖桿、投球輔助、顯示 IV，不含虛擬 GO Plus | Pro：US$7／月（約 NT$226）<br>Ultimate：US$12／月（約 NT$388） | [Pokemod 官方網站](https://pokemod.dev/zh) |
| Shungo | 官方只列單一付費方案 | €14.99／月（約 NT$556），每份訂閱限 1 台手機 | [Shungo 官方網站](https://shungo.app/) |
| PolygonX | Trial（試用版）提供有限的基本捕捉、轉補給站及整理功能 | 透過 Patreon（會員贊助平台）取得 Credits（兌換點數），再兌換需要的金鑰 | [Evermore Labs 官方 Patreon](https://www.patreon.com/evermorelabs) |

## 依玩法選擇軟體

以下「建議」只代表功能是否符合玩法，不代表比較安全。所有自動化、攔截或注入功能都有帳號處分風險；長時間無人操作、高速跨區，或明顯超出正常遊戲行為，風險通常更高。

### 免費版能做到什麼

- ✅ **可完成：** 免費版本身可以完成主要流程，但速度或可調整的項目可能比付費版少。
- 🟡 **部分完成：** 只能輔助手動操作、有固定限制，或無法完成整個自動化流程。
- ❌ **無法完成：** 要付費方案，或官方沒有提供可確認的免費版本。

| 免費方案 | 自動團體戰 | 主動偵測色違 | 自動抓怪刷星塵 | 道具與寶可夢整理 |
|---|---|---|---|---|
| PGTools PaC | ❌ PaR 才是自動團體戰方案 | ❌ PaS 才能依色違等條件主動狙擊 | ✅ 可用 Normal Mode（普通模式）自動捕捉及轉補給站，但速度較慢 | ✅ 可設定傳送條件及道具保留數量 |
| Pokemod Lite | ❌ 沒有 Raid Pack（團體戰輔助） | 🟡 點進寶可夢的捕捉畫面後可略過非色違寶可夢，但不會主動掃描地圖或通知 | 🟡 可縮短手動點怪、投球和捕捉的時間，但沒有 vPGP 虛擬 GO Plus 自動抓怪／轉補給站 | ✅ 可批次傳送，並提供部分道具和寶可夢整理功能 |
| Shungo | ❌ 官方沒有列出免費方案 | ❌ 官方沒有列出免費方案 | ❌ 官方沒有列出免費方案 | ❌ 官方沒有列出免費方案 |
| PolygonX Trial | ❌ Trial 不包含 Battler（自動戰鬥） | ❌ Trial 沒有主動色違掃描／狙擊 | 🟡 可基本自動捕捉及轉補給站，但冷卻間隔、每日上限和篩選能力固定 | ✅ 可管理道具，並依條件傳送或批次傳送寶可夢 |

> 這裡的「主動偵測色違」是指主動掃描地圖或即時目標清單，找到色違後發出通知或自動前往。Pokemod Lite 的 `Block Non-Shiny Encounters`（略過非色違寶可夢）要等玩家點進捕捉畫面後才能判斷，所以只算部分完成。

### 建議玩法與方案

#### 自動打團體戰

- **較完整的自動流程：** Shungo Raid（團體戰模式）可依城市、座標、目標和條件自動找團體戰並捕捉；PolygonX Battler（自動戰鬥）專門處理一般團體戰，以及 Dynamax／Gigantamax（極巨化／超極巨化）戰鬥。
- **PGTools：** PaR 是自動團體戰方案，有 3、7、30 天授權。官方 2026 年 7 月的中文說明曾提到 PaR 問題較多、穩定性有限，建議先買短天數測試，付款前也先確認支援目前的遊戲版本。
- **Pokemod：** Pro 的 Raid Pack 會在已進入的團體戰中自動攻擊、閃避及略過部分動畫，但官方沒有說它能自動找團體戰、選頭目、進大廳並完成捕捉，所以不算全自動團體戰。
- **免費版：** 目前沒有任何一套可確認能免費完成整段自動團體戰。

#### 自動打道館

「道館戰」和「團體戰」是不同功能。PolygonX 官方明確表示不會加入道館戰和 PvP（玩家對戰）的自動戰鬥；本頁其他工具也沒有公開且可確認的完整自動道館攻防說明，所以本指南不把任何方案列為可自動打道館。

#### 自動偵測或捕捉色違

- **Pokemod Pro：** Shiny Scanner（色違偵測）會在地圖上顯示附近的色違並通知，可以傳送或複製座標。收到通知不代表已經抓到。
- **PGTools PaS：** 適合長時間依寶可夢、色違和其他條件自動狙擊。
- **Shungo Sniper：** 可依色違、IV（個體值）、PvP 聯盟、性別和尺寸等條件狙擊。
- **PolygonX：** Sniper（狙擊）或付費 Farmer（自動刷怪）的進階篩選可以設定色違條件，實際功能和 Credits 消耗以 Discord 最新說明為準。
- **免費版：** Pokemod Lite 只能在點進捕捉畫面後略過非色違寶可夢；PGTools PaC 和 PolygonX Trial 在一般捕捉時可能碰巧抓到色違，但不算主動偵測色違。

#### 自動抓怪刷星塵、經驗值和糖果

> ⚠️ **目前不建議大量刷糖。** 先前已有大量帳號因為刷糖被封鎖的案例。要用自動抓怪的話，每天的捕捉量請參考[寶可夢教學軟鎖段落](https://hackmd.io/@lokey0905/pokemongo#soft-lock)展開後的「建議用量」，不要整天掛著刷。

- **免費優先：** PGTools PaC 免費版可以用普通模式自動抓怪和轉補給站，持續取得捕捉帶來的星塵、經驗值和糖果。
- **免費但有限制：** PolygonX Trial 也能基本自動捕捉和轉補給站，但冷卻間隔、每日上限固定，篩選功能也較少。
- **手動輔助：** Pokemod Lite 可以擴大寶可夢顯示範圍、加快進入捕捉畫面和投球的流程，但沒有虛擬 GO Plus，不能自己長時間自動抓怪。
- **付費效率方案：** 可以考慮 Shungo Blatant（高速刷怪模式）、PolygonX Farmer、Pokemod Pro 的 vPGP 虛擬 GO Plus，或 PGTools PaC 的 Fast／Ultimate 贊助模式。
- 想搭配 Star Piece（星星碎片）提高星塵收益，要確認所選方案能不能自動使用道具；不要看到「自動抓怪」就以為會自動開星星碎片。

#### 自動孵蛋、夥伴與日常整理

- **自動孵蛋：** PGTools PaH、Pokemod Pro 的 Eggspresso、PolygonX Farmer Lite 以上和 Shungo 付費方案都有相關功能；目前沒有可確認能完整自動放孵化器、處理孵蛋流程的免費方案。
- **夥伴與禮物：** Pokemod Lite 可以快速手動送禮、開禮，Pro 才有更多自動夥伴和批次功能；Shungo、PolygonX Farmer 和 PGTools 的相關自動化依付費方案開放。
- **免費整理道具與寶可夢：** PGTools PaC、Pokemod Lite 和 PolygonX Trial 都能完成部分或大部分整理工作，適合先用免費版確認傳送條件和保留規則符不符合需求。

#### 自動火箭隊

- **Shungo** 的 Grunts（GO 火箭隊手下）／Blatant（高速刷怪）模式，以及 **PolygonX** 的付費自動化方案，可以處理 GO 火箭隊相關流程。
- **PGTools PaG** 已在 6.1.7 版重新開放，會實際和火箭隊對戰，可能消耗傷藥和活力碎片。授權和費用請看下方 [PGTools](#pgtools)。
- **Pokemod Ultimate** 的 Auto-Grunt Battler 可以自動對戰火箭隊手下，不代表幹部和老大也包含在內。
- 目前沒有可確認能長期免費完成整段流程的方案。

---

<a id="pgtools"></a>
## PGTools

### 官方入口

- 官方網站：[https://pgtools.net](https://pgtools.net)
- 官方 Discord：[https://discord.gg/pgtools](https://discord.gg/pgtools)
- [・support-us（贊助說明）](https://discord.com/channels/1012618482094968903/1012646050672169050)：查看方案和官方授權人名單。
- 中文協助：先在名單上核對 `GilbertMike` 的帳號；看得到 `chinese`（中文）頻道的話，也可以在那裡看中文說明。

> **注意：** 不要在 PGTools 官方 Discord 詢問 PolygonX 的問題，PGTools 和 PolygonX 是不同作者開發的軟體。

### 方案、費用與主要功能

PGTools 用 Coins（授權點數）購買指定功能和使用天數。依 PGTools Discord 2025 年 12 月 30 日的公開回覆，Coin 採固定美元基準價：`1 Coin＝US$1`；用其他幣別付款時，再依當時匯率換算。

下列新台幣金額依 `US$1 約 NT$32.3` 粗估。美元基準價固定，不代表新台幣實付金額固定；匯率、Skrill（電子支付）、Ko-fi（贊助平台）、信用卡或其他付款管道的手續費都可能讓實付金額增加，付款前請向官方授權人確認最終報價。

> **PaG（火箭隊）重新開放：** 依 [PGTools 2026 年 12 月 8 日公告](https://discord.com/channels/1012618482094968903/1012645850796802068/1579788644120788993)，6.1.7 版重新開放 PaG，聖誕節期間另有限時 7 天體驗（登入 PGTools 帳號後啟用），活動期限以公告為準。
>
> 下表 PaG 和 PaG＋PaC 的價格是該公告列出的價格，**沒有註明天數**。購買前請在 App 的授權頁確認現價和有效期限，不要直接當成 30 天。舊版 PaG U 目前未確認是否恢復販售。

| 方案 | 官方費用 | 約新台幣 | 主要功能 |
|---|---:|---|---|
| PaC（自動捕捉贊助版） | 3 Coins／30 天（US$3） | 約 NT$97 | 免費版已有普通捕捉和轉補給站；贊助版開放 Fast／Ultimate 模式、自動孵蛋、夥伴等功能 |
| PaG（GO 火箭隊） | 3 Coins（US$3） | 約 NT$97 | 自動對戰火箭隊，天數未註明 |
| PaG + PaC | 4 Coins（US$4） | 約 NT$129 | 火箭隊＋捕捉贊助版，天數未註明 |
| PaS 試用（狙擊試用版） | 5 Coins／7 天（US$5） | 約 NT$162 | 自動狙擊、搜尋色違，以及依條件篩選和捕捉寶可夢 |
| PaS（狙擊完整版） | 12 Coins／30 天（US$12） | 約 NT$388 | PaS 完整版 |
| PaC + PaS（捕捉＋狙擊） | 13 Coins／30 天（US$13） | 約 NT$420 | 同時使用 PaC 和 PaS |
| PaH（自動孵蛋） | 1 Coin／30 天（US$1） | 約 NT$32 | Hatching Machine（自動孵蛋），自動處理孵蛋流程 |
| PaK（變隱龍搜尋） | 3 Coins／30 天（US$3） | 約 NT$97 | Kecleon Hunter（變隱龍搜尋） |
| PaR（自動團體戰） | 3 Coins／3 天（US$3） | 約 NT$97 | 短期使用 |
| PaR（自動團體戰） | 5 Coins／7 天（US$5） | 約 NT$162 | 一週授權 |
| PaR（自動團體戰） | 12 Coins／30 天（US$12） | 約 NT$388 | 30 天授權 |

### 購買步驟

1. 從 [PGTools 官方網站](https://pgtools.net)下載 `FINAL APK`（正式版安裝檔），或直接用 PoGo管理器寶可夢頁的「PGTools【自動抓】」下載。
2. 用 Play 商店版 Pokémon GO 和 GPS JoyStick 測試免費的 PaC，確認在自己的手機上能正常運作。
3. 加入 [PGTools 官方 Discord](https://discord.gg/pgtools)。
4. 先看 `・support-us` 頻道的最新方案和授權人名單。
5. 需要中文協助的話，先在名單上核對 `GilbertMike` 的帳號再聯絡，不要只看暱稱。**對方主動私訊你的，一律不要理會。**
6. 告知要購買的方案和天數，確認需要的 Coins 和含手續費的總價。
7. 名單上 `GilbertMike` 列有支付寶、微信支付、PayMe、Ko-fi 和 Skrill；實際可用的付款方式依地區和當下的回覆為準。
8. 成為贊助者後會取得 PGTools 帳號。之後加值時，只需要提供 PGTools 使用者名稱或 ID，**不要提供密碼**。
9. 可以用官方的 [Discord 贊助身分連結](https://management.pgtools.net/oauth2/discord)，把 PGTools 授權連結到 Discord，取得 Sponsor（贊助者）身分組。

### 使用限制

- 只支援實體、已取得 Root（最高系統權限）的 Android 手機。
- 不支援模擬器、MuMu、BlueStacks、VMOS 或 iOS；也不支援雙開版本（小米應用雙開、Island）和三星版本寶可夢。
- 官方要求先測試免費的 PaC，確認可以運作後再購買授權。
- 購買前請確認 PGTools 支援手機上安裝的 Pokémon GO 版本。正式版和測試版的支援清單可能不同，可以在 PoGo管理器寶可夢頁的「目標 Pokémon GO 版本」查看。

---

<a id="pokemod"></a>
## Pokemod

### 官方入口

- 官方網站：[https://pokemod.dev/zh](https://pokemod.dev/zh)
- 官方 Discord：[https://discord.gg/pokemod](https://discord.gg/pokemod)
- 官方 Patreon：[https://www.patreon.com/pokemod/join](https://www.patreon.com/pokemod/join)
- 其他付款方式：[https://pokemod.dev/zh/payment](https://pokemod.dev/zh/payment)

### 方案與費用

依 [Pokemod 功能表](https://pokemod.dev/features)和 [Ultimate 說明](https://pokemod.dev/ultimate)整理。「同時使用數」是同一時間可以執行幾個 Pokemod，不是可以儲存幾個遊戲帳號。

| 方案 | 每月費用 | 同時使用數 | 適合用途 |
|---|---:|---|---|
| Lite（免費版） | 免費 | 官方未標示 | 手動抓怪、看 IV、投球輔助、內建搖桿 |
| Pro（進階版） | US$7（約 NT$226） | 3 個 Root 版 | 主動偵測色違、虛擬 GO Plus、團體戰輔助、自動孵蛋 |
| Ultimate（旗艦版） | US$12（約 NT$388） | 3 個 Root 版＋1 個免 Root 測試版 | 自動對戰火箭隊手下、保留捕捉機會、雲端備份、試用免 Root 版 |

Patreon 結帳時可能依所在地加收稅金，或顯示換算後的當地幣別，以結帳頁為準。免 Root 版仍在測試中，不代表所有手機或功能都支援。

### Lite（免費版）主要功能

- Built-in Joystick（內建搖桿）：可匯入 GPX 路線。這是 Pokemod 裡的搖桿，和 GPS JoyStick 是不同工具，兩套擇一使用。
- Encounter Stats、Show IVs in Inventory：在捕捉畫面或寶可夢列表查看 IV（個體值）。
- Encounter Tweaks（捕捉畫面調整）：略過進場和捕捉動畫。Instant Catch（快速捕捉）會在捕捉成功後直接回到地圖。
- Block Non-Shiny Encounters（略過非色違）：點選野生寶可夢後才判斷，**不會主動掃描地圖**。
- Perfect Throw、Headshot（投球與瞄準輔助）：協助投球，不保證一定抓到。
- First Aid Kit（快速操作輔助）：略過部分對話和獎勵畫面。
- Inventory Tweaks、Swift Gift、Remove Buddy、Spawn Booster：批次傳送寶可夢、快速送禮／開禮、一鍵收回夥伴、擴大寶可夢顯示範圍。**Lite 不含虛擬 GO Plus。**

### Pro（進階版）比 Lite 多什麼？

- Shiny Scanner（色違偵測）、Live Feed（即時目標清單）：主動找色違、查看目標。
- vPGP Tweaks（虛擬 GO Plus，舊版稱 vPGP³）：自動抓怪、轉補給站。
- Raid Pack（團體戰輔助）：協助進場後的對戰，不是從找團體戰到抓頭目的全自動流程。
- Eggspresso（自動孵蛋）、Tamagotchi（自動照顧夥伴）、Berry Master（自動餵樹果）。
- Magic Bag（自動整理道具）、Mass Gift（批次送禮）、Auto Quests 和 Quest Tweaks（調查課題輔助）、Transfer on Catch（捕捉後自動傳送）。
- Tap to Teleport（點地圖傳送）、Tap On Map（點地圖捕捉或轉補給站）、Cooldown Tracker（冷卻時間紀錄）。
- Enhanced Radar Positioning（火箭隊雷達加強）、PvP Metrics（PvP 排名資料）、Instant Loading、Performance Mode、Incognito Mode。

### Ultimate（旗艦版）比 Pro 多什麼？

- Auto-Grunt Battler：自動對戰 GO 火箭隊手下。舊版教學裡的 Team Blastoff 目前已不在功能表上，不要當成選購依據。
- Encounter Saver：保留上一次的捕捉機會，之後再抓。點進另一隻寶可夢的捕捉畫面，就會覆蓋原本的紀錄。
- Cloud Backup（備份 Pokemod 設定）和 Rootless Beta Access（免 Root 測試版資格）。

### 購買步驟

1. 先從 [Pokemod 官方網站](https://pokemod.dev/zh)或 PoGo管理器寶可夢頁安裝並測試 Lite。
2. 在已取得 Root 權限的 Android 手機上，確認 Pokemod 支援目前的 Play 商店版 Pokémon GO。想用免 Root 測試版的話，先看 Ultimate 的裝置限制。
3. 點官網的「訂閱／加入我們」，或直接前往[官方 Patreon](https://www.patreon.com/pokemod/join)。
4. Patreon 不適用的話，可以用官網的[其他付款方式頁面](https://pokemod.dev/zh/payment)，依國家選擇可用的管道。
5. 核對方案是 Pro 還是 Ultimate，確認總價和續訂日後再付款。完成後依官方流程連結 Discord，回到 App 確認授權等級。

> 官網另列有 Bitcoin（比特幣）「贊助我們」地址，但單純贊助不等於訂閱，不會自動開通 Pro。要取得 Pro 或 Ultimate，請使用明確列出方案名稱和權益的付款頁。

---

<a id="shungo"></a>
## Shungo

### 官方入口

- 官方網站：[https://shungo.app/](https://shungo.app/)
- 官方使用說明：[https://docs.shungo.app/](https://docs.shungo.app/)
- 官方 Discord：[https://discord.gg/shungo](https://discord.gg/shungo)

### 方案與費用

| 方案 | 費用 | 手機數 | 說明 |
|---|---:|---:|---|
| Shungo 月費方案 | €14.99／月（約 NT$556） | 1 台 | 包含所有功能和後續更新，每月自動續訂，可以從網站帳號後台取消 |

[Shungo 官網](https://shungo.app/)和 [Discord 購買說明](https://discord.com/channels/1128258340342988841/1298826431803035710)只列單一月費方案，沒有免費試用。要在多台手機同時使用，每台都要個別訂閱；帳號共用可能導致授權被撤銷且不退款，訂閱也不能轉移到另一個帳號。

### 主要模式與功能

- Sniper（狙擊模式）：依寶可夢、色違、IV（個體值）、PvP（玩家對戰）聯盟、性別和尺寸等條件搜尋並捕捉目標。
- Raid（團體戰模式）：依城市、自訂座標和範圍自動打一般團體戰並捕捉目標。
- Dynamax（極巨化模式）：自動處理 Dynamax／Gigantamax（極巨化／超極巨化）戰鬥。
- Blatant（高速刷怪模式）：高速捕捉、轉補給站、打敗 GO 火箭隊成員，累積經驗值、星塵和糖果等資源。
- Grunts（GO 火箭隊手下模式）：自動處理 GO 火箭隊手下相關流程。
- Manager（日常管理模式）：處理禮物、夥伴、治療、道具和寶可夢整理。
- Kecleon（變隱龍搜尋模式）：搜尋變隱龍。

### 手機需求與限制

- 只支援已取得 Root（最高系統權限）的 Android 手機，不支援 iOS。
- 一份訂閱預設只能綁定 1 台手機。
- 官方說明宣稱支援各版本 Pokémon GO，但遊戲更新後，仍要先確認 Shungo 最新公告和相容狀態。
- Shungo 內建定位功能；Blatant（高速刷怪）模式要依路線移動的話，官方仍建議搭配 Joystick（定位搖桿）。

### 購買步驟

1. 到 [Shungo 官方網站](https://shungo.app/)註冊或登入帳號。
2. 先確認登入方式和帳號正確。同一個電子郵件分別用 Google、Discord、Facebook 或 Shungo 登入，可能會被建立成不同帳號。
3. 點 `Buy Now`（立即購買）或 `Get Started`（開始使用），確認方案是 €14.99／月（約 NT$556）、訂閱的帳號，以及自動續訂條件。
4. 在官方導向的 Stripe（線上金流平台）結帳頁完成付款。官方列出的方式有信用卡、Google Pay 和 Apple Pay，也可以透過 Google Pay／Apple Pay 使用 PayPal。
5. 回到網站帳號後台確認訂閱狀態，再依[官方安裝說明](https://docs.shungo.app/)完成設定。
6. 不再使用的話，請在下次續訂日前從網站帳號後台取消。

---

<a id="polygonx"></a>
## PolygonX

### 官方入口

- 開發團隊：Evermore Labs
- 官方 Patreon：[https://www.patreon.com/evermorelabs](https://www.patreon.com/evermorelabs)
- Discord 分享連結：[https://discord.gg/Uebm3ebsjd](https://discord.gg/Uebm3ebsjd)（一般邀請連結，可能過期）

### Patreon 會員費用

Patreon 會員等級決定每月可以拿到多少 Credits（兌換點數），**不是直接購買某一種金鑰**。下表依 [Discord 會員說明](https://discord.com/channels/1349415853107580958/1349462175210541197)和 2026 年 7 月 24 日官方頁面顯示的 EUR（歐元）月費整理，結帳時另加 VAT（加值型營業稅）：

| Patreon 等級 | 每月費用（約新台幣） | PolygonX 兌換點數（Credits） |
|---|---:|---:|
| Wood Tier（木材級） | €4.99（約 NT$185） | 5 |
| Stone Tier（石材級） | €9.99（約 NT$370） | 10 |
| Redstone Tier（紅石級） | €14.99（約 NT$556） | 15 |
| Iron Tier（鐵級） | €18.99（約 NT$704） | 20 |
| Gold Tier（黃金級） | €26.99（約 NT$1,000） | 30 |
| Lapislazuli Tier（青金石級） | €35.99（約 NT$1,334） | 40 |
| Emerald Tier（綠寶石級） | €49.99（約 NT$1,853） | 60 |
| Quartz Tier（石英級） | €69.99（約 NT$2,594） | 90 |
| Diamond Tier（鑽石級） | €99.99（約 NT$3,706） | 150 |
| Netherite Tier（獄髓級） | €199.99（約 NT$7,412） | 300 |

Patreon 可能依你所在的地區，把歐元價格換算成美元、新加坡幣或其他幣別顯示；這只是 Patreon 的幣別換算，不代表 PolygonX 改價或 Credits 數量改變。實付金額以結帳頁顯示的幣別、換算金額和 VAT 為準。

> **先看續訂日，再決定何時買。** 依 [2026 年 12 月 1 日公告](https://discord.com/channels/1349415853107580958/1349461835409129532)，會員改成訂閱滿一個月才續訂，不再一律每月 1 日扣款。金鑰跟著當期訂閱到期，不是從兌換那天起算一個月；晚兌換不會補天數，實際日期請看 Patreon。

### 免費 Trial（試用版）

2026 年 7 月查核時，PolygonX 官方 Discord 的功能表列有 Trial（試用版），不需要先購買 Patreon Credits。當時列出的限制和基本功能有：

- 1.4 公里 Geofence（活動範圍限制）。
- 道具管理，以及依條件傳送或批次傳送寶可夢。
- 道具不足時進行基本的轉補給站，並可設定捕捉需要的最低寶可夢球數。
- 不含篩選條件的基本捕捉。
- 固定、不可自訂的冷卻間隔和每日上限。

Trial 適合先確認手機、官方 Pokémon GO 和 PolygonX 能不能正常運作；付費前請先用 Trial 實測。

### 金鑰種類與所需點數

下表是 [PolygonX Discord 會員頻道](https://discord.com/channels/1349415853107580958/1349462175210541197) **2025 年公布的舊點數表**，和部分社群教學的數字不同。這是查詢用的歷史資料，不是現行報價；請先在兌換頁確認需要的點數，再選 Patreon 等級。

| 金鑰 | 當時所需點數 | 用途 | 依舊表可涵蓋的最低會員等級 |
|---|---:|---|---|
| Farmer Lite（自動刷怪輕量版） | 5 | 基本自動刷怪和重複操作 | Wood Tier（木材級） |
| Farmer Standard（自動刷怪標準版） | 10 | 自動刷怪的標準方案 | Stone Tier（石材級） |
| Farmer Premium（自動刷怪進階版） | 20 | 進階自動化和篩選 | Iron Tier（鐵級） |
| Farmer Platinum（自動刷怪白金版） | 30 | 高階自動刷怪 | Gold Tier（黃金級） |
| Farmer Titanium（自動刷怪鈦金版） | 40 | 最高階自動刷怪 | Lapislazuli Tier（青金石級） |
| Sniper（狙擊） | 10 | 狙擊和目標篩選 | Stone Tier（石材級） |
| Battler（自動戰鬥） | 15 | 團體戰和 Dynamax／Gigantamax（極巨化／超極巨化）戰鬥自動化 | Redstone Tier（紅石級） |

> 舊表還列有 Purifier（自動淨化），但 2026 年 2 月 28 日更新的功能表已經沒有這項獨立金鑰，目前未確認還能不能購買。

### 官方公開列出的主要功能

- 自動捕捉和傳送寶可夢。
- 自動轉補給站。
- 自動進行火箭隊戰鬥。
- 自動進行傳說團體戰，以及 Dynamax（極巨化）和 Gigantamax（超極巨化）戰鬥。
- 依方案使用目標篩選、行動優先順序、活動範圍限制和其他 Farmer（自動刷怪）功能。
- 官方明確表示不會加入道館戰和 PvP（玩家對戰）自動戰鬥等直接影響其他玩家的功能。

### 購買步驟

1. 先用 Trial（試用版）確認手機能正常啟動 PolygonX 和官方 Pokémon GO。
2. 到 PolygonX Discord 核對功能、金鑰名稱、最新點數需求和到期日。
3. 前往 [Evermore Labs 官方 Patreon](https://www.patreon.com/evermorelabs)，選擇點數足夠的等級。
4. 付款前核對幣別、稅金、總價和續訂日期。
5. 付款後依官方提示連結 Discord，確認收到點數。
6. 依官方流程兌換金鑰，並核對到期日。

### PolygonX Discord 短網址說明

- 2026 年 7 月查核時，`https://discord.gg/polygonx` 是無效邀請；Patreon 文字裡寫的 `https://discord.com/polygonx` 也打不開。
- 當時沒有找到官方自訂的短網址。一般邀請連結可能被建立者撤銷或設定期限；上面的連結失效時，需要請還在伺服器裡的成員重新產生。

---

## 資料來源

- [PGTools 官方網站](https://pgtools.net)
- [PGTools 官方管理介面](https://management.pgtools.net/app-screen)
- [PGTools 官方 Discord](https://discord.gg/pgtools) 的 `・support-us`、`features📝`、`chinese` 頻道，2025 年 12 月 30 日關於 Coin 美元基準價的公開回覆，以及 2026 年 12 月 8 日的 PaG 公告
- [Pokemod 官方網站](https://pokemod.dev/zh)、[功能表](https://pokemod.dev/features)、[Ultimate 說明](https://pokemod.dev/ultimate)
- [Pokemod 官方 Patreon](https://www.patreon.com/pokemod/join)
- [Pokemod 官方 Discord](https://discord.gg/pokemod)
- [Shungo 官方網站](https://shungo.app/)
- [Shungo 官方 FAQ](https://docs.shungo.app/info/faq)
- [Shungo 官方功能說明](https://docs.shungo.app/info/showcase)
- [Shungo 官方 Raid（團體戰）模式說明](https://docs.shungo.app/settings/raid-mode)
- [Shungo 官方 Sniper（狙擊）模式說明](https://docs.shungo.app/settings/sniper)
- [Shungo 官方購買說明](https://docs.shungo.app/info/purchase)
- [Shungo 官方 Discord](https://discord.gg/shungo)
- [Evermore Labs 官方 Patreon](https://www.patreon.com/evermorelabs)
- PolygonX 官方 Discord 的 `features` 與會員頻道，以及 2026 年 12 月 1 日的續訂公告
- [Discord 官方自訂邀請連結說明](https://support.discord.com/hc/en-us/articles/115001542132-Custom-Invite-Link)
- [Pokémon GO 官方遊戲用語簡介](https://niantic.helpshift.com/hc/zh-hant/6-pokemon-go/faq/122-glossary/?hl=zh_hant&l=zh-Hant)
- [Pokémon GO 官方捕捉說明](https://niantic.helpshift.com/hc/zh-hant/6-pokemon-go/faq/102-finding-catching-wild-pokemon/?l=zh-Hant&p=web)
- [臺灣銀行牌告匯率（新台幣概算依據）](https://rate.bot.com.tw/xrt?Lang=zh-TW)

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
