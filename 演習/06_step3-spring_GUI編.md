# 演習 06：Spring Boot 版（Web API とテスト）【GUI編】

[← 演習 05](05_step2-jdbc_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 06 のCUI編](06_step3-spring_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `architecture/step3-spring` | 4層アーキテクチャ編 05・07 章、開発環境・品質編 | 03（`architecture/db`）、04 |

API の一覧と、状態コードの意味は、[architecture の README](../architecture/README.md#api) にあります。

## 0. データベースを用意する

使う SQL は **`architecture/db/`** です。**リポジトリ全体を開いたウィンドウ**で行います（サンプルのフォルダだけを開いたウィンドウには、`db/` が表示されません）。

1. PostgreSQL が起動していることを確認する
2. 右側の **Database** を開き、[演習 03](03_データベースを用意する_GUI編.md) で作ったデータソースがあることを確認する。まだない場合は、演習 03 の [1 節](03_データベースを用意する_GUI編.md#1-postgresql-に接続する)（接続）と [2 節](03_データベースを用意する_GUI編.md#2-grades_db-を作る)（`grades_db` を作る）を先に行う
3. 左のファイル一覧で `architecture/db/01_schema.sql` を右クリック → **実行**
4. 実行先を聞かれたら、**`grades_db` の `public`** を選んで実行する
5. 同じフォルダの `02_seed.sql` も、同じように実行する（**必ず `01` → `02` の順**）
6. Database ツールウィンドウで**更新**を押し、`grades_db → public → テーブル` に `students`、`courses`、`enrollments` など 5 つのテーブル があることを確認する

> [!WARNING]
> `01_schema.sql` は、テーブルを**消してから作り直します**。前の演習で登録したデータは消えます。

サブスクリプションがない人は、[pgAdmin で行う場合](03_データベースを用意する_GUI編.md#pgadmin-で行う場合)の手順で、`architecture/db/` の 2 つのファイルを順に実行します。

## 1. 開いて実行する

> [!NOTE]
> **CUI でいうと**：`cd architecture/step3-spring` → `./mvnw spring-boot:run`

1. **ファイル → 開く** で `architecture/step3-spring` を選び、新しいウィンドウで開く
2. ライブラリの読み込みが終わったら、`pom.xml` が読み込まれたことを確認し（表示されないときは、下の [`pom.xml` を指定する](#pomxml-を指定する)）、`src/main/java` が**青**、`src/test/java` が**緑**になっていることを確認する
3. `src/main/java/grades/成績管理アプリ.java` を開き、▶ を押す
4. 実行構成に `DB_PASSWORD` を設定して（[演習 04](04_パスワードの渡し方_GUI編.md)）、もう一度実行する
5. ログに `Started 成績管理アプリ` と出れば成功。止めるときは、■（停止）を押す

### `pom.xml` を指定する

このサンプルが使う `pom.xml` は **`architecture/step3-spring/pom.xml`** です。フォルダを開くと、通常は自動で読み込まれます。右側に **Maven** ツールウィンドウがあり、このプロジェクトが表示されていれば完了です。

表示されないときは、次の手順で指定します。

1. 左のファイル一覧で、`pom.xml` を右クリックする
2. **Maven プロジェクトとして追加** を選ぶ
3. 右下の読み込みが終わるまで待つ

`pom.xml` はサンプルごとに別です。**別のサンプルを開いたら、そのサンプルの `pom.xml` で確認します。** `pom.xml` を書き換えたときは、**Maven** ツールウィンドウの**再読み込み**を押します。

<!-- 📷 SS: ../docs/images/intellij/ij-06-01-step3-source-roots.png -->
> 📷 **スクショ指定：`ij-06-01-step3-source-roots.png`**
> - 画面：step3-spring のプロジェクトツリー
> - 強調：① 青い src/main/java　② 緑の src/test/java

<!-- 📷 SS: ../docs/images/intellij/ij-06-02-step3-started.png -->
> 📷 **スクショ指定：`ij-06-02-step3-started.png`**
> - 画面：実行ウィンドウに Started 成績管理アプリ が出た状態
> - 強調：① ログの行　② 停止ボタン

## 2. API を試す

アプリに HTTP リクエストを送り、返ってくる結果を確かめます。**1 節で起動したアプリは、止めずに**進めます。

| 順番 | 送るもの | 内容 | 成功のステータス |
|:-:|---|---|:-:|
| 2-2 | `GET /students/1/transcript` | 学生 1（Taro）の成績一覧を見る | `200` |
| 2-3 | `POST /students` | 学生を 1 人登録する | `200` |
| 2-4 | `PUT /students/1/enrollments` | Taro の成績を 1 件登録する | `204` |
| 2-5 | `GET /students/1/transcript` | 登録した成績が増えたことを見る | `200` |

### 2-1. リクエストを書くファイルを作る

IntelliJ IDEA の **HTTP クライアント**を使います。

1. 左のファイル一覧で、一番上の `step3-spring` を右クリックする
2. **新規 → HTTP リクエスト** を選び、名前を `test` にする（`test.http` ができる）
3. 最初から何か書かれていたら、すべて消す

このファイルは学習用なので、コミットしなくてかまいません。

> [!NOTE]
> **HTTP リクエスト** がメニューにない場合（HTTP クライアントは Ultimate の機能です）は、IDE の下の **ターミナル**で、[CUI編の 2 節](06_step3-spring_CUI編.md#2-api-を試すget)と [3 節](06_step3-spring_CUI編.md#3-api-を試すpost--put)の `curl` を実行してください。

### 2-2. 成績一覧を見る（GET）

1. `test.http` に、次の内容を貼り付ける

   ```http
   ### 成績一覧を取得する
   GET http://localhost:8080/students/1/transcript
   ```

2. `GET` の行の左にある **▶** を押す
3. 下に開く結果で、次の 2 つを確認する
   - 1 行目の近くに `200` と表示されている
   - JSON に `"studentName": "Taro"` があり、`lines`（成績の明細）と `average`（平均点）が続いている

[演習 03](03_データベースを用意する_GUI編.md) の SQL を流した直後なら、明細は 3 件、平均点は `69.0` です。

### 2-3. 学生を登録する（POST）

1. `test.http` の**末尾に追加**する（`###` は、リクエストの区切りです）

   ```http
   ### 学生を登録する
   POST http://localhost:8080/students
   Content-Type: application/json

   {"name": "Mika", "departmentId": 3, "enrolledYear": 2025}
   ```

   `Content-Type` の行と本文の間の**空行は、消さないでください**。

2. `POST` の行の ▶ を押す
3. `200` と、登録した学生の JSON（新しい `id` と `"name": "Mika"`）が返ることを確認する

### 2-4. 成績を登録する（PUT）

1. 末尾に追加する

   ```http
   ### 成績を登録する
   PUT http://localhost:8080/students/1/enrollments
   Content-Type: application/json

   {"courseId": 1, "academicYear": 2025, "score": 80}
   ```

2. `PUT` の行の ▶ を押す
3. `204` を確認する。**本文が空なのは正常**です

URL の `1` は学生の ID、本文は「科目 1 の 2025 年度の点数は 80」という意味です。

### 2-5. 登録できたことを確かめる

2-2 の `GET` の ▶ を、もう一度押します。2025 年度の明細が 1 件増え、平均点が変わっていれば成功です（SQL を流した直後から進めた場合は、`71.75`）。Database ツールウィンドウで `enrollments` テーブルを開いても確認できます。

<!-- 📷 SS: ../docs/images/intellij/ij-06-03-http-client.png -->
> 📷 **スクショ指定：`ij-06-03-http-client.png`**
> - 画面：HTTP リクエストのファイルと、実行結果
> - 強調：① リクエストの ▶　② ステータス（200、204）
> - 撮影前の準備：step3-spring を起動しておく

### 2-6. エラーと上書きを確かめる

`test.http` の値を書き換えて、▶ を押します（[README の「確かめてみよう」](../architecture/README.md#確かめてみよう)）。

| 書き換える場所 | 結果 |
|---|---|
| `GET` の URL の `students/1` を `students/999` にする | `404`（学生がいない） |
| `PUT` の `"score": 80` を `150` にする | `400`（点数は 0〜100） |
| `PUT` の `"score"` を `90` にして送り、`GET` する | 明細は増えず、点数が `90` に上書きされる |

## 3. テストを実行する

> [!NOTE]
> **CUI でいうと**：`./mvnw test`

> [!IMPORTANT]
> 結合テスト（`dataaccess/jdbc`）は、**Docker Desktop の起動**が必要です。**実行する前に**確認してください。Docker がない場合は、`domain` と `usecase` のフォルダを右クリックして実行します。

### 実行前に Docker を確かめる

1. Docker Desktop を起動し、起動が終わるまで待つ
2. IDE の下の **ターミナル** で、次を実行する

   ```bash
   docker info
   ```

3. `Server:` の下に情報が表示されれば準備完了。`Cannot connect to the Docker daemon` と出たら、まだ起動していません

### テストを実行する

1. `src/test/java` を右クリック → **「すべてのテスト」を実行**
2. 左下の結果に、緑のチェックが並べば成功

<!-- 📷 SS: ../docs/images/intellij/ij-06-04-run-tests.png -->
> 📷 **スクショ指定：`ij-06-04-run-tests.png`**
> - 画面：テストの実行結果
> - 強調：① テストの一覧と緑のチェック

> [!IMPORTANT]
> ▶ での実行は IDE 自身の仕組みを使います。CI と同じ方法で確かめるときは、Maven ツールウィンドウの **Lifecycle → test** を使います（[開発環境・品質編 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/03_Mavenでビルドする.md)）。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ▶ が出ない | `architecture/step3-spring` を開いたか |
| `DB_PASSWORD … が設定されていません` | [演習 04](04_パスワードの渡し方_GUI編.md) |
| テストで `Docker が起動していないため…`、`Could not find a valid Docker environment`、`Can't get Docker image`、`docker.sock is not listening` | **Docker Desktop が起動していません**。起動して `docker info` で確かめ、もう一度実行する（3 節） |
| `Port 8080 was already in use` | 前に実行したアプリを停止する |
| 日本語の入力が文字化けする | ファイルエンコーディングとコンソールが UTF-8 か確認する |

---

[← 演習 05](05_step2-jdbc_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_GUI編.md)
