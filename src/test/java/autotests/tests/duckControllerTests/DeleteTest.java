package autotests.tests.duckControllerTests;

import autotests.clients.DuckClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DeleteTest extends DuckClient {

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
//        validateResponseString(runner, HttpStatus.OK, "{\n" + " \"message\": \"Duck is deleted\"\n" + "}");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
//        validateResponseResources(runner, HttpStatus.OK, "deleteTest/DuckMessageDeleteResponse.json");
    }
}
