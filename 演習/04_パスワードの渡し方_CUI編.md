# 演習 04：パスワードの渡し方【CUI編】

[← 演習 03](03_データベースを用意する_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 05 →](05_step2-jdbc_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 04 のGUI編](04_パスワードの渡し方_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| （05〜08 で使う） | データベース編 12 章 | 03 |

## 環境変数 `DB_PASSWORD` を設定する

サンプルのアプリは、データベースのパスワードを**環境変数 `DB_PASSWORD`** から読みます。パスワードをコードや設定ファイルに書かないためです。起動するターミナルで、先に設定してください（そのターミナルを閉じるまで有効です）。

| 環境 | 設定の仕方 |
|---|---|
| macOS / Linux / Git Bash | `export DB_PASSWORD='あなたのパスワード'` |
| Windows コマンドプロンプト | `set DB_PASSWORD=あなたのパスワード` |
| Windows PowerShell | `$env:DB_PASSWORD = 'あなたのパスワード'` |

> パスワードを `.env` などのファイルに書く場合は、Git に入れないでください（`.gitignore` に `.env` を入れてあります）。

`step3-spring` と `grades-vaadin` は、`DB_PASSWORD` の代わりに、環境変数 `DB_PASSWORD_FILE` でパスワードを書いたファイルの場所を渡すこともできます（Docker の secrets 用。[Docker 編 09 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/09_秘密情報の渡し方.md)）。

設定していないと、「環境変数 `DB_PASSWORD` が設定されていません」と表示して終了します。Java からデータベースへの接続のしかたは、[データベース編 12 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/12_JavaからDBを使う_JDBC.md)にあります。

## 接続先を変えるとき

| サンプル | 環境変数 | 既定の値 |
|---|---|---|
| `step2-jdbc` | `DB_URL`、`DB_USER` | `jdbc:postgresql://localhost:5432/grades_db`、`postgres` |
| `step3-spring`、`grades-vaadin` | `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/grades_db` |

---

[← 演習 03](03_データベースを用意する_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 05 →](05_step2-jdbc_CUI編.md)
