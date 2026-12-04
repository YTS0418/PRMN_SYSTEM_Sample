# IntelliJ IDEA で進める 06：frontend：Vaadin 版を動かす

[← 前へ：architecture：step1・step3 を動かす](05_architecture.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：docker：DB だけ Compose で動かす →](07_docker_DBだけComposeで動かす.md)

Vaadin で作った画面（[frontend/README.md](../../frontend/README.md)）を動かします。

## 1. データベースを用意する

[02 章](02_データベースを用意する.md) の手順で、**`frontend/db/`** の `01_schema.sql` → `02_seed.sql` を流します。ほかのサンプル用の SQL を流したあとの場合も、流し直してください（ログイン用の `users` テーブルが必要です）。

Database ツールウィンドウで、`users` テーブルがあることを確認します。パスワードは、**ハッシュ化した値**で保存されています。

<!-- 📷 SS: ../images/intellij/ij-06-01-users-table.png -->
> 📷 **スクショ指定：`ij-06-01-users-table.png`**
> - 画面：users テーブルのデータ
> - 強調：① パスワードの列（ハッシュ値）
> - 撮影前の準備：frontend/db の SQL を実行したあと

## 2. 開いて実行する

> [!NOTE]
> **CUI でいうと**：`cd grades-vaadin` → `./mvnw spring-boot:run`

1. **ファイル → 開く** で `frontend/grades-vaadin` を選び、新しいウィンドウで開く
2. `src/main/java` が青、`src/test/java` が緑になっていることを確認する（ソースルート）
3. `src/main/java/grades/成績管理アプリ.java` の ▶ を押す
4. 実行構成に `DB_PASSWORD` を設定して（[03 章](03_パスワードの渡し方.md)）、もう一度実行する
5. `Started 成績管理アプリ` と出たら、ブラウザで <http://localhost:8080> を開く

初回は、画面用の部品のダウンロードに時間がかかります（インターネット接続が必要です）。

<!-- 📷 SS: ../images/intellij/ij-06-02-vaadin-run.png -->
> 📷 **スクショ指定：`ij-06-02-vaadin-run.png`**
> - 画面：grades-vaadin を実行して Started が出た状態
> - 強調：① 実行構成の名前　② ログの行

![ログイン画面](../images/frontend/login.png)

ログインできるユーザーは [README](../../frontend/README.md#ログインできるユーザー開発講義用の仮のもの)、権限の確かめ方は[「確かめてみよう」](../../frontend/README.md#確かめてみよう権限)を見てください。

## 3. テストを実行する

`src/test/java` を右クリック → **「すべてのテスト」を実行**します。データベースもブラウザも使いません。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ログインできない | `frontend/db/` の SQL を流したか |
| `DB_PASSWORD … が設定されていません` | [03 章](03_パスワードの渡し方.md) |
| `Port 8080 was already in use` | step3-spring などを停止する |
| 画面がなかなか出ない | 初回は部品の準備中。実行ウィンドウのログを見る |

---

[← 前へ：architecture：step1・step3 を動かす](05_architecture.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：docker：DB だけ Compose で動かす →](07_docker_DBだけComposeで動かす.md)
