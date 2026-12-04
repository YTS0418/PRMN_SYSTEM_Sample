package grades.dataaccess.jdbc;

import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.testcontainers.DockerClientFactory;

/**
 * 結合テストの前に、Docker が使えるかを確かめる。
 * 使えないときは、Testcontainers の長いエラーより先に、原因と直し方を表示してテストを失敗させる。
 */
class Dockerの確認 implements BeforeAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        if (!DockerClientFactory.instance().isDockerAvailable()) {
            throw new IllegalStateException("""
                    【Docker が起動していないため、結合テストを実行できません】
                      1. Docker Desktop を起動し、起動が終わるまで待つ
                      2. ターミナルで docker info を実行し、エラーが出ないことを確かめる
                      3. テストをもう一度実行する
                    """);
        }
    }
}
