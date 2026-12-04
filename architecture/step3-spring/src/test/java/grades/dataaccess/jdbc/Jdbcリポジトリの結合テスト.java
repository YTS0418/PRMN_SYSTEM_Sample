package grades.dataaccess.jdbc;

import grades.domain.学生;
import grades.domain.学生リポジトリ;
import grades.domain.履修;
import grades.domain.履修リポジトリ;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.MountableFile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 本物の PostgreSQL を使う結合テスト（開発環境・品質編 07 章）。
 * 実行するには、Docker Desktop を起動しておく。手元の grades_db は使わない。
 */
@ExtendWith(Dockerの確認.class)   // 最初に動かすため、@SpringBootTest より上に書く
@SpringBootTest
@Testcontainers
@Transactional   // テストが 1 件終わるたびに、ロールバックして元に戻す
class Jdbcリポジトリの結合テスト {

    @Container
    @ServiceConnection   // このコンテナを、Spring の接続先にする（application.properties の接続先は使われない）
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18")
            // 起動のときに、テーブルを作り、サンプルデータを入れる（パスは step3-spring のフォルダから）
            .withCopyFileToContainer(MountableFile.forHostPath("../db/01_schema.sql"),
                    "/docker-entrypoint-initdb.d/01_schema.sql")
            .withCopyFileToContainer(MountableFile.forHostPath("../db/02_seed.sql"),
                    "/docker-entrypoint-initdb.d/02_seed.sql");

    @Autowired 学生リポジトリ 学生の保存先;
    @Autowired 履修リポジトリ 履修の保存先;

    @Test
    void 保存した学生を探せる() {
        学生 保存した学生 = 学生の保存先.保存する(new 学生(null, "Mika", 1, 2025));

        assertThat(学生の保存先.探す(保存した学生.学生ID())).contains(保存した学生);
    }

    @Test
    void いない学生を探すと空になる() {
        assertThat(学生の保存先.探す(9999)).isEmpty();
    }

    @Test
    void 存在しない学科の学生は保存できない() {
        assertThatThrownBy(() -> 学生の保存先.保存する(new 学生(null, "Mika", 999, 2025)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void 履修中の点数はnullのまま読み出せる() {
        // サンプルデータ：Ken（学生ID 5）の「データベース」（科目ID 2）は、履修中
        assertThat(履修の保存先.学生IDで探す(5).履修リスト())
                .contains(new 履修(5, 2, 2025, null));
    }

    @Test
    void 同じ履修を保存すると点数が上書きされる() {
        履修の保存先.保存する(new 履修(5, 2, 2025, 85));

        assertThat(履修の保存先.学生IDで探す(5).履修リスト())
                .containsExactly(new 履修(5, 1, 2025, 85), new 履修(5, 2, 2025, 85));
    }
}
