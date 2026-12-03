package grades.usecase;

import grades.domain.学生;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** ユースケース「学生を登録する」のテスト。保存先を、メモリ版に差し替える（開発環境・品質編 04 章）。 */
class 学生を登録するテスト {

    // JUnit は、テストのメソッドごとに新しいインスタンスを作るので、保存先は毎回空になる
    private final テスト用学生リポジトリ リポジトリ = new テスト用学生リポジトリ();
    private final 学生を登録する ユースケース = new 学生を登録する(リポジトリ);   // Spring を使わず、自分で渡す

    @Test
    void 登録した学生は学生IDが付いて保存される() {
        学生 結果 = ユースケース.実行する("Taro", 1, 2025);

        assertThat(結果.学生ID()).isNotNull();
        assertThat(リポジトリ.探す(結果.学生ID())).contains(結果);
    }

    @Test
    void 名前が空なら何も保存されない() {
        assertThatThrownBy(() -> ユースケース.実行する("", 1, 2025))
                .isInstanceOf(IllegalArgumentException.class);

        assertThat(リポジトリ.すべて探す()).isEmpty();
    }
}
