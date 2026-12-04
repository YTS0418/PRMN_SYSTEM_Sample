# 演習 06：Spring Boot 版（Web API とテスト）【CUI編】

[← 演習 05](05_step2-jdbc_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 06 のGUI編](06_step3-spring_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `architecture/step3-spring` | 4層アーキテクチャ編 05・07 章、開発環境・品質編 | 03（`architecture/db`）、04 |

API の一覧と、状態コードの意味は、[architecture の README](../architecture/README.md#api) にあります。

## 1. 動かす

リポジトリのルートで実行します。先に、[演習 04](04_パスワードの渡し方_CUI編.md) の `DB_PASSWORD` を設定してください。

Spring Boot の考え方と、step1 から書き直す手順は、[4層編 05 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/4層アーキテクチャ/05_フレームワークとSpring.md)と[07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/4層アーキテクチャ/07_Spring_Bootで書き直す.md)にあります。

```bash
cd architecture/step3-spring
./mvnw spring-boot:run          # Windows のコマンドプロンプトでは  mvnw.cmd spring-boot:run
```

`./mvnw` は、**今いるフォルダの `pom.xml`**（ここでは `architecture/step3-spring/pom.xml`）を使います。`pom.xml` はサンプルごとに別なので、必ず `cd` してから実行してください。`there is no POM in this directory` というエラーが出たら、今いるフォルダを確認します。

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `./mvnw` | このフォルダに同梱している Maven（Maven Wrapper）。Maven を入れていなくても使える。`./` は「今いるフォルダの」という意味 |
| `spring-boot:run` | Spring Boot のアプリケーションをコンパイルして起動する |
| `#` より右 | コメント（実行されない） |

</details>

ログに `Started 成績管理アプリ` と出れば起動成功です。ポート 8080 で待ち受けます（止めるときは `Ctrl+C`）。接続先は `src/main/resources/application.properties` にあります。

## 2. API を試す（GET）

`GET` はブラウザでも確認できます。

```bash
curl http://localhost:8080/students/1/transcript
```

`curl` は、URL にリクエストを送って、返ってきた内容を表示するコマンドです。オプションを付けなければ `GET` で送ります。

## 3. API を試す（POST / PUT）

JSON のクォートの書き方が、環境によって違います。**自分の環境の書き方**を使ってください。

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `-X POST` | HTTP メソッドを指定する（`POST`、`PUT` など）。省略すると `GET` |
| `-H "Content-Type: application/json"` | ヘッダー（Header）を付ける。ここでは「本文は JSON です」と伝えている |
| `-d '...'` | 送る本文（data）。ここに JSON を書く |
| 最後の URL | 送り先 |
| 行末の `\` | コマンドが次の行に続く、という印（macOS / Linux / Git Bash） |

</details>

**macOS / Linux / Git Bash**

```bash
curl -X POST -H "Content-Type: application/json" \
     -d '{"name":"Mika","departmentId":3,"enrolledYear":2025}' \
     http://localhost:8080/students

curl -X PUT -H "Content-Type: application/json" \
     -d '{"courseId":1,"academicYear":2025,"score":80}' \
     http://localhost:8080/students/1/enrollments
```

**Windows コマンドプロンプト**（`"` を `\"` にする。1 行で書く）

```bat
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"Mika\",\"departmentId\":3,\"enrolledYear\":2025}" http://localhost:8080/students

curl -X PUT -H "Content-Type: application/json" -d "{\"courseId\":1,\"academicYear\":2025,\"score\":80}" http://localhost:8080/students/1/enrollments
```

**Windows PowerShell**（`curl` は別のコマンドの別名なので、`Invoke-RestMethod` を使う）

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/students `
  -ContentType 'application/json' -Body '{"name":"Mika","departmentId":3,"enrolledYear":2025}'

Invoke-RestMethod -Method Put -Uri http://localhost:8080/students/1/enrollments `
  -ContentType 'application/json' -Body '{"courseId":1,"academicYear":2025,"score":80}'
```

> 成績の登録で `score` を省く（書かない）と、「履修中」になります。同じ（学生, 科目, 年度）をもう一度登録すると、点数が**上書き**されます。

## 4. 確かめてみよう

[architecture の README の「確かめてみよう」](../architecture/README.md#確かめてみよう)の項目を、URL や値を変えて試します。

## 5. テストを実行する

step3-spring には、層ごとのテストがあります。書き方と考え方は、[開発環境・品質編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/00_はじめに.md)にあります。

```bash
cd architecture/step3-spring
./mvnw test                     # Windows のコマンドプロンプトでは  mvnw.cmd test
```

> [!IMPORTANT]
> 結合テストは、Docker の中で PostgreSQL を起動します。**Docker Desktop を起動してから**実行してください。手元の PostgreSQL、`grades_db`、環境変数 `DB_PASSWORD` は使いません。
>
> `docker info` がエラーにならないことを、先に確かめます。`Docker が起動していないため…` や `Could not find a valid Docker environment` と出たら、Docker Desktop が起動していません。

| テストの場所（`src/test/java/grades/`） | 内容 | Docker | 対応する章 |
|---|---|---|---|
| `domain/` | 合格の判定、点数の範囲、平均点、学生のルール | 不要 | [04 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/04_単体テストを書く.md)、[06 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/06_テストケースを選ぶ.md) |
| `usecase/` | 保存先を、メモリ版や Mockito に差し替えたユースケースのテスト | 不要 | [04 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/04_単体テストを書く.md) |
| `dataaccess/jdbc/` | 本物の PostgreSQL を使う結合テスト | **必要** | [07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/07_テストの種類と結合テスト.md) |

Docker を使わないテストだけを実行するには、次のようにします。

```bash
./mvnw test -Dtest='*テスト,!*結合テスト'
```

このリポジトリでは、push と Pull Request のたびに、GitHub Actions がテストを実行します（[`.github/workflows/test.yml`](../.github/workflows/test.yml)、[09 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/09_CIで自動チェックする.md)）。

---

[← 演習 05](05_step2-jdbc_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_CUI編.md)
