# 演習 02：メモリ版を動かす【GUI編】

[← 演習 01](01_準備_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 03 →](03_データベースを用意する_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 02 のCUI編](02_step1-memory_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `architecture/step1-memory` | 4層アーキテクチャ編 04・06 章 | 01 |

## 1. 動かす

> [!NOTE]
> **CUI でいうと**：`cd architecture/step1-memory` → `java src/grades/Main.java`

1. リポジトリ全体を開いたウィンドウで、`architecture/step1-memory/src` を右クリック → **ディレクトリをマーク → ソースルート**（[演習 01 の手順](01_準備_GUI編.md#手動で指定するstep1-memory)）
2. `src/grades/Main.java` を開き、`main` の横の ▶ を押す
3. 下の実行ウィンドウをクリックして、番号を入力する

<!-- 📷 SS: ../docs/images/intellij/ij-02-01-step1-run.png -->
> 📷 **スクショ指定：`ij-02-01-step1-run.png`**
> - 画面：step1-memory を実行して、点数に 150 を入れた状態
> - 強調：① 青い src　② 点数のエラーの表示

学生の登録 → 成績の登録 → 成績一覧の表示を試します。点数に `150` を入れると、ドメイン層のエラーが表示されます。**終了すると、データは消えます**。

> [!NOTE]
> `database/step2-jdbc` にも `grades.Main` があります。同じウィンドウで両方を読み込むと、クラス名が重複してエラーになります。step2-jdbc は、別のウィンドウで開いてください。

## 2. 層の約束を確認する

> [!NOTE]
> **CUI でいうと**：`grep -rl "import grades.dataaccess" architecture/step1-memory/src`

1. `src` を右クリック → **ファイルで検索**
2. `import grades.dataaccess` を検索し、見つかるのが `Main.java` と `dataaccess` の中だけであることを確認する
3. `domain` フォルダで `import` を検索し、`java.util` と `grades.domain` 以外がないことを確認する

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ▶ が出ない | `architecture/step1-memory/src` をソースルートに指定したか。SDK が 25 か |
| 日本語の入力が文字化けする | ファイルエンコーディングとコンソールが UTF-8 か確認する |

---

[← 演習 01](01_準備_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 03 →](03_データベースを用意する_GUI編.md)
