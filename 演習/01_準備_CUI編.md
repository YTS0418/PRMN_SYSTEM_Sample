# 演習 01：準備【CUI編】

[📋 演習の目次](README.md) ｜ [演習 02 →](02_step1-memory_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 01 のGUI編](01_準備_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| リポジトリ全体 | Git 00 章、Java 入門 01 章 | なし |

ターミナルのコマンドで演習を進めるための準備です。

## 必要なもの

| 必要なもの | 使うフォルダ | 備考 |
|---|---|---|
| JDK 25 | すべて | `java -version` で確認する（[Java 入門 01 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/02_Java入門/01_Javaとは・環境構築.md)） |
| PostgreSQL | `database/`、`architecture/step3-spring/`、`frontend/` | [データベース編 07 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/06_データベース/07_PostgreSQL環境構築.md) |
| Maven | `database/step2-jdbc/` | `step3-spring` は同梱の `mvnw` を使うので不要。IDE（IntelliJ IDEA など）で開いてもよい |

## 1. クローンする

GitHub にあるこのリポジトリを、自分のパソコンに**clone**（丸ごとコピー）します。保存先には、OneDrive や iCloud などの同期フォルダを避けます。

> [!IMPORTANT]
> **日本語を含まない場所**に clone してください（例：ホームの下の `dev` フォルダ）。パスに日本語があると、演習 08 の Docker のビルドが失敗することがあります（[対処](08_docker_CUI編.md#additional-privileges-requested-と出るmacos)）。

```bash
git clone https://github.com/YTS0418/PRMN_SYSTEM_Sample.git
cd PRMN_SYSTEM_Sample
```

## 2. JDK を確かめる

```bash
java -version
```

`25` と表示されれば JDK は準備完了です。

## 3. Maven と psql を確かめる

```bash
mvn -version
psql --version
```

どちらもバージョンが表示されれば準備完了です。`mvn` は演習 05、`psql` は演習 03 以降で使います。「コマンドが見つかりません」と出る場合は、インストールと、環境変数 `PATH` の設定を確認します。

---

[📋 演習の目次](README.md) ｜ [演習 02 →](02_step1-memory_CUI編.md)
