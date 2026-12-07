# 演習 05：Java からデータベースを使う【GUI編】

[← 演習 04](04_パスワードの渡し方_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 06 →](06_step3-spring_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 05 のCUI編](05_step2-jdbc_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `database/step2-jdbc` | データベース編 12 章 | 03（`database/db`）、04 |

保存先が PostgreSQL の版（[database/README.md](../database/README.md)）を動かします。

## 0. データベースを用意する

使う SQL は **`database/db/`** です。**リポジトリ全体を開いたウィンドウ**で行います（サンプルのフォルダだけを開いたウィンドウには、`db/` が表示されません）。

1. PostgreSQL が起動していることを確認する
2. 右側の **Database** を開き、[演習 03](03_データベースを用意する_GUI編.md) で作ったデータソースがあることを確認する。まだない場合は、演習 03 の [1 節](03_データベースを用意する_GUI編.md#1-postgresql-に接続する)（接続）と [2 節](03_データベースを用意する_GUI編.md#2-grades_db-を作る)（`grades_db` を作る）を先に行う
3. 左のファイル一覧で `database/db/01_schema.sql` を右クリック → **実行**
4. 実行先を聞かれたら、**`grades_db` の `public`** を選んで実行する
5. 同じフォルダの `02_seed.sql` も、同じように実行する（**必ず `01` → `02` の順**）
6. Database ツールウィンドウで**更新**を押し、`grades_db → public → テーブル` に `students`、`courses`、`enrollments` など 5 つのテーブル があることを確認する

> [!WARNING]
> `01_schema.sql` は、テーブルを**消してから作り直します**。前の演習で登録したデータは消えます。

サブスクリプションがない人は、[pgAdmin で行う場合](03_データベースを用意する_GUI編.md#pgadmin-で行う場合)の手順で、`database/db/` の 2 つのファイルを順に実行します。

## 1. プロジェクトを開く

1. **ファイル → 開く** で `database/step2-jdbc` を選び、新しいウィンドウで開く
2. ライブラリのダウンロードが終わるまで待つ
3. **`src` が青色（ソースルート）** になっていることを確認する

### `pom.xml` を指定する

このサンプルが使う `pom.xml` は **`database/step2-jdbc/pom.xml`** です。フォルダを開くと、通常は自動で読み込まれます。右側に **Maven** ツールウィンドウがあり、このプロジェクトが表示されていれば完了です。

表示されないときは、次の手順で指定します。

1. 左のファイル一覧で、`pom.xml` を右クリックする
2. **Maven プロジェクトとして追加** を選ぶ
3. 右下の読み込みが終わるまで待つ

`pom.xml` はサンプルごとに別です。**別のサンプルを開いたら、そのサンプルの `pom.xml` で確認します。** `pom.xml` を書き換えたときは、**Maven** ツールウィンドウの**再読み込み**を押します。

このサンプルは、Maven の標準（`src/main/java`）ではなく、`pom.xml` の `<sourceDirectory>src</sourceDirectory>` で `src` をソースの場所にしています。そのため、`pom.xml` が読み込まれれば自動で指定されます。青くならないときは、上の手順で `pom.xml` を指定してください（ソースルートの説明は、[演習 01 の 3 節](01_準備_GUI編.md#3-ソースルートを理解する)）。

SDK が 25 かも確認します（[演習 01 の 2 節](01_準備_GUI編.md#2-jdk-25-を指定する)）。

<!-- 📷 SS: ../docs/images/intellij/ij-05-01-step2-opened.png -->
> 📷 **スクショ指定：`ij-05-01-step2-opened.png`**
> - 画面：step2-jdbc を開いたプロジェクトツリー
> - 強調：① 青い src　② pom.xml

## 2. 実行する

> [!NOTE]
> **CUI でいうと**：`export DB_PASSWORD=…` のあと、`mvn compile exec:java`

1. `src/grades/Main.java` を開き、`main` の横の ▶ を押す
2. [演習 04](04_パスワードの渡し方_GUI編.md) の手順で、実行構成の環境変数に `DB_PASSWORD` を設定する
3. もう一度実行する
4. 下の実行ウィンドウにメニューが出たら、クリックしてから番号を入力する

<!-- 📷 SS: ../docs/images/intellij/ij-05-02-run-main.png -->
> 📷 **スクショ指定：`ij-05-02-run-main.png`**
> - 画面：実行ウィンドウに成績管理のメニューが出た状態
> - 強調：① ▶　② メニューと入力欄

IntelliJ IDEA の ▶ だけで実行できるので、Maven を別にインストールする必要はありません。

<details>
<summary>Maven ツールウィンドウから実行する場合</summary>

1. 右側の **Maven** を開き、**Lifecycle → compile** をダブルクリックする
2. **Plugins → exec → exec:java** をダブルクリックする
3. パスワードのエラーが出たら、Maven の実行構成に `DB_PASSWORD` を設定する（[演習 04 の 2 節](04_パスワードの渡し方_GUI編.md#2-maven-から実行する場合)）

</details>

## 3. データが残ることを確かめる

1. 実行ウィンドウで `1`（学生を登録する）を入力し、名前、学科 ID（例：`1`）、入学年度（例：`2025`）を順に入力する。表示される**学生 ID** を控える
2. `2`（成績を登録する）を入力し、控えた学生 ID、科目 ID（例：`1`）、年度（例：`2025`）、点数（例：`80`）を順に入力する
3. `0` で終了する
4. Database ツールウィンドウで `students` と `enrollments` を開き（開いていた場合は**更新**）、追加した行があることを確認する
5. もう一度実行し、`3`（成績一覧を表示する）で、控えた学生 ID を入力して、成績が残っていることを確認する

<!-- 📷 SS: ../docs/images/intellij/ij-05-03-data-remains.png -->
> 📷 **スクショ指定：`ij-05-03-data-remains.png`**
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
| `DB_PASSWORD が設定されていません` | [演習 04](04_パスワードの渡し方_GUI編.md) |
| `relation "students" does not exist` | [演習 03](03_データベースを用意する_GUI編.md) の SQL を、`grades_db` に流したか |
| `Connection refused` | PostgreSQL が起動しているか |

---

[← 演習 04](04_パスワードの渡し方_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 06 →](06_step3-spring_GUI編.md)
