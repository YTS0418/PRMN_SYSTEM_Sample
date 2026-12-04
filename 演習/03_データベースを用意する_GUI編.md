# 演習 03：データベースを用意する【GUI編】

[← 演習 02](02_step1-memory_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 04 →](04_パスワードの渡し方_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 03 のCUI編](03_データベースを用意する_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `database/db`、`architecture/db`、`frontend/db` | データベース編 07〜09 章 | 01 |

`psql` の代わりに、IntelliJ IDEA の **Database** ツールウィンドウ（右側の円柱のアイコン）で、データベースを作り、テーブルを見ます。

> [!IMPORTANT]
> SQL の実行とテーブルのデータ表示には、Ultimate のサブスクリプションが必要です（[演習の目次](README.md#サブスクリプションultimateの有無)）。ない人は、[pgAdmin で行う場合](#pgadmin-で行う場合)に進んでください。

この演習は、**リポジトリ全体を開いたウィンドウ**で行います（`db/` の SQL ファイルが見えるため）。PostgreSQL は起動しておきます。

## 1. PostgreSQL に接続する

> [!NOTE]
> **CUI でいうと**：`psql -U postgres`

1. 右側の **Database** を開き、**＋ → データソース → PostgreSQL** を選ぶ
2. 次の値を入れる

   | 項目 | 値 |
   |---|---|
   | ホスト | `localhost` |
   | ポート | `5432` |
   | ユーザー | `postgres` |
   | パスワード | PostgreSQL を入れたときに決めたもの |
   | データベース | `postgres`（`grades_db` は、まだないため） |

3. 下に **ドライバーファイルのダウンロード** が出たら、押す
4. **接続テスト** が成功したら、**OK**

<!-- 📷 SS: ../docs/images/intellij/ij-03-01-add-datasource.png -->
> 📷 **スクショ指定：`ij-03-01-add-datasource.png`**
> - 画面：Database ツールウィンドウの「＋ → データソース」のメニュー
> - 強調：① ＋　② PostgreSQL

<!-- 📷 SS: ../docs/images/intellij/ij-03-02-datasource-settings.png -->
> 📷 **スクショ指定：`ij-03-02-datasource-settings.png`**
> - 画面：データソースの設定画面（接続テストが成功した状態）
> - 強調：① ホスト・ポート・ユーザー・データベース　② 接続テスト
> - 撮影前の準備：パスワードは伏せ字のまま撮る

## 2. `grades_db` を作る

> [!NOTE]
> **CUI でいうと**：`psql -U postgres -c "CREATE DATABASE grades_db"`

1. 追加したデータソースを右クリック → **新規 → クエリコンソール**
2. 次の SQL を入力し、左の ▶（`Ctrl+Enter`、Mac は `⌘+Enter`）で実行する

   ```sql
   CREATE DATABASE grades_db;
   ```

3. データソースの**プロパティ**を開き（右クリック → プロパティ）、**データベース**を `grades_db` に変えて、**OK**

<!-- 📷 SS: ../docs/images/intellij/ij-03-03-create-database.png -->
> 📷 **スクショ指定：`ij-03-03-create-database.png`**
> - 画面：クエリコンソールで CREATE DATABASE を実行したあと
> - 強調：① SQL　② 実行ボタン　③ 成功のメッセージ

`already exists` と出た場合は、すでに作ってあります。手順 3 に進んでください。

## 3. テーブルとサンプルデータを入れる

> [!NOTE]
> **CUI でいうと**：`psql -U postgres -d grades_db -f db/01_schema.sql`（`02_seed.sql` も同じ）

流す SQL は、**これから動かすサンプルのフォルダ**のものを使います。

| 動かすサンプル | 流すファイル |
|---|---|
| `database/step2-jdbc`（演習 05） | `database/db/` |
| `architecture/step3-spring`（演習 06） | `architecture/db/` |
| `frontend/grades-vaadin`（演習 07） | `frontend/db/`（ログイン用の `users` テーブルがある） |

> [!WARNING]
> `01_schema.sql` は、学習用に**テーブルを先に全部消してから作り直します**。大事なデータが入っている `grades_db` には流さないでください。やり直したいときは、`01_schema.sql` → `02_seed.sql` の順に流し直します。

1. 左のファイル一覧で `01_schema.sql` を右クリック → **実行**
2. 実行先を聞かれたら、手順 1・2 で作ったデータソースの **`grades_db` の `public`** を選んで実行する
3. 同じように、`02_seed.sql` を実行する（**順番を守る**）

<!-- 📷 SS: ../docs/images/intellij/ij-03-04-run-sql-file.png -->
> 📷 **スクショ指定：`ij-03-04-run-sql-file.png`**
> - 画面：01_schema.sql を右クリックして実行を選ぶところ
> - 強調：① ファイル　② 実行

<!-- 📷 SS: ../docs/images/intellij/ij-03-05-sql-target.png -->
> 📷 **スクショ指定：`ij-03-05-sql-target.png`**
> - 画面：SQL の実行先（データソースとスキーマ）を選ぶ画面
> - 強調：① grades_db の public　② 実行ボタン

> [!NOTE]
> CUI編の README にある、Windows の `PGCLIENTENCODING`（文字化け）の対処は、IDE から実行する場合は不要です。ファイルのエンコーディングが UTF-8 であることだけ確認してください。

## 4. テーブルを見る

1. Database ツールウィンドウで、**更新**ボタンを押す
2. `grades_db → public → テーブル` を開く
3. `students` を**ダブルクリック**すると、データが表で表示される

<!-- 📷 SS: ../docs/images/intellij/ij-03-06-table-tree.png -->
> 📷 **スクショ指定：`ij-03-06-table-tree.png`**
> - 画面：Database ツールウィンドウでテーブル一覧を開いた状態
> - 強調：① 更新　② grades_db → public → テーブル

<!-- 📷 SS: ../docs/images/intellij/ij-03-07-table-data.png -->
> 📷 **スクショ指定：`ij-03-07-table-data.png`**
> - 画面：students テーブルのデータを表示した画面
> - 強調：① テーブル名　② データの表
> - 撮影前の準備：02_seed.sql を実行したあと

テーブルの一覧が出ないときは、データソースのプロパティの**スキーマ**タブで、`grades_db` の `public` にチェックを入れます。

SQL でも確認できます（クエリコンソールの実行先が `grades_db` になっていること）。

```sql
SELECT * FROM students;
```

テーブルを右クリック → **ダイアグラム** で ER 図も表示できます。資料の図と見比べてみましょう。

<img src="../docs/images/database/er-04-01-logical.svg" alt="成績管理のテーブルの ER 図" width="420">

> [!TIP]
> データソースは、**プロジェクトごと**に保存されます。サンプルのフォルダを別ウィンドウで開いたときにも使いたい場合は、データソースを右クリックして**グローバル**に移してください。

## pgAdmin で行う場合

サブスクリプションがない人は、PostgreSQL と一緒に入る pgAdmin で、同じことができます。接続の登録と画面の見方は、[データベース編 07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/データベース/07_PostgreSQL環境構築.md)にあります。

1. pgAdmin でサーバーに接続する
2. **Databases** を右クリック → **Create → Database** で、`grades_db` を作る
3. `grades_db` を選んで **Query Tool** を開き、**Open File** で `01_schema.sql` を開いて実行する。続けて `02_seed.sql` を実行する
4. `grades_db → Schemas → public → Tables` を開き、`students` を右クリック → **View/Edit Data → All Rows**

## CUI との対応

| `psql` | IntelliJ IDEA |
|---|---|
| `psql -U postgres` | データソースに接続する |
| `-c "SQL 文"` | クエリコンソールで実行する |
| `-f ファイル` | `.sql` ファイルを右クリック → 実行 |
| `\dt` | `public → テーブル` を開く |
| `\q` | 不要（コンソールのタブを閉じる） |

## 困ったとき

| 症状 | 確認すること |
|---|---|
| `Connection refused` | PostgreSQL が起動しているか、ポート番号が合っているか |
| `password authentication failed` | パスワードが、PostgreSQL を入れたときのものか |
| `relation ... already exists`、テーブルが `postgres` の下にできた | 実行先が `grades_db` になっていない。実行先を選び直して、`01_schema.sql` から流す |
| 外部キー（`foreign key`）のエラー | `01_schema.sql` → `02_seed.sql` の順に流し直す |

---

[← 演習 02](02_step1-memory_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 04 →](04_パスワードの渡し方_GUI編.md)
