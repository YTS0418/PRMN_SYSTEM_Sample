# 演習 08：Docker で動かす【GUI編】

[← 演習 07](07_frontend_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 09 →](09_片付けと最終確認_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 08 のCUI編](08_docker_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `docker/` | Docker / Compose 編 | 01、06 |

[CUI編](08_docker_CUI編.md)の「Docker 演習 5」にあたります。**DB は Docker Compose、アプリは IntelliJ IDEA** で動かします。パソコンに PostgreSQL を入れる必要はありません。

> [!NOTE]
> Docker の操作は、GUI編でもコマンドで行います。GUI編で扱うのは、アプリを IDE で動かす部分だけです。

## 1. DB を起動する

1. Docker Desktop を起動して、**Engine running** になるまで待つ
2. リポジトリ全体を開いたウィンドウで、ターミナル（`Alt+F12`、Mac は `⌥+F12`）を開き、`docker/` に移動する

   ```bash
   cd docker
   ```

3. `.env` を作っていなければ、次の手順で作る
   1. 左のファイル一覧で `docker/.env.example` をコピーし、`docker/` に貼り付けて、名前を `.env` にする
   2. `.env` を開き、`POSTGRES_PASSWORD=` と `PGADMIN_PASSWORD=` の後ろに、自分で決めたパスワードを書いて保存する
4. DB を起動する

   ```bash
   docker compose up -d db
   docker compose ps
   ```

`db` の STATUS が `healthy` になれば成功です。テーブルとサンプルデータは、**初回の起動で自動的に入る**ので、[演習 03](03_データベースを用意する_GUI編.md) の SQL を流す必要はありません。

## 2. Database ツールウィンドウで接続する

1. 右側の **Database** を開き、**＋ → データソース → PostgreSQL** を選ぶ
2. 下の表の値を入れる
3. **ドライバーファイルのダウンロード** が出たら押し、**接続テスト** が成功したら **OK**
4. `grades_db → public → テーブル` を開き、テーブルがあることを確認する

| 項目 | 値 |
|---|---|
| ホスト | `localhost` |
| ポート | `5432`（`.env` の `DB_PORT` を変えたときは、その番号） |
| ユーザー | `postgres` |
| パスワード | `.env` の `POSTGRES_PASSWORD` |
| データベース | `grades_db` |

<!-- 📷 SS: ../docs/images/intellij/ij-08-01-docker-datasource.png -->
> 📷 **スクショ指定：`ij-08-01-docker-datasource.png`**
> - 画面：Docker の DB に接続する設定画面
> - 強調：① ポート　② データベース grades_db
> - 撮影前の準備：パスワードは伏せ字のまま撮る

サブスクリプションがない人は、Compose の pgAdmin（`docker compose up -d` で起動。<http://localhost:5050>）を使います。

## 3. アプリを IDE で動かす

1. `architecture/step3-spring` を開く（[演習 06](06_step3-spring_GUI編.md#1-開いて実行する)）
2. `src/main/java/grades/成績管理アプリ.java` の ▶ を一度押す（実行構成が作られる。パスワードがないため終了してよい）
3. 右上の実行構成の名前 → **構成の編集** を開き、**環境変数** の欄に次を入力して **OK**（欄がなければ **オプションの変更 → 環境変数**）。値は `.env` の `POSTGRES_PASSWORD` と同じにする

   ```text
   DB_PASSWORD=.env に書いた値
   ```

   `DB_PORT` を `5433` などに変えた場合は、続けて `;SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5433/grades_db` を足す

4. もう一度 ▶ で実行し、`Started 成績管理アプリ` と出ることを確認する
5. ブラウザで <http://localhost:8080/students/1/transcript> を開き、成績が返ることを確認する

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
| テーブルがない | 初期データは初回の起動だけ。[CUI編の「止める・やり直す」](08_docker_CUI編.md#止めるやり直す) の `down -v` でやり直す（データは消える） |

---

[← 演習 07](07_frontend_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 09 →](09_片付けと最終確認_GUI編.md)
