package autotests.tests.duckController;

import autotests.clients.DeleteClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DeleteTest extends DeleteClient {

    @Test(description = "Проверка удаления уточки")
    @CitrusTest
    public void successfulDeleteTestOne(@Optional @CitrusResource TestCaseRunner runner) {
        createDuck(runner, "yellow", 0.03, "rubber", "quack", "ACTIVE");
        String id = getDuckId(runner);
        duckDelete(runner, id);
        validateResponse(runner, "{\n" + " \"message\": \"Duck is deleted\"\n" + "}");
    }
}
