# 演習 06：Spring Boot 版（Web API とテスト）【GUI編】

[← 演習 05](05_step2-jdbc_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 06 のCUI編](06_step3-spring_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `architecture/step3-spring` | 4層アーキテクチャ編 05・07 章、開発環境・品質編 | 03（`architecture/db`）、04 |

API の一覧と、状態コードの意味は、[architecture の README](../architecture/README.md#api) にあります。

先に、[演習 03](03_データベースを用意する_GUI編.md) で `architecture/db/` の SQL を流してください。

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

<!-- 📷 SS: ../images/intellij/ij-06-01-step3-source-roots.png -->
> 📷 **スクショ指定：`ij-06-01-step3-source-roots.png`**
> - 画面：step3-spring のプロジェクトツリー
> - 強調：① 青い src/main/java　② 緑の src/test/java

<!-- 📷 SS: ../images/intellij/ij-06-02-step3-started.png -->
> 📷 **スクショ指定：`ij-06-02-step3-started.png`**
> - 画面：実行ウィンドウに Started 成績管理アプリ が出た状態
> - 強調：① ログの行　② 停止ボタン

## 2. API を試す

`GET` は、ブラウザで <http://localhost:8080/students/1/transcript> を開くと確認できます。

`POST` と `PUT` は、`curl` の代わりに **HTTP クライアント**が使えます（Ultimate の機能。使えない人は、[CUI編の `curl`](06_step3-spring_CUI編.md#3-api-を試すpost--put) を、IDE のターミナルで実行します）。

1. **ファイル → 新規 → HTTP リクエスト** で、`test.http` のようなファイルを作る（学習用なので、コミットしなくてかまいません）
2. 次の内容を貼り付ける

   ```http
   ### 学生を登録する
   POST http://localhost:8080/students
   Content-Type: application/json

   {"name": "Mika", "departmentId": 3, "enrolledYear": 2025}

   ### 成績を登録する
   PUT http://localhost:8080/students/1/enrollments
   Content-Type: application/json

   {"courseId": 1, "academicYear": 2025, "score": 80}

   ### 成績一覧を取得する
   GET http://localhost:8080/students/1/transcript
   ```

3. 各リクエストの左の ▶ を押す

<!-- 📷 SS: ../images/intellij/ij-06-03-http-client.png -->
> 📷 **スクショ指定：`ij-06-03-http-client.png`**
> - 画面：HTTP リクエストのファイルと、実行結果
> - 強調：① リクエストの ▶　② ステータス（200、204）
> - 撮影前の準備：step3-spring を起動しておく

[README の「確かめてみよう」](../architecture/README.md#確かめてみよう)（`404`、`400`、上書き）も、URL や値を変えて試してください。登録した結果は、Database ツールウィンドウでも確認できます。

## 3. テストを実行する

> [!NOTE]
> **CUI でいうと**：`./mvnw test`

1. `src/test/java` を右クリック → **「すべてのテスト」を実行**
2. 左下の結果に、緑のチェックが並べば成功

<!-- 📷 SS: ../images/intellij/ij-06-04-run-tests.png -->
> 📷 **スクショ指定：`ij-06-04-run-tests.png`**
> - 画面：テストの実行結果
> - 強調：① テストの一覧と緑のチェック

結合テスト（`dataaccess/jdbc`）は、**Docker Desktop の起動**が必要です。Docker がない場合は、`domain` と `usecase` のフォルダを右クリックして実行します。

> [!IMPORTANT]
> ▶ での実行は IDE 自身の仕組みを使います。CI と同じ方法で確かめるときは、Maven ツールウィンドウの **Lifecycle → test** を使います（[開発環境・品質編 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/03_Mavenでビルドする.md)）。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ▶ が出ない | `architecture/step3-spring` を開いたか |
| `DB_PASSWORD … が設定されていません` | [演習 04](04_パスワードの渡し方_GUI編.md) |
| `Port 8080 was already in use` | 前に実行したアプリを停止する |
| 日本語の入力が文字化けする | ファイルエンコーディングとコンソールが UTF-8 か確認する |

---

[← 演習 05](05_step2-jdbc_GUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 07 →](07_frontend_GUI編.md)
