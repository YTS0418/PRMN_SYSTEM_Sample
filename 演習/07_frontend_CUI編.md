# 演習 07：画面（Vaadin）【CUI編】

[← 演習 06](06_step3-spring_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 08 →](08_docker_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 07 のGUI編](07_frontend_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `frontend/grades-vaadin` | フロントエンド編 | 03（`frontend/db`）、04 |

画面の一覧と権限は、[frontend の README](../frontend/README.md) にあります。

## 必要なもの

プロジェクトの作り方と、起動までの手順は、[フロントエンド編 02 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/07_フロントエンド/02_環境構築とプロジェクト作成.md)にあります。

| 必要なもの | 備考 |
|---|---|
| JDK 25 | `java -version` で確認する |
| PostgreSQL | [データベース編 07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/07_PostgreSQL環境構築.md) |
| Maven | 不要（同梱の `mvnw` を使う） |
| インターネット接続 | 初回の起動で、Vaadin が、画面用の部品をダウンロードする（時間がかかる） |

## 0. データベースを用意する

**リポジトリのルート**（`PRMN_SYSTEM_Sample`）で、次を順に実行します。PostgreSQL は起動しておきます。`grades_db` をまだ作っていない場合は、先に `psql -U postgres -c "CREATE DATABASE grades_db"` を実行します。

```bash
cd frontend
psql -U postgres -d grades_db -f db/01_schema.sql
psql -U postgres -d grades_db -f db/02_seed.sql
psql -U postgres -d grades_db -c "\dt"
cd ..
```

最後の `\dt` で、`users` を含む 6 つの表が表示されれば準備完了です。`psql` のたびに、`postgres` のパスワードを聞かれます。エラーが出たときは、[演習 03](03_データベースを用意する_CUI編.md) を見てください。

> [!WARNING]
> `01_schema.sql` は、テーブルを**消してから作り直します**。前の演習で登録したデータは消えます。

## 1. 動かす

リポジトリのルートで実行します。先に、[演習 04](04_パスワードの渡し方_CUI編.md) の `DB_PASSWORD` を設定してください。

```bash
cd frontend/grades-vaadin
./mvnw spring-boot:run          # Windows のコマンドプロンプトでは  mvnw.cmd spring-boot:run
```

`./mvnw` は、**今いるフォルダの `pom.xml`**（ここでは `frontend/grades-vaadin/pom.xml`）を使います。`pom.xml` はサンプルごとに別なので、必ず `cd` してから実行してください。`there is no POM in this directory` というエラーが出たら、今いるフォルダを確認します。

ログに `Started 成績管理アプリ` と出たら、ブラウザで <http://localhost:8080> を開きます（止めるときは `Ctrl+C`）。初回は、画面用の部品の準備に時間がかかります。

## 2. ログインして確かめる

1. `teacher01`（パスワード `grades-sample`）でログインする
2. 学生一覧が表示されたら、行を選んで、その学生の成績一覧を見る
3. 右上の **ログアウト** を押し、`student01`（パスワードは同じ）でログインする
4. アドレス欄を <http://localhost:8080/students/2/transcript> に変える。「この成績は表示できません」と出れば、権限の確認が働いています

このユーザーは、開発・講義用の仮のものです。ほかのユーザーと確かめ方は、[README の一覧](../frontend/README.md#ログインできるユーザー開発講義用の仮のもの)と[「確かめてみよう（権限）」](../frontend/README.md#確かめてみよう権限)にあります。

## 3. テスト

起動したアプリは、`Ctrl+C` で止めておきます。3・4 節のコマンドは、リポジトリのルートからの場合です。すでに `frontend/grades-vaadin` にいるときは、`cd` の行は不要です。

```bash
cd frontend/grades-vaadin
./mvnw test
```

`権限のテスト` が動きます。データベースも、ブラウザも使わずに、**ユースケースの権限**（学生が他の学生の成績を見られないこと、など）を確かめます（[フロントエンド編 A1](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/07_フロントエンド/A1_画面のテスト.md)）。

> [!NOTE]
> テストのクラス名は、日本語の「〜テスト」です。Maven の既定では見つからないので、`pom.xml` で、`**/*テスト.java` を対象に指定しています。

## 4. 本番用にビルドする（確認用）

```bash
cd frontend/grades-vaadin
./mvnw -Pproduction clean package -DskipTests
java -jar target/grades-vaadin-0.0.1-SNAPSHOT.jar
```

`-Pproduction` を付けると、開発用の部品（`vaadin-dev`）が jar に入らず、起動のログに `Vaadin is running in production mode` と出ます（[フロントエンド編 A2](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/07_フロントエンド/A2_本番ビルドとデプロイ.md)。Docker で動かすときは、[Docker 編 05 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/05_Dockerfileとイメージ作成.md)）。

---

[← 演習 06](06_step3-spring_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 08 →](08_docker_CUI編.md)
