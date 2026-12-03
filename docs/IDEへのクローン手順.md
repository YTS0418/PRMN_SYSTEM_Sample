# サンプルを IntelliJ IDEA にクローンして動かす

GitHub にあるサンプルコードを自分のパソコンにコピー（**クローン**）して、IntelliJ IDEA で動かすまでの手順です。

## 0. 準備

- **Git** をインストールする（[Git 00 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/Git/00_Git導入・初期設定.md)）
- **IntelliJ IDEA** をインストールする（[Java 入門 01 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/付録/Java入門/01_Javaとは・環境構築.md)）

## 1. クローンする

1. IntelliJ IDEA を起動し、最初の画面で **リポジトリをクローン**（Clone Repository）を押す
   - 別のプロジェクトが開いているときは、**ファイル → 新規 → バージョン管理からプロジェクト**（File → New → Project from Version Control）
2. **URL** の欄に、次を貼り付ける

   ```text
   https://github.com/YTS0418/PRMN_SYSTEM_Sample.git
   ```

3. **ディレクトリ**（保存先）を選ぶ。OneDrive や iCloud などの同期フォルダは避ける
4. **クローン**（Clone）を押す
5. プロジェクトを信頼するか聞かれたら、URL が上のものと同じことを確認して、信頼する

これで、パソコンへのコピーは完了です。

## 2. JDK 25 を指定する

1. **ファイル → プロジェクト構造**（File → Project Structure）を開く
2. **プロジェクト**の **SDK** で、25 を選ぶ
3. 一覧にないときは、**JDK のダウンロード**（Download JDK）から、バージョン 25、ベンダーは Eclipse Temurin を選ぶ

## 3. 最初のサンプルを動かす

データベースがなくても動く `step1-memory` で確認します。

1. 左のファイル一覧で `architecture/step1-memory/src` を右クリックし、**ディレクトリをマーク → ソースルート**（Mark Directory as → Sources Root）を選ぶ
2. `src/grades/Main.java` を開く
3. `main` の横の ▶ を押す

下の画面にメニューが表示されれば成功です。学生の登録、成績の登録、成績一覧の表示を試してみましょう。アプリを終了すると、データは消えます。

## 4. ほかのサンプルを開くとき

`pom.xml` があるサンプルは、**そのフォルダを直接開きます**（**ファイル → 開く**）。クローンし直す必要はありません。

| 開くフォルダ | 内容 |
|---|---|
| `database/step2-jdbc` | Java からデータベースを使う |
| `architecture/step3-spring` | Spring Boot 版 |
| `frontend/grades-vaadin` | 画面（Vaadin） |

開いたら、ライブラリのダウンロードが終わるまで待ちます。これらを動かすには、データベースの準備が必要です。それぞれ [database](../database/README.md)、[architecture](../architecture/README.md)、[frontend](../frontend/README.md) の README を読んでください。

## 困ったとき

| 症状 | 確認すること |
|---|---|
| Git が見つからないと表示される | Git をインストールして、IntelliJ IDEA を再起動する |
| `Main.java` に ▶ が出ない | 手順 3 の 1（ソースルート）と、手順 2（JDK）を確認する |
| `release version 25 not supported` | SDK が 25 になっているか確認する |
| 日本語が文字化けする | 文字コードが UTF-8 になっているか確認する |
