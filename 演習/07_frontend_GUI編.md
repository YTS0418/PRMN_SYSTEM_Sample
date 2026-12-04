# 演習 07：画面（Vaadin）【GUI編】

[← 演習 06](06_step3-spring_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 08 →](08_docker_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 07 のCUI編](07_frontend_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `frontend/grades-vaadin` | フロントエンド編 | 03（`frontend/db`）、04 |

Vaadin で作った画面（[frontend/README.md](../frontend/README.md)）を動かします。

## 1. データベースを用意する

使う SQL は **`frontend/db/`** です。**リポジトリ全体を開いたウィンドウ**で行います（サンプルのフォルダだけを開いたウィンドウには、`db/` が表示されません）。

1. PostgreSQL が起動していることを確認する
2. 右側の **Database** を開き、[演習 03](03_データベースを用意する_GUI編.md) で作ったデータソースがあることを確認する。まだない場合は、演習 03 の [1 節](03_データベースを用意する_GUI編.md#1-postgresql-に接続する)（接続）と [2 節](03_データベースを用意する_GUI編.md#2-grades_db-を作る)（`grades_db` を作る）を先に行う
3. 左のファイル一覧で `frontend/db/01_schema.sql` を右クリック → **実行**
4. 実行先を聞かれたら、**`grades_db` の `public`** を選んで実行する
5. 同じフォルダの `02_seed.sql` も、同じように実行する（**必ず `01` → `02` の順**）
6. Database ツールウィンドウで**更新**を押し、`grades_db → public → テーブル` に 5 つのテーブルと **`users`**（合わせて 6 つ）があることを確認する
7. `users` をダブルクリックして、`teacher01` などのユーザーがあることを確認する。パスワードは、**ハッシュ化した値**で保存されています

> [!WARNING]
> `01_schema.sql` は、テーブルを**消してから作り直します**。前の演習で登録したデータは消えます。

サブスクリプションがない人は、[pgAdmin で行う場合](03_データベースを用意する_GUI編.md#pgadmin-で行う場合)の手順で、`frontend/db/` の 2 つのファイルを順に実行します。

<!-- 📷 SS: ../docs/images/intellij/ij-07-01-users-table.png -->
> 📷 **スクショ指定：`ij-07-01-users-table.png`**
> - 画面：users テーブルのデータ
> - 強調：① パスワードの列（ハッシュ値）
> - 撮影前の準備：frontend/db の SQL を実行したあと

## 2. 開いて実行する

> [!NOTE]
> **CUI でいうと**：`cd frontend/grades-vaadin` → `./mvnw spring-boot:run`

1. **ファイル → 開く** で `frontend/grades-vaadin` を選び、新しいウィンドウで開く
2. `pom.xml` が読み込まれたことを確認する（表示されないときは、下の [`pom.xml` を指定する](#pomxml-を指定する)）。そのうえで、`src/main/java` が青、`src/test/java` が緑になっていることを確認する（ソースルート）
3. `src/main/java/grades/成績管理アプリ.java` の ▶ を押す
4. 実行構成に `DB_PASSWORD` を設定して（[演習 04](04_パスワードの渡し方_GUI編.md)）、もう一度実行する
5. `Started 成績管理アプリ` と出たら、ブラウザで <http://localhost:8080> を開く

初回は、画面用の部品のダウンロードに時間がかかります（インターネット接続が必要です）。

### `pom.xml` を指定する

このサンプルが使う `pom.xml` は **`frontend/grades-vaadin/pom.xml`** です。フォルダを開くと、通常は自動で読み込まれます。右側に **Maven** ツールウィンドウがあり、このプロジェクトが表示されていれば完了です。

表示されないときは、次の手順で指定します。

1. 左のファイル一覧で、`pom.xml` を右クリックする
2. **Maven プロジェクトとして追加** を選ぶ
3. 右下の読み込みが終わるまで待つ

`pom.xml` はサンプルごとに別です。**別のサンプルを開いたら、そのサンプルの `pom.xml` で確認します。** `pom.xml` を書き換えたときは、**Maven** ツールウィンドウの**再読み込み**を押します。

<!-- 📷 SS: ../docs/images/intellij/ij-07-02-vaadin-run.png -->
> 📷 **スクショ指定：`ij-07-02-vaadin-run.png`**
> - 画面：grades-vaadin を実行して Started が出た状態
> - 強調：① 実行構成の名前　② ログの行

![ログイン画面](../docs/images/frontend/login.png)

### ログインして確かめる

1. `teacher01`（パスワード `grades-sample`）でログインする
2. 学生一覧が表示されたら、行を選んで、その学生の成績一覧を見る
3. 右上の **ログアウト** を押し、`student01`（パスワードは同じ）でログインする
4. アドレス欄を <http://localhost:8080/students/2/transcript> に変える。「この成績は表示できません」と出れば、権限の確認が働いています

このユーザーは、開発・講義用の仮のものです。ほかのユーザーと確かめ方は、[README の一覧](../frontend/README.md#ログインできるユーザー開発講義用の仮のもの)と[「確かめてみよう」](../frontend/README.md#確かめてみよう権限)にあります。

## 3. テストを実行する

`src/test/java` を右クリック → **「すべてのテスト」を実行**します。データベースもブラウザも使いません。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ログインできない | `frontend/db/` の SQL を流したか |
| `DB_PASSWORD … が設定されていません` | [演習 04](04_パスワードの渡し方_GUI編.md) |
| `Port 8080 was already in use` | step3-spring などを停止する |
| 画面がなかなか出ない | 初回は部品の準備中。実行ウィンドウのログを見る |

---

[← 演習 06](06_step3-spring_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 08 →](08_docker_GUI編.md)
