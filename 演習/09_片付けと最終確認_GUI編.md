# 演習 09：片付けと最終確認【GUI編】

[← 演習 08](08_docker_GUI編.md) ｜ [📋 演習の目次](README.md)

> [!TIP]
> **CUI編に切り替える**：[演習 09 のCUI編](09_片付けと最終確認_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| 全体 | — | 進めた演習すべて |

演習で起動したものが残っていないかを、最後に確かめます。ウィンドウを閉じても、Docker のコンテナは動き続けます。

## 1. IDE で動かしたアプリを止める

1. 開いている IntelliJ IDEA の**ウィンドウごと**に、下の **実行**（または **サービス**）ツールウィンドウを開く
2. 動いている実行があれば、■（停止）を押す
3. ウィンドウを閉じるときに「プロセスが実行中」と聞かれたら、**終了**（Terminate）を選ぶ。**切断**（Disconnect）は、アプリが動き続けます

## 2. ポートが空いていることを確かめる

IDE の下の **ターミナル** で実行します。アプリは `8080`、pgAdmin（Docker）は `5050` を使います。

**macOS / Linux**

```bash
lsof -nP -iTCP:8080 -sTCP:LISTEN
lsof -nP -iTCP:5050 -sTCP:LISTEN
```

**Windows PowerShell**

```powershell
Get-NetTCPConnection -LocalPort 8080,5050 -State Listen
```

何も表示されなければ（PowerShell では「見つからない」というエラーなら）、使われていません。

`localhost:5432` を使う PostgreSQL は、パソコンに入れたものが常に動いている場合があります。それは**正常**なので、そのままでかまいません。

## 3. Docker のコンテナを止める

Docker を使っていない人は、この節を飛ばします。Docker Desktop が起動している状態で、次を実行します。

```bash
docker ps
```

見出しの行だけが表示されれば、動いているコンテナはありません。`docker-` や `grades` で始まる名前が残っている場合は、**`docker/` フォルダ**で、起動したときの方法に合わせて止めます。

| 起動した方法 | 止めるコマンド |
|---|---|
| DB と pgAdmin だけ | `docker compose down` |
| Web API も（`compose.app.yaml`） | `docker compose -f compose.yaml -f compose.app.yaml down` |
| Vaadin 版も（`compose.vaadin.yaml`） | `docker compose -f compose.yaml -f compose.vaadin.yaml down` |
| Docker 演習 6（secrets） | `docker compose -p grades-secrets -f compose.secrets.yaml down` |
| Docker 演習 7（Swarm） | `docker stack rm grades` → `docker secret rm db_password` → `docker swarm leave --force` |

> [!CAUTION]
> `docker swarm leave --force` は、**この演習のためだけに Swarm を始めた場合**に実行します。ほかの用途で Swarm を使っているパソコンでは、実行しないでください。

`grades` と関係のないコンテナは、ほかの作業のものです。止めないでください。止めたら、もう一度 `docker ps` で確認します。

`down` では、データベースのデータは残ります。データも消す場合だけ、`down` に `-v` を付けます（元に戻せません）。

## 4. 変更したファイルを確かめる

リポジトリ全体を開いたウィンドウの**コミット**ツールウィンドウでも、変更したファイルを確認できます。コマンドで確かめる場合は、次のとおりです。

**リポジトリのルート**で実行します。

```bash
git status
```

`nothing to commit, working tree clean` なら、元のままです。ファイルが表示された場合は、内容を確かめます。

| 表示されやすいもの | 対処 |
|---|---|
| `履修.java`（Docker 演習 4 で合格点を変えた） | `git restore architecture/step3-spring/src/main/java/grades/domain/履修.java` |
| `test.http`（演習 06 で作った） | 不要なら削除する |
| 自分で書き換えたファイル | 残すかどうかを自分で決める |

> [!WARNING]
> `git restore` は、そのファイルの変更を**取り消します**。残したい変更がないことを確かめてから実行してください。

`docker/.env` と `docker/secrets/` はパスワードを含み、`git status` には表示されません。もう使わない場合は削除します。

## 5. 接続とパスワードの設定を片付ける

1. **Database** ツールウィンドウで、接続中のデータソースを右クリック → **切断**
2. 共用のパソコンの場合は、**実行構成の編集** で環境変数の `DB_PASSWORD` を消し、データソースも削除する。サンプルのウィンドウごとに確認する

## 最終チェック

- [ ] どのウィンドウでも、アプリが動いていない
- [ ] `8080` と `5050` が使われていない
- [ ] `docker ps` に、演習のコンテナがない
- [ ] 意図しない変更がない
- [ ] パスワードを含むファイルや設定を、必要に応じて消した


---

[← 演習 08](08_docker_GUI編.md) ｜ [📋 演習の目次](README.md)
