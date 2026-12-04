# 演習 01：準備【GUI編】

[📋 演習の目次](README.md) ｜ [演習 02 →](02_step1-memory_GUI編.md)

> [!TIP]
> **CUI編に切り替える**：[演習 01 のCUI編](01_準備_CUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| リポジトリ全体 | Git 00 章、Java 入門 01 章 | なし |

> [!IMPORTANT]
> GUI編はベータ版です。IntelliJ IDEA の**画面の操作とメニュー名は、実機で未確認**です。スクリーンショットも撮影前の箇所があります。画面が説明と違う場合は、違う箇所をメモして共有してください。

## 必要なもの

| 必要なもの | 備考 |
|---|---|
| Git | [Git 00 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/Git/00_Git導入・初期設定.md) |
| IntelliJ IDEA | 2025.3 以降を想定。New UI、日本語表示で説明します |
| JDK 25 | この演習で、IDE からダウンロードすることもできます |
| PostgreSQL | [データベース編 07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/データベース/07_PostgreSQL環境構築.md)（演習 08 の Docker を使う手順では不要） |

GitHub のサンプルを自分のパソコンにコピー（**クローン**）して、IntelliJ IDEA で実行できる状態にします。

## 1. クローンする

> [!NOTE]
> **CUI でいうと**：`git clone https://github.com/YTS0418/PRMN_SYSTEM_Sample.git`

1. IntelliJ IDEA を起動し、最初の画面で **リポジトリをクローン**（Clone Repository）を押す
   - 別のプロジェクトが開いているときは、**ファイル → 新規 → バージョン管理からプロジェクト**
2. **URL** の欄に、次を貼り付ける

   ```text
   https://github.com/YTS0418/PRMN_SYSTEM_Sample.git
   ```

3. **ディレクトリ**（保存先）を選ぶ。OneDrive や iCloud などの同期フォルダは避ける。**日本語を含まない場所**にする（演習 08 の Docker のビルドが失敗することがあるため。[対処](08_docker_CUI編.md#additional-privileges-requested-と出るmacos)）
4. **クローン** を押す
5. プロジェクトを信頼するか聞かれたら、URL が上のものと同じことを確認して、信頼する

![IntelliJ IDEA のウェルカム画面（リポジトリのクローン）](../docs/images/intellij/ij-02-01-welcome-clone.png)

![IntelliJ IDEA のリポジトリのクローン画面](../docs/images/intellij/ij-02-02-clone-dialog.png)

## 2. JDK 25 を指定する

> [!NOTE]
> **CUI でいうと**：`java -version` で 25 を確認する

1. **ファイル → プロジェクト構造** を開く
2. **プロジェクト** の **SDK** で、25 を選ぶ
3. 一覧にないときは、**JDK のダウンロード** から、バージョン 25、ベンダーは Eclipse Temurin を選ぶ

<!-- 📷 SS: ../docs/images/intellij/ij-01-01-project-sdk.png -->
> 📷 **スクショ指定：`ij-01-01-project-sdk.png`**
> - 画面：プロジェクト構造の「プロジェクト」の画面
> - 強調：① SDK の欄（25）

SDK は、**プロジェクト（開いたフォルダ）ごと**の設定です。別のサンプルを開いたときも確認してください。

## 3. ソースルートを理解する

**ソースルート**は、「このフォルダの下に Java のソースコードがある」という IDE への指定です。パッケージ（`grades.domain` など）は、ソースルートから数えます。指定がないと、IDE はコードを Java のプログラムとして扱えず、**▶（実行）ボタンが出ません**。

| 状態 | 見え方 |
|---|---|
| 指定できている | `src` や `src/main/java` のフォルダが**青色**。`main` の横に ▶ が出る |
| 指定できていない | フォルダが普通の色。ファイルがコーヒーのマークになる、「ソースルートの外にある」という警告が出る、▶ が出ない |

<!-- 📷 SS: ../docs/images/intellij/ij-01-02-source-root-before-after.png -->
> 📷 **スクショ指定：`ij-01-02-source-root-before-after.png`**
> - 画面：左のプロジェクトツリー。ソースルート指定の前と後を並べる
> - 強調：① 指定前の src　② 指定後の青い src

指定の方法は、サンプルによって違います。

| サンプル | `pom.xml` | ソースルートの指定 | 開き方 |
|---|---|---|---|
| `architecture/step1-memory`（演習 02） | なし | **手動**で `src` を指定する（下の手順） | リポジトリ全体を開いたままでよい |
| `database/step2-jdbc` | あり | `pom.xml` から自動（`src`） | **そのフォルダを開く** |
| `architecture/step3-spring` | あり | 自動（`src/main/java`、`src/test/java`） | **そのフォルダを開く** |
| `frontend/grades-vaadin` | あり | 自動（`src/main/java`、`src/test/java`） | **そのフォルダを開く** |

### 手動で指定する（step1-memory）

1. 左のファイル一覧で `architecture/step1-memory/src` を右クリックする
2. **ディレクトリをマーク → ソースルート** を選ぶ

<!-- 📷 SS: ../docs/images/intellij/ij-01-03-mark-sources-root.png -->
> 📷 **スクショ指定：`ij-01-03-mark-sources-root.png`**
> - 画面：src を右クリックしたメニュー
> - 強調：① ディレクトリをマーク　② ソースルート

`step1-memory` ではなく、その中の `src` を指定します。間違えたときは、右クリック → **ディレクトリをマーク → ソースルートの解除** でやり直します。

### Maven のサンプルを開く（step2-jdbc、step3-spring、grades-vaadin）

1. **ファイル → 開く** で、`pom.xml` のあるフォルダ（例：`database/step2-jdbc`）を選ぶ
2. **新しいウィンドウ** で開く（リポジトリ全体のウィンドウは、残しておくと便利）
3. ライブラリのダウンロード（右下の進み具合）が終わるまで待つ
4. ソースのフォルダが青くなっていることを確認する

<!-- 📷 SS: ../docs/images/intellij/ij-01-04-open-maven-folder.png -->
> 📷 **スクショ指定：`ij-01-04-open-maven-folder.png`**
> - 画面：「ファイル → 開く」で database/step2-jdbc を選んでいるダイアログ
> - 強調：① 選ぶフォルダ（pom.xml がある）
> - 撮影前の準備：PC のユーザー名を写さない

> [!TIP]
> 青くならないときは、`pom.xml` を右クリック → **Maven プロジェクトとして追加**。すでに追加されている場合は、右側の **Maven** ツールウィンドウの**再読み込み**を押します。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| Git が見つからないと表示される | Git をインストールして、IntelliJ IDEA を再起動する |
| ▶ が出ない | ソースルート（3 節）と、SDK（2 節）を確認する |
| `release version 25 not supported` | SDK が 25 になっているか確認する |
| 日本語が文字化けする | **設定 → エディター → ファイルエンコーディング** が UTF-8 か確認する |

---

[📋 演習の目次](README.md) ｜ [演習 02 →](02_step1-memory_GUI編.md)
