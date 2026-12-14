# docker — Docker / Compose 編のサンプル

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：Docker / Compose 編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/00_はじめに.md) ｜ [▶ 演習へ](#このフォルダを使う演習)

資料：[Docker / Compose 編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/00_はじめに.md)。PostgreSQL と pgAdmin、そしてアプリを、Docker Compose で動かす例です。

> [!NOTE]
> このフォルダは、**ほかのフォルダのファイルを参照します**（アプリは `architecture/step3-spring/` や `frontend/grades-vaadin/`、初期データの SQL は `database/db/` や `frontend/db/`）。ほかのフォルダは、そのままにして、このフォルダだけを持ち出しても動きません。

## 構成

| ファイル | 内容 | 対応する資料 |
|---|---|---|
| [`compose.yaml`](compose.yaml) | DB（PostgreSQL 18）と pgAdmin。初回起動で `database/db` の SQL を流す | Docker 編 [04 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/04_Docker_Compose入門.md) |
| [`compose.app.yaml`](compose.app.yaml) | アプリ（`step3-spring`）を加える。`compose.yaml` に重ねて使う | Docker 編 [06 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/06_アプリとDBをComposeで動かす.md) |
| [`compose.vaadin.yaml`](compose.vaadin.yaml) | アプリを Vaadin 版（`grades-vaadin`）にする。`compose.yaml` に重ねて使う | Docker 編 [05 章 7 節](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/05_Dockerfileとイメージ作成.md) |
| [`compose.secrets.yaml`](compose.secrets.yaml) | パスワードを Compose の secrets で渡す（単独で使う） | Docker 編 [09 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/09_秘密情報の渡し方.md) |
| [`stack.yaml`](stack.yaml) | パスワードを Docker Swarm の secrets で渡す | Docker 編 [09 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/09_秘密情報の渡し方.md) |
| [`.env.example`](.env.example) | パスワードの見本（値は空）。コピーして `.env` を作る | Docker 編 [04 章 6 節](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/04_Docker_Compose入門.md) |
| [`../architecture/step3-spring/Dockerfile`](../architecture/step3-spring/Dockerfile) | `step3-spring` のイメージの作り方（マルチステージ） | Docker 編 [05 章](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/05_Dockerfileとイメージ作成.md) |
| [`../frontend/grades-vaadin/Dockerfile`](../frontend/grades-vaadin/Dockerfile) | `grades-vaadin` のイメージの作り方（`-Pproduction`） | Docker 編 [05 章 7 節](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/05_Dockerfileとイメージ作成.md) |

<img src="../docs/images/docker/compose-services.svg" alt="Compose で動くサービスの図。ブラウザは localhost:5050 で pgadmin に、localhost:8080 で app に、psql や IDE は localhost:5432 で db につなぐ。pgadmin と app は、Compose のネットワークの中で、db という名前で db につなぐ" width="760">

<img src="../docs/images/docker/compose-files.svg" alt="Compose ファイルの重ね方。compose.yaml（db と pgadmin）に、compose.app.yaml か compose.vaadin.yaml のどちらか一方を重ねる。.env が値を渡す" width="560">

## このフォルダを使う演習

動かし方は、演習にあります（順番は[演習の目次](../演習/README.md)）。

| 演習 | CUI編 | GUI編 |
|---|---|---|
| 08：Docker で動かす | [CUI編](../演習/08_docker_CUI編.md) | [GUI編](../演習/08_docker_GUI編.md) |

---

[🏠 サンプルの目次](../README.md#目次) ｜ [📖 対応する資料：Docker / Compose 編](https://github.com/YTS0418/PRMN_SYSTEM_Lecture/blob/main/09_Docker/00_はじめに.md)
