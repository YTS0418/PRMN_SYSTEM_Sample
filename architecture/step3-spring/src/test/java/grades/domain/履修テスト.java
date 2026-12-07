package grades.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** 履修のルール（合格の判定、点数の範囲）のテスト。Spring もデータベースも使わない（開発環境・品質編 04・06 章）。 */
class 履修テスト {

    @Test
    void 点数が60点なら合格() {
        履修 対象 = new 履修(1, 1, 2025, 60);     // 準備

        boolean 結果 = 対象.合格している();        // 実行

        assertThat(結果).isTrue();                 // 確認
    }

    @Test
    void 点数が59点なら不合格() {
        org.junit.jupiter.api.Assertions.assertEquals(1, 2);
        履修 対象 = new 履修(1, 1, 2025, 59);

        assertThat(対象.合格している()).isFalse();
    }

    @Test
    void 点数がなければ履修中で合格ではない() {
        履修 対象 = new 履修(1, 1, 2025, null);

        assertThat(対象.履修中である()).isTrue();
        assertThat(対象.合格している()).isFalse();
    }

    @Test
    void 点数が0点は履修中と区別される() {
        履修 対象 = new 履修(1, 1, 2025, 0);

        assertThat(対象.履修中である()).isFalse();
    }

    @ParameterizedTest(name = "{0} 点の合格判定は {1}")
    @CsvSource({
            "0,   false",
            "59,  false",
            "61,  true",
            "100, true"
    })
    void 合格の境界値(int 点数, boolean 期待する結果) {
        assertThat(new 履修(1, 1, 2025, 点数).合格している()).isEqualTo(期待する結果);
    }

    @ParameterizedTest(name = "{0} 点は登録できる")
    @ValueSource(ints = {0, 100})
    void 範囲の端の点数は登録できる(int 点数) {
        assertThat(new 履修(1, 1, 2025, 点数).点数()).isEqualTo(点数);
    }

    @ParameterizedTest(name = "{0} 点はエラー")
    @ValueSource(ints = {-1, 101})
    void 範囲外の点数はエラーになる(int 点数) {
        assertThatThrownBy(() -> new 履修(1, 1, 2025, 点数))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("点数は0〜100");
    }
}
