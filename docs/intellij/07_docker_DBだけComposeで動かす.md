# IntelliJ IDEA で進める 07：docker：DB だけ Compose で動かす

[← 前へ：frontend：Vaadin 版を動かす](06_frontend.md) ｜ [🏠 目次](00_はじめに.md)

[docker/README.md の演習 5](../../docker/README.md) の GUI 版です。**DB は Docker Compose、アプリは IntelliJ IDEA** で動かします。パソコンに PostgreSQL を入れる必要はありません。

## 1. DB を起動する

1. Docker Desktop を起動して、**Engine running** になるまで待つ
2. リポジトリ全体を開いたウィンドウで、ターミナル（`Alt+F12`、Mac は `⌥+F12`）を開き、`docker/` に移動する

   ```bash
   cd docker
   ```

3. `.env` を作っていなければ、`.env.example` をコピーして `.env` を作り（ファイル一覧でコピー＆貼り付けでもよい）、`POSTGRES_PASSWORD` と `PGADMIN_PASSWORD` に値を入れる
4. DB を起動する

   ```bash
   docker compose up -d db
   docker compose ps
   ```

`db` の STATUS が `healthy` になれば成功です。テーブルとサンプルデータは、**初回の起動で自動的に入る**ので、[02 章](02_データベースを用意する.md) の SQL を流す必要はありません。

## 2. Database ツールウィンドウで接続する

[02 章 1 節](02_データベースを用意する.md#1-postgresql-に接続する) と同じ手順で、次の値を入れます。

| 項目 | 値 |
|---|---|
| ホスト | `localhost` |
| ポート | `5432`（`.env` の `DB_PORT` を変えたときは、その番号） |
| ユーザー | `postgres` |
| パスワード | `.env` の `POSTGRES_PASSWORD` |
| データベース | `grades_db` |

<!-- 📷 SS: ../images/intellij/ij-07-01-docker-datasource.png -->
> 📷 **スクショ指定：`ij-07-01-docker-datasource.png`**
> - 画面：Docker の DB に接続する設定画面
> - 強調：① ポート　② データベース grades_db
> - 撮影前の準備：パスワードは伏せ字のまま撮る

サブスクリプションがない人は、Compose の pgAdmin（`docker compose up -d` で起動。<http://localhost:5050>）を使います。

## 3. アプリを IDE で動かす

1. `architecture/step3-spring` を開く（[05 章 2 節](05_architecture.md#2-step3-springspring-boot)）
2. 実行構成の環境変数に、`.env` の `POSTGRES_PASSWORD` と同じ値を設定する

   ```text
   DB_PASSWORD=.env に書いた値
   ```

   `DB_PORT` を `5433` などに変えた場合は、続けて `;SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5433/grades_db` を足す

3. `成績管理アプリ` を実行する
4. ブラウザで <http://localhost:8080/students/1/transcript> を開き、成績が返ることを確認する

## 4. 片付ける

アプリを停止し、`docker/` のターミナルで次を実行します。データは残ります。

```bash
docker compose down
```

## 困ったとき

| 症状 | 確認すること |
|---|---|
| `port is already allocated` | パソコンに入れた PostgreSQL が 5432 を使っている。`.env` に `DB_PORT=5433` と書く |
| `password authentication failed` | `.env` のパスワードを DB の作成後に変えていないか。接続先が、パソコンの PostgreSQL になっていないか |
| `Connection refused` | `docker compose ps` で `db` が `healthy` か |
| テーブルがない | 初期データは初回の起動だけ。[docker/README.md](../../docker/README.md#止めるやり直す) の `down -v` でやり直す（データは消える） |

---

[← 前へ：frontend：Vaadin 版を動かす](06_frontend.md) ｜ [🏠 目次](00_はじめに.md)
