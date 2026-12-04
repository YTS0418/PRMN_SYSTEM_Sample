# IntelliJ IDEA で進める 04：database：step2-jdbc を動かす

[← 前へ：パスワードの渡し方](03_パスワードの渡し方.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：architecture：step1・step3 を動かす →](05_architecture.md)

保存先が PostgreSQL の版（[database/README.md](../../database/README.md)）を動かします。先に、[02 章](02_データベースを用意する.md) で `database/db/` の SQL を流してください。

## 1. プロジェクトを開く

1. **ファイル → 開く** で `database/step2-jdbc` を選び、新しいウィンドウで開く
2. ライブラリのダウンロードが終わるまで待つ
3. **`src` が青色（ソースルート）** になっていることを確認する

このサンプルは、Maven の標準（`src/main/java`）ではなく、`pom.xml` の `<sourceDirectory>src</sourceDirectory>` で `src` をソースの場所にしています。そのため、`pom.xml` が読み込まれれば自動で指定されます。青くならないときは、[01 章 3 節](01_クローンとJDK.md#3-ソースルートを理解する) を見てください。

SDK が 25 かも確認します（[01 章 2 節](01_クローンとJDK.md#2-jdk-25-を指定する)）。

<!-- 📷 SS: ../images/intellij/ij-04-01-step2-opened.png -->
> 📷 **スクショ指定：`ij-04-01-step2-opened.png`**
> - 画面：step2-jdbc を開いたプロジェクトツリー
> - 強調：① 青い src　② pom.xml

## 2. 実行する

> [!NOTE]
> **CUI でいうと**：`export DB_PASSWORD=…` のあと、`mvn compile exec:java`

1. `src/grades/Main.java` を開き、`main` の横の ▶ を押す
2. [03 章](03_パスワードの渡し方.md) の手順で、実行構成の環境変数に `DB_PASSWORD` を設定する
3. もう一度実行する
4. 下の実行ウィンドウにメニューが出たら、クリックしてから番号を入力する

<!-- 📷 SS: ../images/intellij/ij-04-02-run-main.png -->
> 📷 **スクショ指定：`ij-04-02-run-main.png`**
> - 画面：実行ウィンドウに成績管理のメニューが出た状態
> - 強調：① ▶　② メニューと入力欄

IntelliJ IDEA の ▶ だけで実行できるので、Maven を別にインストールする必要はありません。

<details>
<summary>Maven ツールウィンドウから実行する場合</summary>

1. 右側の **Maven** を開き、**Lifecycle → compile** をダブルクリックする
2. **Plugins → exec → exec:java** をダブルクリックする
3. パスワードのエラーが出たら、Maven の実行構成に `DB_PASSWORD` を設定する（[03 章 3 節](03_パスワードの渡し方.md#3-maven-から実行する場合)）

</details>

## 3. データが残ることを確かめる

1. 学生を登録し、成績を登録して、`0` で終了する
2. Database ツールウィンドウで `students` と `enrollments` を開き（開いていた場合は**更新**）、追加した行があることを確認する
3. もう一度実行して、成績一覧を表示する

<!-- 📷 SS: ../images/intellij/ij-04-03-data-remains.png -->
> 📷 **スクショ指定：`ij-04-03-data-remains.png`**
> - 画面：アプリを終了したあとの enrollments テーブル
> - 強調：① 追加した行

## 4. 他の層が変わらないことを確かめる

> [!NOTE]
> **CUI でいうと**：`diff -r architecture/step1-memory/src/grades/domain database/step2-jdbc/src/grades/domain`

**リポジトリ全体を開いたウィンドウ**で行います。

1. `architecture/step1-memory/src/grades/domain` と `database/step2-jdbc/src/grades/domain` を、`Ctrl`（Mac は `⌘`）を押しながら選ぶ
2. 右クリック → **ディレクトリの比較**（`Ctrl+D`、Mac は `⌘+D`）
3. 違いが表示されないことを確認する。`usecase`、`presentation` も同じように比べる

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ▶ が出ない | `database/step2-jdbc` を開いているか。`src` が青いか |
| `DB_PASSWORD が設定されていません` | [03 章](03_パスワードの渡し方.md) |
| `relation "students" does not exist` | [02 章](02_データベースを用意する.md) の SQL を、`grades_db` に流したか |
| `Connection refused` | PostgreSQL が起動しているか |

---

[← 前へ：パスワードの渡し方](03_パスワードの渡し方.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：architecture：step1・step3 を動かす →](05_architecture.md)
