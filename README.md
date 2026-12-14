# PRMN_SYSTEM_Sample

公立千歳科学技術大学のプロジェクトメンバー（システム班）向け教育資料 [PRMN_SYSTEM_Lecture](https://github.com/YTS0418/PRMN_SYSTEM_Lecture) の、**サンプルリポジトリ**です。資料に出てくる、動く完成コードを、**資料ごとのフォルダ**にまとめています。

題材は、資料と同じ**成績管理システム**です（学生の登録、成績の登録、成績一覧の表示）。

> [!TIP]
> 資料では考え方（なぜ・何を・どこに）を説明し、このリポジトリでは**どう書くか**を確認します。資料を読みながら、このリポジトリのコードを IDE で開いておくのがおすすめです。

> [!IMPORTANT]
> **はじめての人へ**：[演習の目次](演習/README.md)から始めてください。番号の順に進めます。

<img src="docs/images/frontend/students.png" alt="frontend/ で動く、成績管理システムの学生一覧の画面（教員でログインした画面）" width="560">

*`frontend/` で動く、完成した画面の例です。*

## 目次

**01 から順に進めます。** 同じ番号の CUI編と GUI編は同じ内容なので、どちらか一方を読んでください。

<img src="docs/images/exercises/roadmap.svg" alt="演習の進め方。01 準備から 09 片付けと最終確認まで、番号の順に進める" width="560">

| 番号 | やること | CUI編（コマンド） | GUI編（IntelliJ IDEA） |
|:-:|---|:-:|:-:|
| 01 | 準備 | [CUI編](演習/01_準備_CUI編.md) | [GUI編](演習/01_準備_GUI編.md) |
| 02 | メモリ版を動かす | [CUI編](演習/02_step1-memory_CUI編.md) | [GUI編](演習/02_step1-memory_GUI編.md) |
| 03 | データベースを用意する | [CUI編](演習/03_データベースを用意する_CUI編.md) | [GUI編](演習/03_データベースを用意する_GUI編.md) |
| 04 | パスワードの渡し方 | [CUI編](演習/04_パスワードの渡し方_CUI編.md) | [GUI編](演習/04_パスワードの渡し方_GUI編.md) |
| 05 | Java からデータベースを使う | [CUI編](演習/05_step2-jdbc_CUI編.md) | [GUI編](演習/05_step2-jdbc_GUI編.md) |
| 06 | Spring Boot 版（Web API とテスト） | [CUI編](演習/06_step3-spring_CUI編.md) | [GUI編](演習/06_step3-spring_GUI編.md) |
| 07 | 画面を作る（Vaadin） | [CUI編](演習/07_frontend_CUI編.md) | [GUI編](演習/07_frontend_GUI編.md) |
| 08 | Docker で動かす | [CUI編](演習/08_docker_CUI編.md) | [GUI編](演習/08_docker_GUI編.md) |
| 09 | 片付けと最終確認 | [CUI編](演習/09_片付けと最終確認_CUI編.md) | [GUI編](演習/09_片付けと最終確認_GUI編.md) |

- 各演習で使うフォルダと、先に読む資料は、それぞれのページの冒頭にあります。
- CUI編と GUI編の違いや、GUI編の注意は、[演習の目次](演習/README.md)にあります。
- 読み物：[ユースケース記述](upstream/ユースケース記述.md)（[上流工程](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/03_上流工程/00_はじめに.md)の資料に対応）

> [!NOTE]
> コードは資料ごとのフォルダ（[`database/`](database/)、[`architecture/`](architecture/)、[`frontend/`](frontend/)、[`docker/`](docker/)）にあり、各フォルダの `README.md` でコードを説明しています。`docker/` を除き、フォルダどうしは**実行時には依存しません**（Java のコードや SQL は、フォルダごとにコピーを持っています）。コピーがずれていないかは、[`tools/check-db-copies.sh`](tools/check-db-copies.sh) で確認できます。

## テスト

| フォルダ | 実行する場所で | 内容 |
|---|---|---|
| `architecture/step3-spring/` | `./mvnw test`（Docker Desktop が必要） | 単体テストと、PostgreSQL を使う結合テスト。実行方法：[CUI](演習/06_step3-spring_CUI編.md) / [GUI](演習/06_step3-spring_GUI編.md) |
| `frontend/grades-vaadin/` | `./mvnw test` | 権限のテスト。実行方法：[CUI](演習/07_frontend_CUI編.md) / [GUI](演習/07_frontend_GUI編.md) |

push と Pull Request のたびに、GitHub Actions が、この 2 つのテストを実行します（[`.github/workflows/test.yml`](.github/workflows/test.yml)）。解説は、[開発環境・品質編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/08_開発環境・品質/00_はじめに.md)にあります。エディタの基本の設定は、[`.editorconfig`](.editorconfig) にまとめています。

## コードの書き方の決まり

このサンプルは、プロメンのガイドライン（ユースケース記述 → モデリング → コード）に沿って書いています。

### 層と資料の呼び名

資料（[4層アーキテクチャ編 02 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/02_4層の役割.md)）とは、層の呼び名とパッケージ名が次のように対応します。

<img src="docs/images/architecture/dia-00-01-layers-map.svg" alt="4 層の関係。Presentation から Application、Domain へ進み、Infrastructure は Domain のインタフェースを実装して DB につながる" width="640">

| このサンプル（ガイドライン） | パッケージ | 資料での呼び名 | 役割 |
|---|---|---|---|
| プレゼンテーション層 | `grades.presentation` | Presentation 層 | 入力を受け取り、結果を表示する |
| ビジネスロジック層 | `grades.usecase` | Application 層 | ユースケースの手順を、上から順に並べる |
| ドメイン層 | `grades.domain` | Domain 層 | 業務のルール（点数の範囲、合格点、平均点の求め方）と、保存の窓口（インタフェース） |
| データアクセス層 | `grades.dataaccess` | Infrastructure 層 | 保存の窓口を、メモリや PostgreSQL で実装する |

### ユースケース 1 つ = クラス 1 つ

ユースケースの考え方は、[上流工程 05 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/03_上流工程/05_ユースケースに落とし込む.md)にあります。

`usecase` パッケージには、ユースケースの名前をそのままクラス名にしたクラスを置きます。どのクラスも、メソッドは `実行する` の 1 つだけです。

| ユースケース（クラス名） | `実行する` がすること |
|---|---|
| `学生を登録する` | 学生を作り、学生リポジトリで保存する |
| `成績を登録する` | 学生と科目がいることを確かめ、履修を作り、履修リポジトリで保存する |
| `成績一覧を取得する` | 学生と履修一覧を探し、成績明細と平均点をまとめて成績一覧を作る |
| `学生一覧を取得する` | 画面で学生を選ぶための一覧を返す |
| `科目一覧を取得する` | 画面で科目を選ぶための一覧を返す |

ユースケース記述と、コードから起こした確認用の文章は、[`upstream/ユースケース記述.md`](upstream/ユースケース記述.md) にあります。

### 日本語プログラミング

業務の言葉をそのままコードの名前にする考え方（ユビキタス言語）は、[上流工程 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/03_上流工程/03_メンタルモデルを理解する.md)にあります。

クラス名・メソッド名・変数名は、**日本語**で書いています。ユースケース記述に出てくる言葉（学生、履修、点数、保存する など）を、そのままコードの名前にするためです。

| 日本語にするもの | 英語のままにするもの |
|---|---|
| クラス名（`学生`、`成績を登録する`） | パッケージ名（`domain`、`usecase` など。ガイドラインの決まり） |
| メソッド名（`実行する`、`平均点を計算する`） | Java が決めている名前（`Main`、`main`、`String`、`List` など） |
| 変数名・record の項目名（`氏名`、`点数`） | データベースのテーブル名・列名（`students.name` など） |
| | Web API の URL と JSON のキー（`/students`、`"name"` など） |

- 「学生リポジトリ 学生リポジトリ」のように、**型の名前と変数の名前が同じ**になる箇所があります。左が型、右が変数です（英語で `StudentRepository studentRepository` と書くのと同じです）。
- 日本語の名前と、データベースの列名・JSON のキーとの対応は、層の端のクラス（`Jdbc…リポジトリ`、`学生コントローラ`）だけが受け持ちます。

> [!NOTE]
> ファイル名も日本語になります（`学生.java` など）。文字コードは **UTF-8** です。Windows で文字化けやコンパイルエラーが出るときは、エディタと IDE の文字コードが UTF-8 になっているかを確認してください。

## 注意

教育用のサンプルです。データはすべて架空のもので、実在の人物・団体とは関係ありません。
