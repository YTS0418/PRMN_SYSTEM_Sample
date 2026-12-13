# architecture — 4層アーキテクチャ編のサンプル

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：4層アーキテクチャ編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/00_はじめに.md) ｜ [▶ 演習へ](#このフォルダを使う演習)

資料：[4層アーキテクチャ編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/00_はじめに.md)。同じ成績管理システムを、4 層に分けて作った例です。動かし方は、[演習](#このフォルダを使う演習)にあります。

> [!NOTE]
> コード・層の呼び名・日本語の名前の決まりは、[ルートの README](../README.md#コードの書き方の決まり) にあります。

## 構成

| フォルダ | 内容 | 対応する資料 |
|---|---|---|
| [`step1-memory/`](step1-memory/) | 4 層に分けた成績管理。保存先は**メモリ**（コンソールで操作） | 4層編 [04 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/04_Javaで4層を作る.md)・[06 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/06_サンプル実装の読み方.md) |
| [`step3-spring/`](step3-spring/) | **Spring Boot** で書き直したもの（Web API）。保存先は PostgreSQL | 4層編 [07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/07_Spring_Bootで書き直す.md) |
| [`db/`](db/) | `step3-spring` が使う、テーブル定義とサンプルデータ（SQL） | データベース編 [06](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/06_物理設計.md)〜[11](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/11_トランザクション.md) 章 |

> [!NOTE]
> 保存先を PostgreSQL（JdbcClient）に差し替えた、素の Java 版（step2）は、データベース編のサンプル（[`../database/step2-jdbc/`](../database/step2-jdbc/)）にあります（資料は、[データベース編 12 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/12_JavaからDBを使う_JDBC.md)）。

| 層 | パッケージ | step1 | step3 |
|---|---|---|---|
| プレゼンテーション層 | `presentation` | `コンソール画面` | `学生コントローラ`（HTTP） |
| ビジネスロジック層 | `usecase` | `学生を登録する` など 5 クラス | 同じクラス（アノテーションを付けただけ） |
| ドメイン層 | `domain` | `学生`、`履修`、`履修一覧` など | **同じ** |
| データアクセス層 | `dataaccess` | `メモリ…リポジトリ` | `Jdbc…リポジトリ`（`@Repository`） |
| 組み立て | — | `Main` | Spring（DI コンテナ） |

<img src="../docs/images/architecture/dia-06-01-sample-structure.svg" alt="step1-memory のクラスの依存関係。Main がクラスを組み立て、コンソール画面から usecase、domain へ進み、メモリ版のリポジトリは domain のインタフェースを実装する" width="620">

各層の役割と、依存の向き（どの層がどの層を使ってよいか）は、[4層編 02 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/02_4層の役割.md)と[03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/03_依存の向きとインタフェース.md)で説明しています。

## API

`step3-spring` の Web API です。

```mermaid
sequenceDiagram
    participant C as curl
    participant H as 学生コントローラ<br>presentation
    participant U as ユースケース<br>usecase
    participant D as 履修<br>domain
    participant R as Jdbc…リポジトリ<br>dataaccess
    C->>H: PUT /students/1/enrollments
    H->>U: 実行する(…)
    U->>R: 学生・科目を探す
    R-->>U: 学生・科目（いなければ 404）
    U->>D: 履修を作る（点数を検査）
    D-->>U: 点数が範囲外なら 400
    U->>R: 保存する
    R-->>U: データベースの制約に反したら 409
    U-->>H: 結果
    H-->>C: 204
```

`例外ハンドラ` が、ユースケースや Domain が投げた例外を、404・400・409 のステータスに変えます（図の「いなければ 404」などは、その対応です）。

エンドポイントの作り方と、例外をステータスコードに変える仕組みは、[4層編 07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/07_Spring_Bootで書き直す.md)を見てください。

| 機能 | HTTP | URL | 成功時 |
|---|---|---|---|
| 学生を登録する | `POST` | `/students` | `200`（登録した学生の JSON） |
| 成績を登録する | `PUT` | `/students/{id}/enrollments` | `204`（本文なし） |
| 成績一覧を取得する | `GET` | `/students/{id}/transcript` | `200`（成績一覧の JSON） |

| 状況 | ステータス |
|---|---|
| 学生や科目が存在しない | `404` |
| 入力が業務のルールに合わない（点数が範囲外など） | `400` |
| データベースの制約に反する（存在しない学科の指定など） | `409` |

## 確かめてみよう

> [!TIP]
> エラーが出るのは失敗ではなく、**守りたいルールが働いている**ということです。`404`・`400`・`409` が、それぞれ**どの層の判断**なのかを、上の図と見比べて考えてみましょう。

- 存在しない学生（`/students/999/transcript`）で `404` が返る
- 範囲外の点数（`150`）で `400` が返り、「点数は0〜100にしてください」と出る（**ドメイン層が出したエラー**）
- 同じ成績をもう一度登録しても、データベースの行は増えず、点数が上書きされる

> [!WARNING]
> このサンプルには**認証・認可がありません**。`/students/1/transcript` の `1` を `2` に変えるだけで、誰でも他人の成績を見られます。学習用のサンプルなので省いてあります。本番のアプリケーションでは、必ず認証・認可を加えてください（[4層編 07 章 8 節](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/07_Spring_Bootで書き直す.md)）。

## このフォルダを使う演習

動かし方は、演習にあります（順番は[演習の目次](../演習/README.md)）。

| 演習 | CUI編 | GUI編 |
|---|---|---|
| 02：メモリ版を動かす | [CUI編](../演習/02_step1-memory_CUI編.md) | [GUI編](../演習/02_step1-memory_GUI編.md) |
| 03：データベースを用意する | [CUI編](../演習/03_データベースを用意する_CUI編.md) | [GUI編](../演習/03_データベースを用意する_GUI編.md) |
| 04：パスワードの渡し方 | [CUI編](../演習/04_パスワードの渡し方_CUI編.md) | [GUI編](../演習/04_パスワードの渡し方_GUI編.md) |
| 06：Spring Boot 版（Web API とテスト） | [CUI編](../演習/06_step3-spring_CUI編.md) | [GUI編](../演習/06_step3-spring_GUI編.md) |

---

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：4層アーキテクチャ編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/00_はじめに.md)
