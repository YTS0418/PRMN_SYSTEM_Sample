# IntelliJ IDEA で進める 05：architecture：step1・step3 を動かす

[← 前へ：database：step2-jdbc を動かす](04_database_step2-jdbc.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：frontend：Vaadin 版を動かす →](06_frontend.md)

[architecture/README.md](../../architecture/README.md) の内容を、GUI で進めます。

## 1. step1-memory（データベース不要）

> [!NOTE]
> **CUI でいうと**：`cd step1-memory` → `java src/grades/Main.java`

1. リポジトリ全体を開いたウィンドウで、`architecture/step1-memory/src` を右クリック → **ディレクトリをマーク → ソースルート**（[01 章 3 節](01_クローンとJDK.md#手動で指定するstep1-memory)）
2. `src/grades/Main.java` を開き、`main` の横の ▶ を押す
3. 下の実行ウィンドウをクリックして、番号を入力する

<!-- 📷 SS: ../images/intellij/ij-05-01-step1-run.png -->
> 📷 **スクショ指定：`ij-05-01-step1-run.png`**
> - 画面：step1-memory を実行して、点数に 150 を入れた状態
> - 強調：① 青い src　② 点数のエラーの表示

学生の登録 → 成績の登録 → 成績一覧の表示を試します。点数に `150` を入れると、ドメイン層のエラーが表示されます。**終了すると、データは消えます**。

> [!NOTE]
> `database/step2-jdbc` にも `grades.Main` があります。同じウィンドウで両方を読み込むと、クラス名が重複してエラーになります。step2-jdbc は、別のウィンドウで開いてください。

### 層の約束を確認する

> [!NOTE]
> **CUI でいうと**：`grep -rl "import grades.dataaccess" step1-memory/src`

1. `src` を右クリック → **ファイルで検索**
2. `import grades.dataaccess` を検索し、見つかるのが `Main.java` と `dataaccess` の中だけであることを確認する
3. `domain` フォルダで `import` を検索し、`java.util` と `grades.domain` 以外がないことを確認する

## 2. step3-spring（Spring Boot）

先に、[02 章](02_データベースを用意する.md) で `architecture/db/` の SQL を流してください。

### 開いて実行する

> [!NOTE]
> **CUI でいうと**：`cd step3-spring` → `./mvnw spring-boot:run`

1. **ファイル → 開く** で `architecture/step3-spring` を選び、新しいウィンドウで開く
2. ライブラリの読み込みが終わったら、`src/main/java` が**青**、`src/test/java` が**緑**になっていることを確認する
3. `src/main/java/grades/成績管理アプリ.java` を開き、▶ を押す
4. 実行構成に `DB_PASSWORD` を設定して（[03 章](03_パスワードの渡し方.md)）、もう一度実行する
5. ログに `Started 成績管理アプリ` と出れば成功。止めるときは、■（停止）を押す

<!-- 📷 SS: ../images/intellij/ij-05-02-step3-source-roots.png -->
> 📷 **スクショ指定：`ij-05-02-step3-source-roots.png`**
> - 画面：step3-spring のプロジェクトツリー
> - 強調：① 青い src/main/java　② 緑の src/test/java

<!-- 📷 SS: ../images/intellij/ij-05-03-step3-started.png -->
> 📷 **スクショ指定：`ij-05-03-step3-started.png`**
> - 画面：実行ウィンドウに Started 成績管理アプリ が出た状態
> - 強調：① ログの行　② 停止ボタン

### API を試す

`GET` は、ブラウザで <http://localhost:8080/students/1/transcript> を開くと確認できます。

`POST` と `PUT` は、`curl` の代わりに **HTTP クライアント**が使えます（Ultimate の機能。使えない人は、[architecture/README.md](../../architecture/README.md#試すpost--put) の `curl` を、IDE のターミナルで実行します）。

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

<!-- 📷 SS: ../images/intellij/ij-05-04-http-client.png -->
> 📷 **スクショ指定：`ij-05-04-http-client.png`**
> - 画面：HTTP リクエストのファイルと、実行結果
> - 強調：① リクエストの ▶　② ステータス（200、204）
> - 撮影前の準備：step3-spring を起動しておく

[README の「確かめてみよう」](../../architecture/README.md#確かめてみよう)（`404`、`400`、上書き）も、URL や値を変えて試してください。登録した結果は、Database ツールウィンドウでも確認できます。

## 3. テストを実行する

> [!NOTE]
> **CUI でいうと**：`./mvnw test`

1. `src/test/java` を右クリック → **「すべてのテスト」を実行**
2. 左下の結果に、緑のチェックが並べば成功

<!-- 📷 SS: ../images/intellij/ij-05-05-run-tests.png -->
> 📷 **スクショ指定：`ij-05-05-run-tests.png`**
> - 画面：テストの実行結果
> - 強調：① テストの一覧と緑のチェック

結合テスト（`dataaccess/jdbc`）は、**Docker Desktop の起動**が必要です。Docker がない場合は、`domain` と `usecase` のフォルダを右クリックして実行します。

> [!IMPORTANT]
> ▶ での実行は IDE 自身の仕組みを使います。CI と同じ方法で確かめるときは、Maven ツールウィンドウの **Lifecycle → test** を使います（[開発環境・品質編 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/開発環境・品質/03_Mavenでビルドする.md)）。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| ▶ が出ない | step1 は `src` をソースルートに指定したか。step3 は `step3-spring` を開いたか |
| `DB_PASSWORD … が設定されていません` | [03 章](03_パスワードの渡し方.md) |
| `Port 8080 was already in use` | 前に実行したアプリを停止する |
| 日本語の入力が文字化けする | ファイルエンコーディングとコンソールが UTF-8 か確認する |

---

[← 前へ：database：step2-jdbc を動かす](04_database_step2-jdbc.md) ｜ [🏠 目次](00_はじめに.md) ｜ [次へ：frontend：Vaadin 版を動かす →](06_frontend.md)
