package autotests.tests.duckController;

import autotests.clients.UpdateClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class UpdateTest extends UpdateClient {

    @Test(description = "Проверка возможности изменения цвета и высоты уточки")
    @CitrusTest
    public void successfulUpdateTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "ACTIVE");
        String id = getDuckId(runner);
        duckUpdate(runner, id, "red", "1.2", "rubber", "quack", "ACTIVE");
        validateResponse(runner, "{\n" + " \"message\": \"Duck with id = ${duckId} is updated\"\n" + "}");
    }

    @Test(description = "Проверка возможности изменения цвета и звука уточки")
    @CitrusTest
    public void successfulUpdateTestTwo(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "FIXED");
        String id = getDuckId(runner);
        duckUpdate(runner, id, "blue", "0.03", "rubber", "meow", "FIXED");
        validateResponse(runner, "{\n" + " \"message\": \"Duck with id = ${duckId} is updated\"\n" + "}");
    }
}
