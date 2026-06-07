package autotests.tests.duckControllerTests;

import autotests.clients.DeleteClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DeleteTest extends DeleteClient {

    @Test(description = "Проверка удаления уточки")
    @CitrusTest
    public void successfulDelete(@Optional @CitrusResource TestCaseRunner runner) {
        DuckProperties properties = new DuckProperties()
                .color("yellow")
                .height(0.03)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Duck is deleted");
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckDelete(runner, id);
//        validateResponseString(runner, "{\n" + " \"message\": \"Duck is deleted\"\n" + "}");
        validateResponsePayload(runner, expectedResponse);
//        validateResponseResources(runner, "deleteTest/DuckMessageDeleteResponse.json");
    }
}
