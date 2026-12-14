# 演習 02：メモリ版を動かす【CUI編】

[← 演習 01](01_準備_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 03 →](03_データベースを用意する_CUI編.md)

> [!TIP]
> **GUI編に切り替える**：[演習 02 のGUI編](02_step1-memory_GUI編.md)

| 使うフォルダ | 先に読む Lecture | 前提の演習 |
|---|---|---|
| `architecture/step1-memory` | 4層アーキテクチャ編 04・06 章 | 01 |

データベースなしで動く、4 層に分けた成績管理を動かします。最初のコマンドは、リポジトリのルートで実行します。

## 1. 動かす

```bash
cd architecture/step1-memory
java src/grades/Main.java
```

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `cd architecture/step1-memory` | 作業するフォルダを `architecture/step1-memory` に移る（change directory） |
| `java` | Java のプログラムを実行するコマンド |
| `src/grades/Main.java` | 起動するファイル。`.java` を直接渡すと、コンパイルしてからそのまま実行する。`Main` が使っているほかのファイルも、`src` の下から自動で探してくれる |

</details>

メニューから、学生の登録 → 成績の登録 → 成績一覧の表示を試せます。**アプリを終了すると、データは消えます**（保存先がメモリのため）。

点数に `150` を入れると、`エラー: 点数は0〜100にしてください: 150` と表示されます。このエラーはドメイン層（`履修`）が出したものです。

> [!WARNING]
> **Windows のコマンドプロンプトで、入力した日本語（学生の名前など）が文字化けするとき**：先に `chcp 65001` を実行してから `java` を実行してください（コンソールの文字コードを UTF-8 にします）。

## 2. 層の約束を確認する

次のコマンドは、`architecture/` フォルダで実行します（上の続きなら `cd ..`）。

<img src="../docs/images/architecture/dia-03-02-interface-before-after.svg" alt="インタフェースなしでは Application が Infrastructure を直接使い、あると、どちらも Domain の Repository インタフェースに向かう" width="500">

4 層の「依存の向き」（[4層編 03 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/03_依存の向きとインタフェース.md)）は、`import` 文を見れば確認できます（[4層編 06 章 6 節](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/04_4層アーキテクチャ/06_サンプル実装の読み方.md)）。

```bash
# dataaccess を import しているのは、Main だけのはず
grep -rl "import grades.dataaccess" step1-memory/src

# domain が import しているのは、標準ライブラリ（java.util）だけのはず
grep -h "^import" step1-memory/src/grades/domain/*.java | sort -u
```

<details>
<summary>コマンドの意味を見る</summary>

| 部分 | 意味 |
|---|---|
| `grep "文字列" 場所` | ファイルの中から、その文字列を含む行を探すコマンド |
| `-r` | フォルダの中を、下のフォルダまですべて探す（recursive） |
| `-l` | 見つかった行ではなく、**ファイル名だけ**を表示する。`-rl` は `-r` と `-l` をまとめて書いたもの |
| `-h` | ファイル名を付けずに、見つかった行だけを表示する |
| `"^import"` | `^` は「行の先頭」。`import` で始まる行を探す |
| `*.java` | そのフォルダの、名前が `.java` で終わるファイルすべて |
| `\| sort -u` | 左のコマンドの結果を並べ替えて、同じ行を 1 つにまとめる（`\|` は、結果を次のコマンドに渡す記号） |

</details>

---

[← 演習 01](01_準備_CUI編.md) ｜ [📋 演習の目次](README.md) ｜ [演習 03 →](03_データベースを用意する_CUI編.md)
