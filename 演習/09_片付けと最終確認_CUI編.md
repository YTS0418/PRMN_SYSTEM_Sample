# 演習 09：片付けと最終確認【CUI編】

[← 演習 08](08_docker_CUI編.md) ｜ [📋 演習の目次](README.md)

> [!TIP]
> **GUI編に切り替える**：[演習 09 のGUI編](09_片付けと最終確認_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| 全体 | — | 進めた演習すべて |

演習で起動したものが残っていないかを、最後に確かめます。残っていると、次に動かすときにポートが使えなかったり、パソコンが重くなったりします。

## 1. アプリを止める

アプリを起動したターミナルで `Ctrl+C` を押します（コンソールのメニューは `0` で終了）。ターミナルを閉じてしまった場合に備えて、次の節でも確認します。

## 2. ポートが空いていることを確かめる

アプリは `8080`、pgAdmin（Docker）は `5050` を使います。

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

残っている場合は、1 節のターミナルを探して止めるか、3 節で Docker を止めます。`localhost:5432` を使う PostgreSQL は、パソコンに入れたものが常に動いている場合があります。それは**正常**なので、そのままでかまいません。

Java のアプリが残っていないかは、`jps -l` でも確認できます。`grades` で始まる名前がなければ大丈夫です。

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

## 5. パスワードを消す

`DB_PASSWORD` を設定したターミナルは、閉じれば値が消えます。閉じずに使い続ける場合は、`unset DB_PASSWORD`（コマンドプロンプトは `set DB_PASSWORD=`、PowerShell は `Remove-Item Env:DB_PASSWORD`）を実行します。

## 最終チェック

- [ ] アプリを止めた
- [ ] `8080` と `5050` が使われていない
- [ ] `docker ps` に、演習のコンテナがない
- [ ] `git status` に、意図しない変更がない
- [ ] パスワードを含むファイルや設定を、必要に応じて消した


---

[← 演習 08](08_docker_CUI編.md) ｜ [📋 演習の目次](README.md)
