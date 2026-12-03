package grades.usecase;

import grades.domain.学生;
import grades.domain.学生リポジトリ;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

/** テスト用の、メモリに保存する実装（step1-memory の メモリ学生リポジトリ と同じ考え方）。 */
class テスト用学生リポジトリ implements 学生リポジトリ {

    private final Map<Integer, 学生> 保存先 = new TreeMap<>();
    private int 次の学生ID = 1;

    @Override
    public 学生 保存する(学生 学生) {
        学生 保存する学生 = 学生.学生IDを付ける(次の学生ID++);
        保存先.put(保存する学生.学生ID(), 保存する学生);
        return 保存する学生;
    }

    @Override
    public Optional<学生> 探す(int 学生ID) {
        return Optional.ofNullable(保存先.get(学生ID));
    }

    @Override
    public List<学生> すべて探す() {
        return new ArrayList<>(保存先.values());
    }
}
