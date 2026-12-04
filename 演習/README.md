# 演習の目次

[🏠 サンプルの目次](../README.md#目次)

**番号の順（01 → 09）に進めます。** 各演習には、CUI編と GUI編の 2 つがあります。

## 進める順番

<img src="../docs/images/exercises/roadmap.svg" alt="演習の進め方。01 準備から 09 片付けと最終確認まで、番号の順に進める" width="560">

| 番号 | やること | CUI編（コマンド） | GUI編（IntelliJ IDEA） |
|:-:|---|:-:|:-:|
| 01 | 準備 | [CUI編](01_準備_CUI編.md) | [GUI編](01_準備_GUI編.md) |
| 02 | メモリ版を動かす | [CUI編](02_step1-memory_CUI編.md) | [GUI編](02_step1-memory_GUI編.md) |
| 03 | データベースを用意する | [CUI編](03_データベースを用意する_CUI編.md) | [GUI編](03_データベースを用意する_GUI編.md) |
| 04 | パスワードの渡し方 | [CUI編](04_パスワードの渡し方_CUI編.md) | [GUI編](04_パスワードの渡し方_GUI編.md) |
| 05 | Java からデータベースを使う | [CUI編](05_step2-jdbc_CUI編.md) | [GUI編](05_step2-jdbc_GUI編.md) |
| 06 | Spring Boot 版（Web API とテスト） | [CUI編](06_step3-spring_CUI編.md) | [GUI編](06_step3-spring_GUI編.md) |
| 07 | 画面を作る（Vaadin） | [CUI編](07_frontend_CUI編.md) | [GUI編](07_frontend_GUI編.md) |
| 08 | Docker で動かす | [CUI編](08_docker_CUI編.md) | [GUI編](08_docker_GUI編.md) |
| 09 | 片付けと最終確認 | [CUI編](09_片付けと最終確認_CUI編.md) | [GUI編](09_片付けと最終確認_GUI編.md) |

各演習で使うフォルダと、先に読む資料は、それぞれのページの冒頭にあります。

## CUI編と GUI編の選び方

| | CUI編 | GUI編 |
|---|---|---|
| 操作 | ターミナルのコマンド | IntelliJ IDEA の画面 |
| ファイル名 | `番号_内容_CUI編.md` | `番号_内容_GUI編.md` |

- どちらで進めても、できあがるものは同じです。
- 同じ番号は同じ内容なので、途中で切り替えられます（各ページの上に、切り替えのリンクがあります）。
- 迷ったら、片方を最後まで通して進めてください。

## GUI編を選ぶ人へ

### サブスクリプション（Ultimate）の有無

IntelliJ IDEA は無料でも使えますが、**データベースの機能の一部は、Ultimate のサブスクリプションが必要**です（[JetBrains の公式ヘルプ](https://www.jetbrains.com/help/idea/relational-databases.html)）。

| やりたいこと | Ultimate | サブスクリプションなし |
|---|---|---|
| Java の実行、実行構成、テスト | ○ | ○ |
| SQL の実行（クエリコンソール、`.sql` ファイル） | ○ | 制限あり → **pgAdmin を使う** |
| テーブルのデータを表で見る、ER 図 | ○ | 制限あり → **pgAdmin を使う** |
| HTTP クライアント（演習 06） | ○ | 使えない場合は `curl` を使う |

> [!TIP]
> 学生は、[教育ライセンス](https://www.jetbrains.com/community/education/)を申請すると、Ultimate の機能を無料で使えます。申請には学校のメールアドレスなどが必要です。

サブスクリプションがない人は、[演習 03](03_データベースを用意する_GUI編.md) の「pgAdmin で行う場合」を使ってください。ほかの演習は、同じように進められます。
