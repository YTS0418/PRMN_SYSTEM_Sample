package grades.usecase;

import grades.domain.学生;
import grades.domain.学生リポジトリ;
import grades.domain.履修;
import grades.domain.履修リポジトリ;
import grades.domain.科目;
import grades.domain.科目リポジトリ;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** ユースケース「成績を登録する」のテスト。リポジトリを Mockito で差し替える（開発環境・品質編 04 章）。 */
@ExtendWith(MockitoExtension.class)
class 成績を登録するテスト {

    @Mock 学生リポジトリ 学生の保存先;
    @Mock 科目リポジトリ 科目の保存先;
    @Mock 履修リポジトリ 履修の保存先;

    @InjectMocks 成績を登録する ユースケース;   // 上の 3 つを、コンストラクタに渡して作る

    @Test
    void 学生と科目があれば履修を保存する() {
        when(学生の保存先.探す(1)).thenReturn(Optional.of(new 学生(1, "Taro", 1, 2025)));
        when(科目の保存先.探す(2)).thenReturn(Optional.of(new 科目(2, "データベース", 2)));

        ユースケース.実行する(1, 2, 2025, 85);

        verify(履修の保存先).保存する(new 履修(1, 2, 2025, 85));
    }

    @Test
    void 学生がいなければ保存しない() {
        when(学生の保存先.探す(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ユースケース.実行する(99, 2, 2025, 85))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("学生が見つかりません");

        verify(履修の保存先, never()).保存する(any());
    }

    @Test
    void 科目がなければ保存しない() {
        when(学生の保存先.探す(1)).thenReturn(Optional.of(new 学生(1, "Taro", 1, 2025)));
        when(科目の保存先.探す(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> ユースケース.実行する(1, 99, 2025, 85))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("科目が見つかりません");

        verify(履修の保存先, never()).保存する(any());
    }

    @Test
    void 点数が範囲外なら保存しない() {
        when(学生の保存先.探す(1)).thenReturn(Optional.of(new 学生(1, "Taro", 1, 2025)));
        when(科目の保存先.探す(2)).thenReturn(Optional.of(new 科目(2, "データベース", 2)));

        assertThatThrownBy(() -> ユースケース.実行する(1, 2, 2025, 101))
                .isInstanceOf(IllegalArgumentException.class);

        verify(履修の保存先, never()).保存する(any());
    }
}
