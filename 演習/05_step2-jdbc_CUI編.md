# 演習 05：Java からデータベースを使う【CUI編】

[← 演習 04](04_パスワードの渡し方_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 06 →](06_step3-spring_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 05 のGUI編](05_step2-jdbc_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `database/step2-jdbc` | データベース編 12 章 | 03（`database/db`）、04 |

## 0. データベースを用意する

**リポジトリのルート**（`PRMN_SYSTEM_Sample`）で、次を順に実行します。PostgreSQL は起動しておきます。`grades_db` をまだ作っていない場合は、先に `psql -U postgres -c "CREATE DATABASE grades_db"` を実行します。

```bash
cd database
psql -U postgres -d grades_db -f db/01_schema.sql
psql -U postgres -d grades_db -f db/02_seed.sql
psql -U postgres -d grades_db -c "\dt"
cd ..
```

最後の `\dt` で、5 つの表が表示されれば準備完了です。`psql` のたびに、`postgres` のパスワードを聞かれます。エラーが出たときは、[演習 03](03_データベースを用意する_CUI編.md) を見てください。

> [!WARNING]
> `01_schema.sql` は、テーブルを**消してから作り直します**。前の演習で登録したデータは消えます。

## 1. 動かす

リポジトリのルートで実行します。先に、[演習 04](04_パスワードの渡し方_CUI編.md) の `DB_PASSWORD` を、同じターミナルで設定してください。

JdbcClient の使い方と、Repository の実装は、[データベース編 12 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/12_JavaからDBを使う_JDBC.md)にあります。

```bash
cd database/step2-jdbc
mvn compile exec:java
```

`mvn` は、**今いるフォルダの `pom.xml`**（ここでは `database/step2-jdbc/pom.xml`）を使います。`pom.xml` はサンプルごとに別なので、必ず `cd` してから実行してください。`there is no POM in this directory` というエラーが出たら、今いるフォルダを確認します。

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `mvn` | Maven（Java のビルドツール）のコマンド。`pom.xml` に書かれたライブラリを自動でダウンロードしてくれる |
| `compile` | `src` のコードをコンパイルする |
| `exec:java` | コンパイルしたプログラムを起動する（どのクラスを起動するかは、`pom.xml` の `mainClass` に書いてある） |

</details>

`compile exec:java` のように並べると、左から順に実行されます。初回は、ライブラリのダウンロードに少し時間がかかります。

操作は step1 と同じです。違いは、**アプリを終了してもデータが残る**ことです。次の順で確かめます。

1. `1`（学生を登録する）を入力し、名前、学科 ID（例：`1`）、入学年度（例：`2025`）を入力する。表示される**学生 ID** を控える
2. `2`（成績を登録する）を入力し、控えた学生 ID、科目 ID（例：`1`）、年度（例：`2025`）、点数（例：`80`）を入力する
3. `0` で終了し、もう一度 `mvn compile exec:java` で起動する
4. `3`（成績一覧を表示する）で控えた学生 ID を入力し、成績が残っていることを確認する

接続先は、既定で `jdbc:postgresql://localhost:5432/grades_db`、ユーザーは `postgres` です。変える場合だけ、環境変数 `DB_URL` と `DB_USER` を設定します。

## 2. 保存先を差し替えても、他の層は変わらない

<img src="../docs/images/database/cls-12-01-jdbc-repository.svg" alt="インタフェース「学生リポジトリ」を、step1 のメモリ版と、step2 の Jdbc 版が実装する関係の図" width="640">

`step2-jdbc` の `domain`・`usecase`・`presentation` は、メモリ版（4層アーキテクチャ編の `step1-memory`）と、**同じ内容**です。保存先を差し替えたのは、`dataaccess` と `Main` だけです（なぜ他の層が変わらないのかは、[4層編 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/03_依存の向きとインタフェース.md)で説明しています）。このリポジトリの `architecture/` と比べて、確かめられます（リポジトリのルートで実行します。`database/step2-jdbc` にいる場合は、先に `cd ../..`）。

```bash
diff -r architecture/step1-memory/src/grades/domain       database/step2-jdbc/src/grades/domain
diff -r architecture/step1-memory/src/grades/usecase      database/step2-jdbc/src/grades/usecase
diff -r architecture/step1-memory/src/grades/presentation database/step2-jdbc/src/grades/presentation
```

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `diff` | 2 つのファイル（フォルダ）を比べて、違う行を表示するコマンド |
| `-r` | フォルダの中身を、下のフォルダまですべて比べる（recursive） |
| 1 つ目・2 つ目のパス | 比べる 2 つのフォルダ |

</details>

何も表示されなければ、同じ内容です。

---

[← 演習 04](04_パスワードの渡し方_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 06 →](06_step3-spring_CUI編.md)
