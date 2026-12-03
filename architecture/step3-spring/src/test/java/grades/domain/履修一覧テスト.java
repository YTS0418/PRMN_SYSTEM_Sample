package grades.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** 平均点のルールのテスト（開発環境・品質編 04・06 章）。 */
class 履修一覧テスト {

    @Test
    void 平均点は点数のある履修の平均() {
        履修一覧 対象 = new 履修一覧(List.of(
                new 履修(1, 1, 2025, 80),
                new 履修(1, 2, 2025, 75)));

        assertThat(対象.平均点を計算する()).isEqualTo(77.5);
    }

    @Test
    void 履修中は平均点に含めない() {
        履修一覧 対象 = new 履修一覧(List.of(
                new 履修(1, 1, 2025, 80),
                new 履修(1, 2, 2025, null)));

        assertThat(対象.平均点を計算する()).isEqualTo(80.0);
    }

    @Test
    void 点数のある履修がなければ平均点は0() {
        履修一覧 対象 = new 履修一覧(List.of(new 履修(1, 1, 2025, null)));

        assertThat(対象.平均点を計算する()).isEqualTo(0.0);
    }

    @Test
    void 履修が1件もなければ平均点は0() {
        assertThat(new 履修一覧(List.of()).平均点を計算する()).isEqualTo(0.0);
    }
}
