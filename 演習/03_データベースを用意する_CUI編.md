# 演習 03：データベースを用意する【CUI編】

[← 演習 02](02_step1-memory_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 04 →](04_パスワードの渡し方_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 03 のGUI編](03_データベースを用意する_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `database/db`、`architecture/db`、`frontend/db` | データベース編 07〜09 章 | 01 |

## どのフォルダで実行するか

| このあと進める演習 | 実行するフォルダ | 備考 |
|---|---|---|
| 05（step2-jdbc） | `database/` | |
| 06（step3-spring） | `architecture/` | テーブルは `database/db` と同じ |
| 07（frontend） | `frontend/` | ログイン用の `users` テーブルがある。**演習 07 の前に流し直す** |

<img src="../docs/images/database/er-04-01-logical.svg" alt="成績管理のテーブル。departments、teachers、courses、students、enrollments の関係を表す ER 図" width="420">

## テーブルを作り、サンプルデータを入れる

```mermaid
flowchart LR
    A["データベースを作る<br>CREATE DATABASE"] --> B["テーブルを作る<br>01_schema.sql"] --> C["サンプルデータを入れる<br>02_seed.sql"]
```

PostgreSQL にデータベース `grades_db` を作り、テーブルとサンプルデータを入れます。PostgreSQL を起動してから、まず**リポジトリのルート**（`PRMN_SYSTEM_Sample`）で、**動かすサンプルのフォルダ**（上の表）に移動します。次は、演習 05 の場合です。

```bash
cd database          # 演習 06 は cd architecture、演習 07 は cd frontend
```

続けて、次の 3 行を実行します。テーブルの作り方と SQL の基本は、[データベース編 08 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/08_SQL_DDL.md)・[09 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/09_SQL_基本操作.md)にあります。

```bash
psql -U postgres -c "CREATE DATABASE grades_db"
psql -U postgres -d grades_db -f db/01_schema.sql
psql -U postgres -d grades_db -f db/02_seed.sql
```

`psql` は、PostgreSQL に接続して SQL を実行するコマンドです。`-` で始まる部分（オプション）で、「誰として」「どのデータベースに」「何を実行するか」を指定します。

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 | この例では |
|---|---|---|
| `-U postgres` | 接続する**ユーザー**（User）の名前 | `postgres`（PostgreSQL を入れたときに作られる管理者） |
| `-d grades_db` | 接続する**データベース**（database）の名前 | `grades_db`。省略すると、ユーザー名と同じ名前のデータベースに接続する |
| `-c "SQL 文"` | `"` で囲んだ **SQL 文を 1 つ実行**して終了する（command） | `CREATE DATABASE grades_db`（データベースを作る） |
| `-f ファイル` | **ファイルに書かれた SQL** を上から順に実行して終了する（file） | `db/01_schema.sql`（テーブルを作る）、`db/02_seed.sql`（サンプルデータを入れる） |

</details>

終わったら、テーブルができたことを確かめて、ルートに戻ります。

```bash
psql -U postgres -d grades_db -c "\dt"      # 5 つの表（frontend の場合は users を含む 6 つ）
cd ..
```

`database "grades_db" already exists` と出た場合は、すでに作ってあるので、そのまま次の行に進みます。

- 1 行目に `-d` がないのは、`grades_db` を**これから作る**ので、まだ接続できないためです。
- `-f` のパスは、今いるフォルダから見た場所です。そのため、サンプルのフォルダに `cd` してから実行します。
- 実行すると、ユーザー `postgres` の**パスワード**を聞かれます（PostgreSQL を入れたときに決めたもの）。入力しても画面には表示されません。
- `-c` も `-f` も付けずに `psql -U postgres -d grades_db` とすると、SQL を 1 行ずつ打ち込める画面になります（`\q` で終了）。

> [!WARNING]
> **Windows で `enrollments` や外部キー（`foreign key`）のエラーが出るとき**：`psql` の文字コードが UTF-8 ではないのが原因です。`.sql` ファイルの日本語を読み違えて、一部の `INSERT` が失敗し、そのあとの `INSERT`（`courses` や `enrollments`）も、つながりを失ってエラーになります。先に環境変数 `PGCLIENTENCODING` を `UTF8` にしてから、`01_schema.sql` → `02_seed.sql` の順に流し直してください（コマンドプロンプトは `set PGCLIENTENCODING=UTF8`、PowerShell は `$env:PGCLIENTENCODING = 'UTF8'`）。

> [!WARNING]
> `01_schema.sql` は、学習用に**テーブルを先に全部消してから作り直します**。すでに大事なデータが入っている `grades_db` には流さないでください。やり直したいときも、`01_schema.sql` → `02_seed.sql` の順に流し直せば、最初の状態に戻ります。

---

[← 演習 02](02_step1-memory_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 04 →](04_パスワードの渡し方_CUI編.md)
