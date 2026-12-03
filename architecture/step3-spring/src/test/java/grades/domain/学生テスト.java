package grades.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** 学生のルール（名前は必須、入学年度は 2000 以上）のテスト（開発環境・品質編 06 章）。 */
class 学生テスト {

    @ParameterizedTest(name = "名前が [{0}] ならエラー")
    @NullAndEmptySource                       // null と "" を渡す
    @ValueSource(strings = {" ", "　"})       // 半角の空白と、全角の空白
    void 名前がなければエラーになる(String 氏名) {
        assertThatThrownBy(() -> new 学生(null, 氏名, 1, 2025))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("名前を入力してください");
    }

    @Test
    void 入学年度が2000年なら作れる() {
        assertThat(new 学生(null, "Taro", 1, 2000).入学年度()).isEqualTo(2000);
    }

    @Test
    void 入学年度が1999年ならエラーになる() {
        assertThatThrownBy(() -> new 学生(null, "Taro", 1, 1999))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
