package autotests.tests.duckActionController;

import autotests.clients.QuackClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class QuackTest extends QuackClient {

    @Test(description = "Проверка того, что уточка c нечётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "39", "2", "3");
        validateResponse(runner, "{\n" + " \"sound\": \"quack-quack, quack-quack, quack-quack\"\n" + "}");
    }

    @Test(description = "Проверка того, что уточка c чётным id произносит корректный звук")
    @CitrusTest
    public void successfulQuackTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        duckQuack(runner, "40", "3", "2");
        validateResponse(runner, "{\n" + " \"sound\": \"quack-quack-quack, quack-quack-quack\"\n" + "}");
    }
}
