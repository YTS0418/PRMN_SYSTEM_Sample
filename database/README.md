# database — データベース編のサンプル

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：データベース編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/00_はじめに.md) ｜ [▶ 演習へ](#このフォルダを使う演習)

資料：[データベース編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/00_はじめに.md)。テーブル定義とサンプルデータ（SQL）と、Java から PostgreSQL を使う例（JDBC）です。動かし方は、[演習](#このフォルダを使う演習)にあります。

> [!NOTE]
> コード・層の呼び名・日本語の名前の決まりは、[ルートの README](../README.md#コードの書き方の決まり) にあります。

## 構成

| フォルダ | 内容 | 対応する資料 |
|---|---|---|
| [`db/`](db/) | テーブル定義（`01_schema.sql`）とサンプルデータ（`02_seed.sql`） | データベース編 [06](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/06_物理設計.md)〜[11](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/11_トランザクション.md) 章 |
| [`step2-jdbc/`](step2-jdbc/) | 4 層に分けた成績管理の、保存先を **PostgreSQL**（JdbcClient）にしたもの | データベース編 [12 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/12_JavaからDBを使う_JDBC.md) |

<img src="../docs/images/database/er-04-01-logical.svg" alt="成績管理のテーブル。departments、teachers、courses、students、enrollments の関係を表す ER 図" width="420">

## このフォルダを使う演習

動かし方は、演習にあります（順番は[演習の目次](../演習/README.md)）。

| 演習 | CUI編 | GUI編 |
|---|---|---|
| 03：データベースを用意する | [CUI編](../演習/03_データベースを用意する_CUI編.md) | [GUI編](../演習/03_データベースを用意する_GUI編.md) |
| 04：パスワードの渡し方 | [CUI編](../演習/04_パスワードの渡し方_CUI編.md) | [GUI編](../演習/04_パスワードの渡し方_GUI編.md) |
| 05：Java からデータベースを使う | [CUI編](../演習/05_step2-jdbc_CUI編.md) | [GUI編](../演習/05_step2-jdbc_GUI編.md) |

---

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：データベース編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/00_はじめに.md)
